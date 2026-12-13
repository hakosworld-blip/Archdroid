# ArchDroid

ArchDroid is an Arch Linux desktop for Android. It runs in a single
WebView activity and loads its desktop page from assets bundled with
the app.

![Android](https://img.shields.io/badge/Android-21%2B-brightgreen)
![Version](https://img.shields.io/badge/version-1.0.0-blue)

## Features

- A full desktop home screen with app windows, a taskbar and a system tray
- A built-in browser with tabs, back and forward navigation, and reload
- Desktop sites load as top-level pages, so sites that block framing show correctly
- The browser sends a desktop Linux Chrome user agent
- A new browser tab opens [google.com](https://www.google.com/) by default
- Native screen handling in `libscreennative.so`

## Screenshots

Run the app on Android and open the browser window to see the desktop.

## Requirements

- Android 5.0 (API 21) or higher
- Internet access for web content

## Install

Download the app from the [Releases](https://github.com/hakosworld-blip/Archdroid/releases)
page, or build it from source below. Allow installs from unknown sources
when Android asks.

## Build

You need a JDK and a signing key. Build the code file, pack it with
the manifest, resources and native libraries, align the package, and
sign it before you install it.

## Project structure

```
.
├── fixed-browser/     Browser fix: MainActivity, EmbeddedAssets, index.html
├── java-source/       Java source for MainActivity and EmbeddedAssets
└── README.md
```

## How it works

`MainActivity` hosts the WebView. `EmbeddedAssets` holds the desktop
page as a Base64 string and serves it at `https://embedded.local/index.html`.
The page in `fixed-browser/index.html` is the readable copy of that
page. A new tab calls `AndroidBridge.openDesktopUrl(url)`, which loads
the address in the main WebView as a top-level page.

## Permissions

Internet, access network state, camera, microphone, fine and coarse
location, notifications, install packages, vibrate, and storage on
Android 9 and below.

## License

No license file is present yet. All rights reserved by the author.
