# Fixed browser — desktop sites now show

## Problem

The desktop inside the app has a “Chrome” / “Firefox” window.
That window loaded sites in a nested frame (`<iframe>`) inside the
outer WebView.

Most desktop sites block nested frames. They send a header that
says “do not show me in a frame.” DuckDuckGo, Bing and Wikipedia
all send this header. So the inner window stayed blank.

The outer WebView also sent a phone browser name and a phone width.
Sites then sent the phone version of the page, not the desktop version.

## Fix

1. `index.html` — when the app bridge is present, a typed address
   (`https://…`) is handed to the top WebView and loaded as a normal
   top-level page. Top-level pages are not blocked by those headers.
   The `↗` button does the same. In a plain desktop browser (no
   bridge) the old frame behavior remains as a fallback.
   The page viewport width is now 1280, so the scaled desktop
   screen gets a desktop-size layout.
2. `MainActivity.java` — both WebViews now send a desktop browser
   name (`DESKTOP_UA`, Linux Chrome). New bridge methods
   `AndroidBridge.openDesktopUrl(url)` and `supportsDesktopBrowser()`
   load the URL in the main WebView.
3. `EmbeddedAssets.java` — regenerated. Its one Base64 string now
   decodes to the patched `index.html`. The `join()` / `get()` code
   is unchanged.

Note: once a site is opened top-level, the desktop chrome around it
is gone until you go Back. That is the trade-off that makes the
site show. Sites that allow frames (for example example.com) also
load top-level now, which still works.

Default page: a new browser tab now opens `https://www.google.com/`.
Google also blocks nested frames, so the top-level load above is
what makes it show. In a plain browser with no app bridge, the tab
shows the built-in home page instead of a blank frame.

## Files

| File | What it is |
|---|---|
| [index.html](index.html) | The desktop page, decoded and patched (readable check copy) |
| [MainActivity.java](MainActivity.java) | Full decompiled `MainActivity` with the fix |
| [EmbeddedAssets.java](EmbeddedAssets.java) | Same class, new Base64 for the patched page |

## Checks done

- Patched page script passes `node --check`.
- `EmbeddedAssets.java` decodes back to `index.html` byte for byte.
- Diff against the originals shows only the changes above.

## Test APK

A signed test APK is at the project root:
[Archdroid-fixed-test.apk](../Archdroid-fixed-test.apk)
(2.6 MB, debug signature, SHA-256
`f2d719c0e2afaf0fa66cb8d5acd3668672ae0ac7b2b093316e601e2d4de3b1dd`).

It was built from the original APK: the code file was disassembled,
the same three patches were applied in smali form (new embedded
page, desktop browser name, new `openDesktopUrl` bridge method),
then reassembled, zip-aligned and signed (v1, v2, v3 verified).
I re-disassembled the code file inside the final APK and confirmed
the patched page, the google.com default and the bridge method
are inside. I did not run the app on a phone.

Install note: the signature differs from the original app. Uninstall
the old app first, or Android will refuse the install. Data is not
kept. Accept install from unknown sources when your phone asks.

## Not done — read this

- I did **not** run the app on a phone or emulator.
  So I cannot say the site shows on your device from this check.
  You must install the test APK above and test it on a device.

To ship it: put the new `MainActivity.java` and `EmbeddedAssets.java`
in an Android project with the app’s other classes, resources,
manifest and `libscreennative.so`, sign it, and install it.
