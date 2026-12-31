#!/usr/bin/env bash
# Builds the Android app with plain command-line tools: no Gradle, no Android Studio.
#
# Needs a JDK plus these Ubuntu/Debian packages:
#   sudo apt install aapt dalvik-exchange zipalign apksigner android-sdk-platform-23
#
# Usage:
#   KEYSTORE=/path/to/key.jks KEYSTORE_PASS_FILE=/path/to/password.txt ./build.sh [output.apk]
#
# The signing key is yours and is not part of this repository. To make one:
#   keytool -genkeypair -keystore key.jks -alias app -keyalg RSA -keysize 4096 \
#           -validity 10000 -dname "CN=Hair consultation quiz"
set -euo pipefail

HERE="$(cd "$(dirname "$0")" && pwd)"
ANDROID_JAR="${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}"
OUT="${1:-$HERE/build/Hair-consultation-quiz.apk}"
WORK="$HERE/build/work"

: "${KEYSTORE:?Set KEYSTORE to your signing key (.jks)}"
: "${KEYSTORE_PASS_FILE:?Set KEYSTORE_PASS_FILE to a file holding the key password}"

rm -rf "$WORK"
mkdir -p "$WORK/classes" "$WORK/assets" "$(dirname "$OUT")"

# 1. The quiz itself, copied in unchanged.
cp "$HERE/../index.html" "$WORK/assets/index.html"

# 2. Compile the small wrapper and turn it into Android bytecode.
find "$HERE/src" -name '*.java' > "$WORK/sources.txt"
javac -source 8 -target 8 -Xlint:-options -bootclasspath "$ANDROID_JAR" \
      -d "$WORK/classes" @"$WORK/sources.txt"
dalvik-exchange --dex --min-sdk-version=23 --output="$WORK/classes.dex" "$WORK/classes"

# 3. Package manifest, resources and the quiz.
#    (-0 arsc: Android 11+ needs resources.arsc stored uncompressed.)
aapt package -f -M "$HERE/AndroidManifest.xml" -S "$HERE/res" -A "$WORK/assets" \
     -I "$ANDROID_JAR" -0 arsc -F "$WORK/unsigned.apk"
(cd "$WORK" && aapt add unsigned.apk classes.dex > /dev/null)

# 4. Align, sign and check the signature.
zipalign -f -p 4 "$WORK/unsigned.apk" "$WORK/aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass "file:$KEYSTORE_PASS_FILE" --out "$OUT" "$WORK/aligned.apk"
apksigner verify "$OUT"
rm -f "$OUT.idsig"
echo "Built $OUT"
