package com.hairconsultationquiz.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

/**
 * Shows the quiz (assets/index.html) in a web view. Everything is local:
 * the page is read from inside the app package and every other address is refused.
 */
public final class MainActivity extends Activity {

    /** The quiz, read straight from inside the app package. */
    private static final String START_PATH = "/android_asset/index.html";
    private static final String START = "file://" + START_PATH;
    private static final int REQUEST_SAVE = 1;
    private static final int REQUEST_PHOTO = 2;
    private static final String STATE_PENDING_SAVE = "pendingSave";

    private WebView web;
    /** Text waiting to be written once the person has picked where to save it. */
    private String pendingSave;
    /** The page waiting for a photo, while the system photo picker is open. */
    private ValueCallback<Uri[]> pendingPhoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            pendingSave = savedInstanceState.getString(STATE_PENDING_SAVE);
        }

        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#F7F6FB"));
        setContentView(web, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true); // answers are kept in the web view's local storage
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        // Follow the phone's font size setting.
        settings.setTextZoom(Math.round(getResources().getConfiguration().fontScale * 100f));

        web.addJavascriptInterface(new Host(), "AndroidHost");
        web.setWebViewClient(new LocalOnlyClient());
        web.setWebChromeClient(new PhotoPicker());
        web.loadUrl(START);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (pendingSave != null) {
            outState.putString(STATE_PENDING_SAVE, pendingSave);
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            ViewGroup parent = (ViewGroup) web.getParent();
            if (parent != null) {
                parent.removeView(web);
            }
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }

    /** Back steps back through the quiz; it only leaves the app from the first screen. */
    @Override
    public void onBackPressed() {
        if (web == null) {
            super.onBackPressed();
            return;
        }
        web.evaluateJavascript(
                "(function(){try{return !!(window.__hostBack&&window.__hostBack());}catch(e){return false;}})()",
                new ValueCallback<String>() {
                    @Override
                    public void onReceiveValue(String handled) {
                        if (!"true".equals(handled)) {
                            MainActivity.super.onBackPressed();
                        }
                    }
                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PHOTO) {
            // Hand the chosen photo to the page. The page reads it in memory; the app keeps no copy.
            ValueCallback<Uri[]> page = pendingPhoto;
            pendingPhoto = null;
            if (page != null) {
                Uri picked = resultCode == RESULT_OK && data != null ? data.getData() : null;
                page.onReceiveValue(picked == null ? null : new Uri[] {picked});
            }
            return;
        }
        if (requestCode != REQUEST_SAVE) {
            return;
        }
        String text = pendingSave;
        pendingSave = null;
        Uri target = data == null ? null : data.getData();
        if (resultCode != RESULT_OK || target == null || text == null) {
            saveDone("cancelled");
            return;
        }
        try (OutputStream out = getContentResolver().openOutputStream(target)) {
            if (out == null) {
                throw new IOException("No output stream");
            }
            out.write(text.getBytes(StandardCharsets.UTF_8));
            out.flush();
            saveDone("saved");
        } catch (IOException | RuntimeException e) {
            saveDone("failed");
        }
    }

    /** Tells the page how the save went: "saved", "cancelled" or "failed". */
    private void saveDone(String result) {
        if (web != null) {
            web.evaluateJavascript(
                    "window.__hostSaveDone&&window.__hostSaveDone('" + result + "')", null);
        }
    }

    /** The only two things the page's script can ask the app to do. (Choosing a photo goes through PhotoPicker.) */
    private final class Host {

        /** Puts text on the clipboard. */
        @JavascriptInterface
        public void copyText(final String text) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ClipboardManager clipboard =
                            (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    if (clipboard != null) {
                        clipboard.setPrimaryClip(
                                ClipData.newPlainText("Hair summary", text == null ? "" : text));
                    }
                }
            });
        }

        /** Opens the system "save to" screen so the person chooses where the file goes. */
        @JavascriptInterface
        public void saveFile(final String fileName, final String contents) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    pendingSave = contents == null ? "" : contents;
                    Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                    intent.addCategory(Intent.CATEGORY_OPENABLE);
                    intent.setType("text/html");
                    intent.putExtra(Intent.EXTRA_TITLE,
                            fileName == null || fileName.isEmpty() ? "My hair summary.html" : fileName);
                    try {
                        startActivityForResult(intent, REQUEST_SAVE);
                    } catch (RuntimeException e) { // no file picker on this device
                        pendingSave = null;
                        saveDone("failed");
                    }
                }
            });
        }
    }

    /**
     * Opens the system photo picker when the page asks for a photo (the face-measuring tool).
     * The person chooses one picture. No storage or camera permission is needed for that.
     */
    private final class PhotoPicker extends WebChromeClient {

        @Override
        public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> page,
                FileChooserParams params) {
            if (pendingPhoto != null) {
                pendingPhoto.onReceiveValue(null); // an earlier request that never finished
            }
            pendingPhoto = page;
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            try {
                startActivityForResult(intent, REQUEST_PHOTO);
            } catch (RuntimeException e) { // no picker on this device
                pendingPhoto = null;
                page.onReceiveValue(null);
            }
            return true;
        }
    }

    /** Lets the quiz page load from the app package and refuses every other address. */
    private final class LocalOnlyClient extends WebViewClient {

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Uri url = request.getUrl();
            String scheme = url.getScheme();
            if ("data".equals(scheme) || "blob".equals(scheme) || "about".equals(scheme)) {
                return null; // built into the page itself, nothing is fetched
            }
            if ("file".equals(scheme) && START_PATH.equals(url.getPath())) {
                return null; // the quiz itself: let the web view read it from the app package
            }
            return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found",
                    Collections.<String, String>emptyMap(), new ByteArrayInputStream(new byte[0]));
        }

        @Override
        @SuppressWarnings("deprecation")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return !START.equals(url); // true = do not load it
        }
    }
}
