<p align="center">
  <img src="screenshots/index1.png" alt="Universal VN" width="900" />
</p>

<p align="center">
  An Android-native multi-engine visual novel player. For features and compatibility limits, see <a href="SPEC.md">SPEC.md</a>.
</p>

The Christmas edition's desktop name is Universal VN Xmas and uses the Christmas icon by default; the classic icon option is kept. After an upgrade, the first cold start temporarily shows the "game frame" theme; the next cold start restores your previous configuration.

<p align="center">
  <img src="screenshots/index2.png" alt="Universal VN" width="900" />
</p>

Multiple themes (old screenshots; does not include the light/dark comparison or new themes)
<p align="center">
  <img src="screenshots/index3.png" alt="Universal VN" width="900" />
</p>

Many personalization options (partial)
<p align="center">
  <img src="screenshots/index4.png" alt="Universal VN" width="900" />
</p>

More extension features (partial; for third-party plugin support, see [docs/第三方APK运行时模块接入指南.md](docs/第三方APK运行时模块接入指南.md))
<p align="center">
  <img src="screenshots/index5.png" alt="Universal VN" width="900" />
</p>

Image upscaling (shared filter chain; historical configuration screenshot. For the principles, integration scope and verification boundaries, see [Graphics filter notes](docs/graphics-filters.md))
<p align="center">
  <img src="screenshots/index6.png" alt="Universal VN" width="900" />
</p>

## Thanks to all contributors!

<a href="https://github.com/SIRENA-Core/Tyranor-Next/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=SIRENA-Core/Tyranor-Next" />
</a>

## Supported scope

### Engines and game types

| Game type | Typical identifying features | Runtime |
| -------------------- | ------------------------------------------------------------------- | --- |
| Kirikiri / Kirikiri2 | `.xp3`, `startup.tjs` | Built-in engine |
| ONScripter | `nscript.dat`, `.nsa` | Built-in engine |
| Artemis | `system.ini`, `.pfs` | Built-in engine |
| SiglusEngine | `Gameexe.dat`/`Gameexe.ini`, `Scene.pck` (in root or `Data/`) | Built-in engine |
| RealLive | A valid `SEEN.TXT` (all 10,000 directory entries are checked), or `Gameexe.ini` + non-empty `SEEN####.TXT` | Built-in engine |
| AVG32 | `Gameexe.ini` + `SEEN.TXT` (`PACL`) or `SEEN###.TXT` (`TPC32`) | Built-in engine |
| UK2 (PC-98) | `UK2.CFG`, `*.MES` (with `<< UK2 TEXT Ver1.00 >>` header) | Built-in engine |
| FVP | `*.hcb`/`*.bch` scripts, resource packs such as `graph.bin`/`voice.bin` | Built-in engine |
| CMVS | `data/pack/script.cpz` + `start.ps3/ps2/pss`; the launch configuration can be chosen in per-game engine settings | Built-in engine |
| System35 | `*.ALD` (`SA.ALD` etc.; in root or `GAMEDATA/`), `System39.ain`/`System39.ini`/`*.wai`/`*.bgi`/`*.alk` | Built-in engine |
| System4 | `System40.ini` or `AliceStart.ini` (in root; `*.ain` is a supporting feature) | Built-in engine |
| SystemNNN | `spt/sys.spt` in the game directory (case-insensitive) | Built-in engine |
| Ethornell / BGI | `system.arc` or `system.<language>.arc` in root containing the BGI startup script `ipl._bp` | Built-in engine |
| SoftPAL | `data/archive.dat`; root `archive.dat`/`Script.src`; root `data.pac`/`csv.pac` + root `koikake.exe`, root `PAL.dll`, or `dll/Pal.dll` under root; at least three of `File/Text/Mem/Point.dat`. Matches from an existing engine take priority | Built-in engine |
| YU-RIS | `yscfg.dat`, `pac/*.ypf`, `YS*.DLL`, `.ymv` | External APK engine module |
| CatSystem2 | A combination of `config/startup.xml`, `*.int`, `*.cst`, `*.hg3`, `*.kcs`, etc. | External Winlator (scan and import only) |
| TyranoBuilder | `index.html`, `tyrano/` | Built-in engine |
| EasyRPG | RPG Maker 2000/2003 `RPG_RT.ldb` + `RPG_RT.lmt`, or EasyRPG-format `Easy_RT.edb` + `Easy_RT.emt` (same root directory; filenames are case-insensitive) | External APK engine module |
| RPG Maker XP | `.rgssad`, `Game.ini` + `Data/*.rxdata` | External APK engine module |
| RPG Maker VX | `.rgss2a`, `Game.ini` + `Data/*.rvdata` | External APK engine module |
| RPG Maker VX Ace | `.rgss3a`, `Game.ini` + `Data/*.rvdata2` | External APK engine module |
| mkxp-z | User-selected / internal alias `internal.mkxp-z` | External APK engine module |
| RPG Maker MV | `www/`, `js/rpg_core.js` | Built-in engine |
| RPG Maker MZ | `www/`, `js/rmmz_core.js` | Built-in engine |
| VN | `globalData.vndata` | Built-in engine |
| WebOther | Generic web games with `index.html` | Built-in engine |
| Ren'Py | `.rpa`, `game/script.rpy`, `game/options.rpy`, `renpy/` + `.rpy/.rpyc` | External APK engine module |
| Ruffle / Flash | Top-level `.swf`; root `index.html/index.htm` + a leaf directory with a single SWF | External APK engine module |
| Godot 3 / 4 | One lowercase `.pck` game package per game directory in shared storage; the major version is read from the file header | External APK engine module |
| MAGES. (Impacto) | Profiles are matched by exact case. Rules are taken from the installed host when available: upstream profiles check root entries (e.g. `SYSTEM.CPK` and `SCRIPT.cls` for `mo6tw`); the Windows/Steam version of Memories Off 6 checks `game.exe` and `data/` with `script.cpk` and `mes00.cpk`; the Steam version of STEINS;GATE checks `Game.exe` and `USRDIR/` with `script.mpk` and `system.mpk`. Directories that look like MAGES. but have no profile are listed as "not yet supported" and can still be tried | External APK engine module |
| ShiinaRio | Root contains both `RIO.INI` and a WARC 1.0–1.7 `.war` archive (filenames are case-insensitive) | External APK engine module |
| AGE | Root contains `SYS4INI.BIN` with an `S4IC` header (excluding `XSYS4`); matches the host's `tyn/profiles.json` (falls back to 13 built-in titles), or a `.alf` archive in the same directory | External APK engine module |
| Majiro | Root contains a Majiro V1/V2/V3 `.arc`, or `start.mjo` | External APK engine module |
| Minori | Root contains `scr.paz` and at least two companion core `.paz` files (`bg/sys/bgm/voice/se/mov/st.paz`, case-insensitive), all passing the PAZ XOR and 8-byte-aligned header checks (v1+ 36 bytes / v0 4 bytes) | External APK engine module |
| N2System | Matches the host manifest first; falls back to the built-in table when the host is not installed. Directories outside the table that have scripts and matching resources are marked unverified and can be launched, but playability is not guaranteed | External N2System host APK (Android 11+; from [v0.1.0](https://github.com/SIRENA-Core/Tyranor-Next-N2System/releases/tag/v0.1.0), can be fetched and checked for updates on the Engines page). Global and per-game engine settings control screen stretch, frame rate cap, swapping the gamepad confirm/cancel buttons, and rendering backend preference |
| AI5WIN | Root contains `AI5WIN.INI` / `AI5ENG.INI` / `syuusaku.ini` / `aiwin.ini` (case-insensitive) and the same directory has an `.arc` / `.awd` archive, `START.MES`, or an AI5-family EXE. The `--game` archive is inferred from `TITLE` in `[CONFIG]` (including Shift_JIS), e.g. `yuno` / `yuno-eng` / `shuusaku` | External AI5WIN host APK (from [v0.1.2](https://github.com/SIRENA-Core/Tyranor-Next-AI5WIN/releases/tag/v0.1.2), can be fetched and checked for updates on the Engines page). The host's signing certificate is verified. Shared storage is authorized through the host bootstrap. Saves are written to the game directory |
| PSP | `.pbp`, `.cso`, `.iso`, `.chd` | External emulator |
| Nintendo Switch | `.nsp`, `.xci`, `.nca`, `.nro` | External emulator |

- **Built-in engines** ship with the app and need no separate installation.
- **External APK engine modules** must be installed separately. You can open the external download link from the Engines page, module settings, or game actions; if a module is missing at launch, the app also offers a way to get it. Modules that support update checks show "Download latest version", which opens the project's release page. Returning to the app after installing rechecks the version.
- **External emulators** must be installed separately; launching a game hands off to the matching emulator.

### Platform and file requirements

- Android 8.0 (API 26) and above.
- The native engine libraries currently ship only for `arm64-v8a`, so the device must be a 64-bit ARM device.
- Game directories must be in local storage that Android can access and must be authorized through the Storage Access Framework (SAF). Engines that read shared storage directly guide you through authorization when permissions are insufficient: Android 8–10 uses the system app storage permission; Android 11 and above uses "All files access". On Android 10, the Downloads entry can resolve indexed local game directories through MediaStore.
- Actual compatibility depends on the game's engine version, archive/encryption method, and script features. Special modified versions may require adjusting engine settings or patches.
- **Garbled BGI story text**: in per-game settings, change the story text encoding to "Auto" or a specific encoding, then exit and reopen the game. Auto is recommended for mixed character names, backlog, and short Chinese sentences with English punctuation. The old global Shift-JIS setting is treated as Auto after upgrading; GBK and per-game choices are kept. If you need a fixed Shift-JIS, select it again and save in the new version.

### Diagnostic logs

Under "Tools → Log diagnostics" you can view recent app errors, built-in engine failures, and available crash records. The list can be filtered by source, level, and time; the startup diagnostic ID links records from the same launch. Logs are stored only on this device, kept for at most 7 days, and the total limit for the app's private diagnostic files is 32 MiB. You can export a redacted ZIP manually or clear the records. If concurrent rotation prevents the list from being read in full, retry; a read failure is never shown as an empty list. Diagnostics do not include full native logs; runtime errors in external players still need to be reported by the corresponding app. [Diagnostic scope](SPEC.md#诊断日志)

## Contributing

Contributions to development and maintenance are welcome!

Before opening a pull request, please read the [contribution guide](./CONTRIBUTING.md).
Pull requests that do not meet the contribution guide may be rejected.
Code must match the overall project style and must not introduce new problems.
Run the review process described in AGENTS.md before submitting.
If code looks obviously wrong at a glance, it will be rejected.

## Technical architecture

Development and maintenance docs: [Repository guidelines](AGENTS.md) · [Architecture](ARCHITECTURE.md) · [Feature spec and acceptance checklist](SPEC.md) · [Domain glossary](CONTEXT.md) · [Built-in engine host integration guide](docs/内置引擎宿主接入指南.md) · [Changelog](CHANGELOG.md). Topic plans and the `.archify/` diagrams keep the context they were generated in; the current implementation is defined by the source code and the architecture and spec documents above.

## Visual documentation

The `.archify/` directory contains a set of interactive diagrams generated from the current code and checked automatically (schema validation + real browser rendering). Each one is a self-contained HTML file that you can open directly in a browser to zoom, search/focus nodes, switch light/dark themes, and export images. Each directory also keeps an editable `candidate.json` source and a validation receipt, so the diagrams can be re-rendered with the archify skill.

| Diagram | Type | Covers |
| --- | --- | --- |
| [System overview](.archify/架构图-系统总览-20261006-022735/architecture-overview.html) | Architecture | Three-layer architecture, main process / engine process boundaries, external modules and emulators, online service integration |
| [Engine runtime and native plugin system](.archify/架构图-引擎运行时-20261006-022735/architecture-engine-runtime.html) | Architecture | Plugin supply chain, host and JNI bridge, prebuilt runtime libraries, Rust XP3 and Web shell |
| [App feature map](.archify/功能图-应用功能地图-20261006-022735/architecture-feature-map.html) | Feature map | 6 feature areas × 18 capabilities and their implementing components |
| [Game scan and import flow](.archify/流程图-游戏扫描入库-20261006-022735/workflow-scan-import.html) | Flow chart | SAF authorization, directory traversal, engine detection priority chain, incremental merge and Room storage |
| [Game launch orchestration flow](.archify/流程图-游戏启动编排-20261006-022735/workflow-launch-orchestration.html) | Flow chart | Four-way routing (Android / emulator / external module / built-in engine) and confirmation before launch |
| [KiriKiri launch request sequence](.archify/时序图-KiriKiri启动-20261006-022735/sequence-kirikiri-launch.html) | Sequence diagram | Full chain: plugin assurance → SAF mirror → Intent → JNI bridge → TVP ready |
| [Game library data and cover pipeline](.archify/数据流图-游戏库与封面-20261006-022735/dataflow-library-covers.html) | Data flow | Collection, detection, Room as the authoritative store, prefs mirror, cover cache and consumers |
| [RPG Maker MV/MZ save lifecycle](.archify/生命周期图-存档互通-20261006-022735/lifecycle-save-interop.html) | Lifecycle diagram | Interop sync, format conversion, deferred resume on foreground, and abort states |

## Build

On every online build, Gradle automatically resolves the latest release from [krkrwgpu3-android Releases](https://github.com/SIRENA-Core/krkrwgpu3-android/releases) (the tag must be `native-arm64-*`), downloads the arm64-v8a `libkrkrwgpu3.so`, and verifies it against that release's `SHA256SUMS`. The resolved result is recorded in `build/krkrwgpu3-runtime/runtime.properties`. You can run `./gradlew fetchKrkrWgpu3Runtime` in advance; `--offline` reuses the last verified cache. See [Offline builds and updates](docs/standards/build-and-release.md#krkrwgpu3-运行库).

The SystemNNN runtime is downloaded at a pinned version from the [SystemNNN-Emberfall Release](https://github.com/SIRENA-Core/SystemNNN-Emberfall/releases/tag/native-arm64-810a494-3) as the single arm64-v8a library `libsystemnnn.so`, and verified against the [locked SHA-256](gradle/systemnnn.properties). You can run `./gradlew fetchSystemNnnRuntime` in advance. See [SystemNNN runtime](docs/standards/build-and-release.md#systemnnn-运行库).

To build a local APK or run App lint, prepare the runtime artifacts described in the [Siglus runtime notes](engine/patches/siglus/README.md) first. The Android CI and beta release builds compile the Siglus runtime from upstream `main` during the build.

```bash
# Build the debug APK
./gradlew assembleDebug --no-daemon
```

The output is in `app/build/outputs/apk/debug/`. Both the app and engine layers use the Android SDK platform `android-37.2`.

CI uses JDK 17. The Gradle Wrapper 9.9.3 and AGP 9.5.3 use Build Tools 37.0.0; the JNI bridge uses NDK 30.0.16248370 and CMake 4.1.2. On Windows, use `./gradlew.bat`. Run JVM regression tests with `./gradlew testDebugUnitTest --no-daemon`. For the SDK installation and the locked NDK r28 process, see [Build configuration](docs/standards/build-and-release.md#android-sdk-与原生工具链). For device acceptance boundaries, see [AGENTS.md](AGENTS.md#构建). Apart from krkrwgpu3, SystemNNN, and Siglus, the bundled runtime libraries are prebuilt files in the repository.

## Directory structure

```
app/
├── src/main/java/com/tyranor/next/
│   ├── core/      Functional abstraction layer: scanning, launching, engine modules, covers, play status, saves, patches, archive unpacking, settings, authorization, networking (shared HTTP layer), updates
│   ├── ui/        UI layer: main screen, game page, settings, dialogs, shared components
│   └── theme/     Compose / Miuix theme, color tone, light/dark adaptation
├── src/main/assets/rtp/    App-owned RTP resources
├── src/main/nativeplugins/ Plugin manifests and app-only plugin sources
├── build/generated/assets/ Build-generated engine/ shared scripts and nativeplugins/ plugin assets (.zip.xz)
├── schemas/                Room schemas (committed with code)
└── src/{test,androidTest,releaseProbe}/ JVM, device, and release probe tests

engine/
├── src/main/java/          Low-level engine host, bridge code, and runtime entry points
├── src/main/cpp/           Locally compiled Native/JNI and graphics bridge
├── src/main/assets/        Low-level engine resources and shared engine script sources
├── src/main/nativeplugins/ Shared native plugin .so sources
├── src/main/jniLibs/       Prebuilt native runtime libraries (arm64-v8a)
├── src/test/              JVM regression tests and Node Web bridge harness
└── rust/                   XP3 unpacking Rust source (xp3 parsing and KSD mode-2 hidden decoding; license in LICENSE.usefulunpack)

buildSrc/, tools/, .github/workflows/  Build checks, tools, and CI
docs/, .archify/                       Topic plans, review records, and visualizations
```

## License

This project is released under the **GNU General Public License v3.0 or later** (GPL-3.0-or-later). See [LICENSE](LICENSE).

The `engine/` runtime was reverse-engineered from the Tyranor emulator and is partly based on GPL-2.0 projects upstream such as Kirikiroid2 and ONScripter. This project is distributed under GPL-3.0-or-later; derivative works must follow the GPL-3.0-or-later terms and provide complete source code with the distribution. Each bundled engine runtime and third-party dependency remains under its own license; see the table below and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

| Runtime | Upstream | License | Provenance and license text |
| --- | --- | --- | --- |
| Siglus / RealLive / AVG32 / UK2 | [siglus_rs](https://github.com/xmoezzz/siglus_rs) | MPL-2.0 | [CI build source and verification](engine/patches/siglus/README.md), [license text](engine/src/main/assets/siglus-stage-size/LICENSE.MPL-2.0.txt) |
| FVP | [rfvp](https://github.com/xmoezzz/rfvp) | MPL-2.0 | [`1f0c279` build source and checksums](engine/src/main/assets/licenses/fvp/upstream-source.txt), [license text](engine/src/main/assets/licenses/fvp/MPL-2.0.txt) |
| Ethornell / BGI | [ethornell-rs](https://github.com/xmoezzz/ethornell-rs) | MPL-2.0 | [Source origin and license](engine/src/main/assets/licenses/ethornell/upstream-source.txt), [local patches](tools/ethornell/patches/README.md) |
| SoftPAL | [sena-rs](https://github.com/Weiss-UltimateSavior/sena-rs) | MPL-2.0 | [Build source and checksums](engine/src/main/jniLibs/arm64-v8a/libsena.provenance.json), [local patch](tools/sena/patches/0001-audio-master-mute.patch) |
| CMVS | [cmvs-rs](https://github.com/Weiss-UltimateSavior/cmvs-rs) | MIT OR Apache-2.0 | `tools/cmvs/` |
| SystemNNN | [SystemNNN-Emberfall](https://github.com/SIRENA-Core/SystemNNN-Emberfall) (pinned single-library Release download; the original SystemNNN was developed by tinyan) | GPL-2.0-only | [Corresponding source and build records](engine/src/main/assets/licenses/systemnnn/ffmpeg-source.txt), [attribution and license](engine/src/main/assets/licenses/systemnnn/upstream-source.txt) |
| System35 | [xsystem35-sdl2](https://github.com/kichikuou/xsystem35-sdl2) | GPL-2.0-or-later | `engine/xsystem35/BUILD.md`, `engine/xsystem35/licenses/` |
| System4 | [xsystem4](https://github.com/nunuhara/xsystem4) / [libsys4](https://github.com/nunuhara/libsys4) | GPL-2.0-or-later | `engine/xsystem4/BUILD.md`, `engine/xsystem4/licenses/` |
| Anime4K shaders | [bloc97/Anime4K](https://github.com/bloc97/Anime4K) | MIT | `engine/src/main/assets/anime4k/` |
| VN-SR C08 / C12 / C16 | [AAAA1111-Lab/VN-SR](https://github.com/AAAA1111-Lab/VN-SR) | MIT | [VN-SR filter set](docs/vnsr-filters.md) |

The System35 / System4 sources come from the corresponding forks (pinned commits). The complete license texts for the build scripts, patch records, and static dependencies (SDL2, freetype, libwebp, libsndfile, etc.) are in the BUILD.md files and `licenses/` directories listed above.

The System4 runtime includes libjpeg-turbo. The IJG license requires distributed documentation to include this notice: **This software is based in part on the work of the Independent JPEG Group.** (Original text: `engine/xsystem4/licenses/README.ijg`; license notes: `engine/xsystem4/licenses/libjpeg-turbo-LICENSE.md`)

## Acknowledgements
- [Kirikiroid2](https://github.com/zeas2/Kirikiroid2): Kirikiroid2 engine
- **Tyranor emulator**: the basis for the reverse-engineered rewrite of this project's engine runtime and core architecture
- [Artemis-Compat](https://github.com/Weiss-UltimateSavior/artemis-compat): in-house compatibility core
- [siglus_rs](https://github.com/xmoezzz/siglus_rs) (MPL-2.0): Rust rewrite and multi-platform port of SiglusEngine / RealLive / AVG32 / UK2, the runtime for these four engines
- [rfvp](https://github.com/xmoezzz/rfvp) (MPL-2.0): Rust rewrite and multi-platform port of the FVP engine, the FVP runtime
- [sena-rs](https://github.com/Weiss-UltimateSavior/sena-rs) (MPL-2.0): Rust reimplementation and Android port of the SoftPAL engine, the SoftPAL runtime. The embedded MS PGothic font comes from upstream (copyright RICOH / RYOBI IMAGIX) and is redistributed with the runtime as the upstream artifact provides it
- [xsystem35-sdl2](https://github.com/kichikuou/xsystem35-sdl2) (GPL-2.0-or-later): open-source reimplementation of the AliceSoft System 3.x engine (SDL2 port), the System35 runtime; depends on [SDL2](https://github.com/libsdl-org/SDL) / [SDL2_mixer](https://github.com/libsdl-org/SDL_mixer) (zlib), [freetype](https://freetype.org/) (FTL/GPLv2), and [libwebp](https://chromium.googlesource.com/webm/libwebp) (BSD-3-Clause)
- [xsystem4](https://github.com/nunuhara/xsystem4) and [libsys4](https://github.com/nunuhara/libsys4) (GPL-2.0-or-later): open-source reimplementation of the AliceSoft System 4 engine and its low-level library, the System4 runtime. The Android build refers to [xsystem4-android](https://github.com/kichikuou/xsystem4-android) (kichikuou) as a factual reference only. Depends on [libsndfile](https://github.com/kichikuou/libsndfile) (LGPL-2.1-or-later, `xsystem4` branch) and others; see "License"
- **RinneMobile**: reference and implementation for several features, including game scan identification, SAF path mapping logic, independent save mapping, and krkrwgpu3
- [Miuix](https://github.com/compose-miuix-ui/miuix): settings UI component library
- [Anime4K](https://github.com/bloc97/Anime4K) (bloc97, MIT): real-time upscaling for KRKR game images (line-reconstruction CNN shaders)
- [OnscripterYuri](https://github.com/YuriSizuku/OnscripterYuri): ONS engine
- [UsefulUnpack](https://github.com/znso4pa/usefulunpack) (znso4pa, MIT): Rust implementation of XP3 / KSD unpacking (source of `lib.rs` / `common.rs` / `ksd.rs` in `engine/rust`; license in `engine/rust/LICENSE.usefulunpack`)
- [corescript](https://github.com/rpgtkoolmv/corescript) (MIT): reference implementation of the RPG Maker MV engine (TynMV-0.1)
- [@安音](https://www.pixiv.net/users/8182248): thanks for the original logo artwork, which this project used before the current temporary logo.
