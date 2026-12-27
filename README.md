<p align="center"><a href="https://github.com/FmailX/shalebloom">← All Minecraft versions</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/banner.svg" width="100%" alt="Shalebloom — native Rust server port for Java Edition 1.21.1"></a></p>

<p align="center"><strong>Cross-platform Beta release readiness</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/jar-progress.svg?status=published-beta-0.2.3-beta" width="520" alt="Cross-platform Beta release readiness"></a></p>

<sub>Shalebloom 0.2.3-beta released on 27 December 2026 for Linux and Windows. 100% refers to the Beta release milestone, not complete Vanilla parity or universal compatibility.</sub>

> [!WARNING]
> **WorldGuard safety scope:** 7.0.12 failed region access checks on 0.2.1-beta and unpatched 0.2.2-beta. Shalebloom 0.2.3-beta includes the exact automatic repair; Linux passed all seven region checks before and after restart (14/14), and refused known unsafe stock with the repair unavailable before listening. Windows-specific region tests and unknown/custom configurations remain unverified. Do not rely on this experimental Beta for production access control. See [compatibility notes](COMPATIBILITY.md).
> **Known gameplay issue:** wheat may disappear on hydrated farmland; reproduced on 0.2.2-beta and 0.2.3-beta. A separate fix is being developed.


<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom icon"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server port for Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64" src="https://img.shields.io/badge/Windows%20x64-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Report a bug" src="https://img.shields.io/badge/Report%20a%20bug-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Browse issues" src="https://img.shields.io/badge/Browse%20issues-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Releases" src="https://img.shields.io/badge/Releases-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Support on Boosty" src="https://img.shields.io/badge/Support%20on%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Contact on Discord" src="https://img.shields.io/badge/Contact%20on%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Beta at a glance

A native Rust server for **Minecraft: Java Edition 1.21.1** on **Linux x86-64 and Windows x64**. One server JAR, Java 21+. Java plugin support is partial and uses an optional compatibility layer.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/startup.en.png" width="1000" alt="Shalebloom Beta Linux startup benchmark"></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/performance-loop-02.en.webp" width="960" alt="Shalebloom Beta Linux benchmark animation"></a></p>

The charts compare Linux measurements of the cross-platform build. Windows compatibility was tested separately; no Windows performance comparison is implied.

[Full benchmark and methodology](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.md) · [Development and verification](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md)

## What is Shalebloom?

Shalebloom is a standalone server for hosting multiplayer worlds in **Minecraft: Java Edition 1.21.1 on Linux x86-64 and Windows x64**. It adapts [Soulshale](https://github.com/hthoene/soulshale) to run 1.21.1 natively, not just to let older clients connect. This repository is where you can follow development, report issues and download the published Beta.

The **server engine** accepts connections, runs the world one tick at a time, generates chunks and saves world data. Shalebloom compiles that engine from Rust into native Linux and Windows executables. The `server.jar` packages it with a Java launcher, so the startup command is still `java -jar server.jar`. Java Edition is the game edition, not the language of the engine.

### Why Rust?

- **Memory control.** The Rust engine manages memory through [ownership](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), without relying on a garbage collector.
- **Room to optimize.** Native code and control over data layout let us tune memory use, chunk loading and tick time. Lower RAM consumption was measured in the controlled scenarios below; overall tick consistency and capacity are not established.
- **Compatibility is separate.** A JAR launcher does not make Shalebloom a drop-in replacement for Paper or Spigot. World migration and Java plugin compatibility are tested separately and are not guaranteed.

> [!NOTE]
> **Public Beta.** Experimental build for isolated test servers and copies of worlds. Microsoft-authenticated graphical login and signed chat have not been independently verified. Not intended for production.

## At a glance

| | Target |
| :--- | :--- |
| Game version | Minecraft: Java Edition **1.21.1** |
| Engine | Native **Rust** |
| Distribution | Single `server.jar` launcher for Linux / Windows |
| Release status | [Public Beta 0.2.3-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · Pre-release |

## Downloads

[Download Linux / Windows Beta (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/SHA256SUMS) · [Release notes and installation](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · [Changelog](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/CHANGELOG.md)

[Native port source (review patch)](https://github.com/FmailX/shalebloom/tree/main/source) · [Source terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md)

The native source patch is available for inspection. It does not yet include every separate Java bootstrap source file; a full reproducible JAR source distribution is not claimed.

**0.2.3-beta:** Bundles pinned automatic WorldGuard 7.0.12/CoreProtect CE 23.0 repair resources, with fail-closed startup for known unsafe WorldGuard configurations. Linux checks passed 14/14 region protection, 10/10 CoreProtect, and 12/12 QuickShop purchase/display over first and warm starts; Windows QuickShop startup and wire checks passed. Repeat metadata cache verification and native random-tick eligibility optimized; paired leaf/grass/lava mechanics matched the previous release. See [release notes](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) and [corresponding source](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta-source.tar.gz). No new performance comparison.

**0.2.1-beta:** Fixes official WorldEdit Bukkit 7.3.8 and 7.3.9 with Open Bukkit Layer 0.1.37. The verified separate adapter is installed automatically when auto-setup/auto-update permit it; custom adapters and world data are preserved. Tested on Linux and native Windows 11.

**0.2.0-beta:** Linux and Windows x64 in one JAR. Native payload integrity is verified; Windows paths with spaces and Unicode work in tested scenarios. Windows Open Bukkit Layer installs from the separate verified adapter archive when plugins are present. Back up worlds before updating.

> [!WARNING]
> **Windows Smart App Control:** the unsigned native engine may be blocked when Smart App Control is enabled; this happened in testing. A BAT file does not bypass this protection. Use Linux or wait for a trusted signed build if blocked. Do not disable your security protection.

### Windows start.bat (Java 21+)
Rename the downloaded file to `server.jar` and create `start.bat` alongside it:
```bat
@echo off
cd /d "%~dp0"
java -jar server.jar nogui
pause
```

Linux: `java -jar server.jar nogui`. First launch downloads official Minecraft 1.21.1 files from Mojang and prepares local reports. Accept the EULA only if you agree. Use an unprivileged user. Optional Bukkit plugins require Java 25+ and the separate Open Bukkit Layer.

**Experimental first-start cache preparation (Linux, optional).** On a machine with sufficient free RAM, you can try `java -Dshalebloom.cache.parallel=true -jar server.jar nogui` for the first start. The launcher enables at most two preparation workers only if Java sees at least four processors and 3 GiB of total RAM; this is not a free-memory guarantee. The default is off. Leave the normal command for an already prepared cache or a memory-constrained machine. This option is not a guaranteed speedup, and Windows performance has not been qualified.

### RAM recommendations (Linux and Windows)

Shalebloom normally adapts its native memory usage automatically. Start with the default command above. If you share a machine with other services, you can set a **native memory budget** in MiB instead of using Paper-style Java heap flags.

**Windows — start.bat (example: 4 GiB budget):**
```bat
@echo off
cd /d "%~dp0"
set "SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096"
java -jar server.jar nogui
pause
```

**Linux — terminal (same budget):**
```bash
SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096 java -jar server.jar nogui
```

Alternatively, edit the existing `[performance.budget]` section in `soulshale.toml` (do not duplicate the section) and restart:
```toml
[performance.budget]
memory = 4096
```

| Suggested server budget | Starting scenario |
| :--- | :--- |
| 2048 MiB (2 GiB) | Small test/world server, preferably no Java plugins |
| 4096 MiB (4 GiB) | Small plugin server or a world with more active chunks |
| 8192 MiB (8 GiB) or more | Heavier worlds, exploration or multiple plugins |

These are conservative starting settings, not measured player-capacity guarantees or minimum system requirements. Leave additional free RAM for the OS, other applications, first-start preparation and JVM overhead. For example, on a machine with 8 GiB total, start with a 4 GiB budget if other services also run. Reduce view and simulation distances if memory pressure is high.

> [!IMPORTANT]
> This budget guides native cache sizing; it is **not a hard RAM cap or preallocation**. `-Xms` and `-Xmx` before `-jar` affect the launcher JVM, not the Rust engine or the separate Open Bukkit Layer's own heap. With Java plugins, keep additional headroom and use the layer's JVM configuration if necessary. Check the startup `Hardware: ... budget ...` line and monitor actual memory under load. For a strict total process-group limit, use a hosting panel or OS/container resource controls.

[Upstream memory configuration reference (base revision)](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/docs/configuration.md#performancebudget)

## What gets validated

- The packaged server starts through `java -jar`.
- A 1.21.1 client can join and play in a test world.
- The world survives a save and restart without an unintended format upgrade.

## Performance

**Linux benchmark of cross-platform 0.2.0-beta QA4:** 18 startup trials and 3 load runs in one session, AMD EPYC 9V45, four assigned logical CPUs, 9967 MiB RAM, Java 21, no plugins. The 0.2.0-beta published JAR had identical executable payloads; its documentation was updated. These numbers are not Windows performance measurements.

| Engine | Cold first chunk | Warm first chunk | Warm RSS | 64-villager RSS | Observed ticks/s |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Beta | 105.32 s | 2.06 s | 204 MiB | 151 MiB | 20.01 |
| Paper 1.21.1 (133) | 108.67 s | 41.42 s | 991 MiB | 1320 MiB | 20.31 |
| Spigot 1.21.1 (4344) | 81.58 s | 40.32 s | 648 MiB | 781 MiB | 18.11 |

Observed progression above 20 reflects catch-up/sampling, not sustained TPS above 20. The results apply to the tested scenarios, not a guarantee of overall superiority or capacity. Cold starts are slower than Spigot in this test.

[Full comparison and methodology](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.md)

## Capabilities and plugins (Beta)

The native Linux and Windows x64 server targets Minecraft: Java Edition 1.21.1. Test clients joined and loaded chunks; world saves, entity and chest persistence, and selected block and world-migration scenarios were checked. This is not a claim of full Vanilla parity.

**Client versions:** Native Java connections target Minecraft 1.21.1 (protocol 767). Isolated TCP tests on the published 0.2.1-beta JAR verified login and initial chunk delivery for protocols 47, 340, 766, 767 and 768 using separate Velocity + ViaVersion/ViaBackwards/ViaRewind. Direct Bukkit Via initialization failed. Built-in cross-version translation remains disabled; full gameplay and anti-duplication compatibility are not established. [Test results and limitations](COMPATIBILITY.md).

**Optional source-only experiment (27 December):** [stone fallback for 28 reviewed full cubes](source/stone-fallback/README.md). ViaBackwards on a separate pinned proxy displays missing block identifiers as stone, without changing server-side items or blocks. 33 block states verified simultaneously on actual protocol clients 1.8, 1.12.2, 1.16.5, 1.19.3 and 1.21.1; supported states and fresh 1.8/1.12.2 chunks were correct. Survival placement, repeat claims, throwing and pickup preserved canonical item identities in tested cases. Not universal cross-version safety; no updated JAR.


**Maintenance source update:** [Native 767 protocol policy and verified tests](source/native-767-maintenance/README.md) (source only; published JAR unchanged).

- **Native:** Linux shared libraries and Windows DLLs targeting the Soulshale plugin ABI. Rust is a supported option, not a requirement; binaries must match the host architecture and ABI. This candidate does not promise support for plugins written for a different Rust server.
- **Java Bukkit/Spigot/Paper plugins:** supported on a compatibility basis through the optional Open Bukkit Layer, not directly by the Rust engine. Shalebloom’s Java launcher targets Java 21; the pinned Open Bukkit Layer 0.1.37 needs Java 25+. The layer is not bundled. Compatibility varies, especially for plugins that rely on Paper or Minecraft internals (NMS).
- **Verification:** LuckPerms 5.5.71 and WorldEdit 7.3.9 set/undo/block orientation were rechecked on exact Beta 0.1.0-beta.1 with the separate corrected Open Bukkit Layer adapter (Java 27). QA4 additionally verified LuckPerms 5.5.71 on actual Windows, including automatic installation of the pinned local GNU adapter, corrupt archive rejection and permission persistence. No universal plugin compatibility or Fabric/NeoForge mod support is claimed.

[Plugin architecture in the upstream docs](https://docs.soulshale.org/how-soulshale-works/plugins)


## Feedback

Use the bug report form for reproducible problems. Ideas and questions are welcome in Issues; keep related follow-ups in the same thread. Please write in English, Russian or Ukrainian.

## Credits

**1.21.1 port and distribution:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), created by [Hannes Thöne (@hthoene)](https://github.com/hthoene) and developed with the [Soulshale contributors](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom is an independent 1.21.1 port, not an official Soulshale release.

[Official site](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Upstream revision `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Apache-2.0 LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Upstream NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Shalebloom JAR terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SHALEBLOOM.md)

[License scope](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Source terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md) — these apply only to original Shalebloom modifications for which Noxar holds rights; upstream Apache-2.0 rights are unaffected.

An unofficial project. Not affiliated with or endorsed by Mojang or Microsoft.


<sub>AI tools assisted in the development of Shalebloom.</sub>
