# Durak (com.rstgames.durak) — Decompiled APK

This repository contains a **full decompilation** of the `com.rstgames.durak-103.xapk`
Android application package (Durak by RstGames, version 103).

The XAPK is a multi-APK bundle (Android App Bundle / split-APK format) that contains
one base APK plus a set of configuration splits (architecture, language, screen density).

---

## Source artifact

| File | Description |
| --- | --- |
| `com.rstgames.durak-103.xapk` | Original XAPK bundle downloaded from the store (70 MB). |

The XAPK is a ZIP archive that, once extracted, yields the following APKs:

| APK | Type | Purpose |
| --- | --- | --- |
| `com.rstgames.durak.apk` | base | Application code (DEX), resources, assets, manifest |
| `config.arm64_v8a-103.apk` | split | Native `.so` for `arm64-v8a` |
| `config.armeabi_v7a-103.apk` | split | Native `.so` for `armeabi-v7a` |
| `config.x86-103.apk` | split | Native `.so` for `x86` |
| `config.x86_64-103.apk` | split | Native `.so` for `x86_64` |
| `config.de-103.apk` | split | German strings |
| `config.en-103.apk` | split | English strings (en, en-rCA, en-rGB, en-rIN, en-rAU, en-rXC) |
| `config.es-103.apk` | split | Spanish strings (es, es-rUS) |
| `config.fr-103.apk` | split | French strings (fr, fr-rCA) |
| `config.ru-103.apk` | split | Russian strings |
| `config.uk-103.apk` | split | Ukrainian strings |
| `config.hdpi-103.apk` | split | Drawables for `hdpi` |
| `config.mdpi-103.apk` | split | Drawables for `mdpi` |
| `config.xhdpi-103.apk` | split | Drawables for `xhdpi` |
| `config.xxhdpi-103.apk` | split | Drawables for `xxhdpi` |
| `config.xxxhdpi-103.apk` | split | Drawables for `xxxhdpi` |

---

## Repository layout

```
Durak/
├── com.rstgames.durak-103.xapk           # original XAPK archive
├── README.md                              # this file
└── decompiled/
    ├── apktool/                           # apktool d output (base APK)
    │   ├── AndroidManifest.xml            # decoded manifest (human-readable XML)
    │   ├── apktool.yml                    # apktool metadata
    │   ├── res/                           # decoded resources (layouts, strings, drawables, anim, ...)
    │   ├── assets/                        # raw assets bundled in the APK (assets.dat, ...)
    │   ├── kotlin/                        # Kotlin metadata
    │   ├── original/                      # raw META-INF + unmodified manifest
    │   ├── unknown/                       # files apktool could not classify
    │   ├── smali/                         # Dalvik bytecode disassembly (classes.dex)
    │   ├── smali_classes2/                # classes2.dex
    │   ├── smali_classes3/                # classes3.dex
    │   └── smali_classes4/                # classes4.dex
    ├── jadx/                              # jadx output (base APK)
    │   └── sources/                       # decompiled Java sources
    ├── native_libs/                       # native libraries extracted from arch splits
    │   ├── arm64_v8a/arm64-v8a/           # libalice.so, libgdx.so, libgdx-freetype.so, ...
    │   ├── armeabi_v7a/armeabi-v7a/
    │   ├── x86/x86/
    │   └── x86_64/x86_64/
    └── splits/
        ├── languages/                     # apktool d of each language split APK
        │   ├── de/res/values-de/strings.xml
        │   ├── en/res/values-en/strings.xml (+ en-rCA, en-rGB, en-rIN, en-rAU, en-rXC)
        │   ├── es/res/values-es/strings.xml (+ es-rUS)
        │   ├── fr/res/values-fr/strings.xml (+ fr-rCA)
        │   ├── ru/res/values-ru/strings.xml
        │   └── uk/res/values-uk/strings.xml
        └── densities/                     # apktool d of each density split APK
            ├── hdpi/                      # drawable-hdpi
            ├── mdpi/                      # drawable-mdpi
            ├── xhdpi/                     # drawable-xhdpi
            ├── xxhdpi/                    # drawable-xxhdpi
            └── xxxhdpi/                   # drawable-xxxhdpi
```

---

## Tools used

| Tool | Version | Purpose |
| --- | --- | --- |
| [`apktool`](https://github.com/iBotPeaches/Apktool) | 2.10.0 | Decode `AndroidManifest.xml`, `resources.arsc`, layouts and values; disassemble DEX → smali |
| [`jadx`](https://github.com/skylot/jadx) | 1.5.0 | Decompile DEX bytecode → readable Java sources |
| `unzip` | — | Extract the XAPK container and pull native libs from splits |

### Reproducing the decompilation

```bash
# 1. Extract the XAPK
unzip com.rstgames.durak-103.xapk -d xapk_extracted

# 2. Decode the base APK with apktool (resources + smali)
java -jar apktool.jar d -f -o decompiled/apktool xapk_extracted/com.rstgames.durak.apk

# 3. Decompile DEX → Java with jadx
jadx -d decompiled/jadx --no-res xapk_extracted/com.rstgames.durak.apk

# 4. Extract native libraries from each architecture split
for arch in arm64_v8a armeabi_v7a x86 x86_64; do
  unzip -o xapk_extracted/config.${arch}-103.apk -d splits_extracted/${arch}
done

# 5. Decode language / density splits with apktool
for split in de en es fr ru uk hdpi mdpi xhdpi xxhdpi xxxhdpi; do
  java -jar apktool.jar d -f -o splits/${split} xapk_extracted/config.${split}-103.apk
done
```

---

## Observations

- The base APK ships **4 DEX files** (`classes.dex`, `classes2.dex`, `classes3.dex`,
  `classes4.dex`) — totalling 7 644 smali files. Jadx produced **4 773 Java files**
  (a few classes failed to decompile cleanly, which is expected for obfuscated /
  DexProtector-protected code).
- Native libraries present per architecture:
  `libalice.so`, `libdatastore_shared_counter.so`, `libdexprotector.so`,
  `libgdx.so`, `libgdx-freetype.so`. The presence of `libgdx.so` indicates the
  game UI is built on top of the **libGDX** framework, and `libdexprotector.so`
  indicates **DexProtector** is used for runtime code protection.
- The app is localized in at least 6 base languages: German, English, Spanish,
  French, Russian, Ukrainian (with regional variants for English, Spanish, French).
- Density splits cover the standard bucket set: `mdpi`, `hdpi`, `xhdpi`, `xxhdpi`,
  `xxxhdpi`.
