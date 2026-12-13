# Archdroid — organized files

Source: `hakosworld-blip/Archdroid` on GitHub, file `Archdroid.zip` (5.9 MB), extracted here.
Original zip kept at [archive/Archdroid.zip](archive/Archdroid.zip).

> Note: this is a **decompiled APK**, not original source code.
> There is no Gradle build here. The app's own code is in smali form.
> For Java source you would need a decompiler (for example JADX) on `dex/classes.dex`.

Package: `com.archdroidv1.a0.a0` · version 1.0 · minSdk 21 / targetSdk 34
One activity: `MainActivity` (WebView-based). Web content is stored encoded in
`EmbeddedAssets` and decrypted at run time by `libscreennative.so`
(`MainActivity.nativeDecryptScreen`). That payload is not decrypted here.

## Layout

| Path | What is inside |
|---|---|
| [Archdroid/original/Archdroid_pgl_brickly.apk](Archdroid/original/Archdroid_pgl_brickly.apk) | The untouched APK (2.7 MB) |
| [Archdroid/manifest/AndroidManifest.xml](Archdroid/manifest/AndroidManifest.xml) | Decoded manifest (readable) + binary original |
| [Archdroid/smali/com/archdroidv1/a0/a0/](Archdroid/smali/com/archdroidv1/a0/a0/) | App code in smali — 119 classes (`MainActivity`, `EmbeddedAssets`, splash views, bridges…) |
| [Archdroid/dex/classes.dex](Archdroid/dex/classes.dex) | Raw Dalvik bytecode (5.7 MB) |
| [Archdroid/native-libs/](Archdroid/native-libs/) | `libscreennative.so` for arm64-v8a, armeabi-v7a, x86, x86_64 |
| [Archdroid/resources/xml-decoded/](Archdroid/resources/xml-decoded/) | 155 decoded XML resources (names were shrunk, e.g. `0M.xml`) |
| [Archdroid/resources/images/](Archdroid/resources/images/) | 170 PNGs: `png/` (60) + `nine-patch/` (110, `.9.png`) |
| [Archdroid/resources/raw-binary/resources.arsc](Archdroid/resources/raw-binary/resources.arsc) | Resource table |
| [Archdroid/class-index/](Archdroid/class-index/) | Class/method lists per library: `app.txt`, `androidx.txt`, `kotlin.txt`, `kotlinx-coroutines.txt`, `all-strings.txt`, … |
| [Archdroid/signing/META-INF/](Archdroid/signing/META-INF/) | Certificate, manifest and library version files from the APK |
| [Archdroid/assets/dexopt/](Archdroid/assets/dexopt/) | Baseline profiles (`baseline.prof`, `baseline.profm`) |
| [Archdroid/metadata/](Archdroid/metadata/) | Kotlin builtins + coroutines debug probes |
| [Archdroid/README-decompiled.md](Archdroid/README-decompiled.md) | Notes that came inside the zip |

Total: 538 files, about 15 MB extracted.

## App facts (from the manifest)

- Label: “ArchDroid v1.0.0”, single launcher activity, deep link `archdroidv1.a0.a0://`
- Permissions: Internet, camera, microphone, fine/coarse location, notifications,
  install packages, vibrate, storage (up to SDK 28)
- `usesCleartextTraffic=true`, landscape-locked (`screenOrientation=6`)

## What to do next

1. **Read the code:** start at `smali/com/archdroidv1/a0/a0/MainActivity.smali`
   and `EmbeddedAssets.smali`; use `class-index/app.txt` as a map.
2. **Get Java source:** run JADX on `dex/classes.dex` (or the APK in `original/`).
3. **Rebuild a project:** this dump cannot be built as-is. You would create a new
   Android project and port the logic, or use apktool on the APK to get a rebuildable tree.
