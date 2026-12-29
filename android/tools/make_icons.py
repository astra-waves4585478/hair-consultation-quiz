"""Draw the launcher icon PNGs used on Android 7.1 and older (newer versions use the vector icon in res/)."""
import os, sys
from PIL import Image, ImageDraw

BG = (0x5B, 0x34, 0xB4, 255)
WHITE = (255, 255, 255, 255)
SIZES = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
SS = 8  # draw big, then shrink, for smooth edges


def comb(scale):
    """The comb on a transparent 108-unit canvas, matching res/drawable/ic_launcher_foreground.xml."""
    n = int(108 * scale)
    img = Image.new("RGBA", (n, n), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    s = lambda v: v * scale
    d.rounded_rectangle([s(29), s(40), s(79), s(54)], radius=s(4), fill=WHITE)
    for x, w in ((32, 4), (39, 4), (46, 4), (53, 4), (60, 4), (67, 4), (74, 3)):
        d.rounded_rectangle([s(x), s(50), s(x + w), s(70 + w / 2)], radius=s(w / 2), fill=WHITE)
    return img.rotate(20, resample=Image.BICUBIC, center=(n / 2, n / 2))


def icon(px):
    big = px * SS
    scale = big / 72.0  # the middle 72 of the 108-unit canvas fills the icon
    full = comb(scale)
    off = int(18 * scale)
    fg = full.crop((off, off, off + big, off + big))
    base = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    pad = big * 0.04
    ImageDraw.Draw(base).rounded_rectangle([pad, pad, big - pad, big - pad], radius=big * 0.22, fill=BG)
    base.alpha_composite(fg)
    return base.resize((px, px), Image.LANCZOS)


if __name__ == "__main__":
    res = sys.argv[1]
    for name, px in SIZES.items():
        d = os.path.join(res, "mipmap-" + name)
        os.makedirs(d, exist_ok=True)
        icon(px).save(os.path.join(d, "ic_launcher.png"))
    if len(sys.argv) > 2:  # optional large preview
        icon(432).save(sys.argv[2])
    print("icons written to", res)
