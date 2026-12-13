# Java source from JADX

Made with JADX 1.5.5 on `Archdroid/dex/classes.dex`, with `--no-res` and
`--single-class` for each file. `EmbeddedAssets` had no errors.
`MainActivity` has 4 methods marked "Code decompiled incorrectly"
(at lines 266, 4149, 4624, 4863 in the generated file). Read the smali
for those methods in `Archdroid/smali/` if you need the exact code.

| File | Lines | Size |
|---|---|---|
| `com/archdroidv1/a0/a0/MainActivity.java` | 5,030 | 235 KB |
| `com/archdroidv1/a0/a0/EmbeddedAssets.java` | 38 | 247 KB |

Notes:

- `MainActivity` is one large file. Inner classes are inside it.
- `EmbeddedAssets` is short in lines. Most of its size is one very long
  Base64 string for `index.html`.
- `MainActivity.nativeDecryptScreen(int)` is a native method.
  JADX cannot show its code. The code is in `libscreennative.so`.
- This is decompiled code. It is for reading. It may not build as-is.
