<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom — native Rust server port for Java Edition 1.21.1"></a></p>

<p align="center"><strong>Linux Beta release readiness</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg?status=published-beta-0.1.1-beta" width="520" alt="Linux Beta release readiness"></a></p>

<sub>Linux Beta 0.1.1-beta released on 24 December 2026. 100% refers to this Beta release milestone, not complete Vanilla parity or universal compatibility.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server port for Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Report a bug" src="https://img.shields.io/badge/Report%20a%20bug-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Browse issues" src="https://img.shields.io/badge/Browse%20issues-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Releases" src="https://img.shields.io/badge/Releases-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Support on Boosty" src="https://img.shields.io/badge/Support%20on%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Contact on Discord" src="https://img.shields.io/badge/Contact%20on%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Linux Beta at a glance

A native Rust server for **Minecraft: Java Edition 1.21.1** on **Linux x86‑64**. Start the server JAR with **Java 21**. Java plugin support is partial and uses an optional compatibility layer.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/showcase.en.svg" width="1000" alt="Linux Beta 0.1.0-beta.1 for Minecraft 1.21.1. Cold start, restart and memory compared with Paper and Spigot."></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/performance-loop-smooth.en.webp" width="960" alt="Animated performance matrix"></a></p>

The charts include startup and memory; a separate 64-villager scenario measures observed tick progression, RAM and CPU.

[Full benchmark and methodology](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.md) · [Build and world-save logs](https://github.com/FmailX/shalebloom/blob/main/DEVELOPMENT.md)

## What is Shalebloom?

Shalebloom is a standalone server for hosting multiplayer worlds in **Minecraft: Java Edition 1.21.1 on Linux (x86-64)**. It adapts [Soulshale](https://github.com/hthoene/soulshale) to run 1.21.1 natively, not just to let older clients connect. This repository is where you can follow development, report issues and download the published Beta.

The **server engine** accepts connections, runs the world one tick at a time, generates chunks and saves world data. Shalebloom compiles that engine from Rust into a native Linux executable. The `server.jar` packages it with a Java launcher, so the startup command is still `java -jar server.jar`. Java Edition is the game edition, not the language of the engine.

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
| Distribution | Linux `server.jar` launcher |
| Release status | [Public Beta 0.1.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · Pre-release |

## Downloads

[Download Linux Beta (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/Shalebloom-0.1.1-beta-Linux.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/SHA256SUMS) · [Release notes and installation](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · [Changelog](https://github.com/FmailX/shalebloom/blob/main/CHANGELOG.md)

**0.1.1-beta:** reduces repetitive overload warnings without changing tick scheduling or the world format. Back up your world, stop the server, replace the JAR, and restart. Performance figures below are from the independently measured Beta 1 build.

Linux x86-64, Java 21+. First launch downloads official Minecraft 1.21.1 files from Mojang and prepares local reports. Run in a new directory with `java -jar Shalebloom-0.1.1-beta-Linux.jar nogui`. Read and accept the Minecraft EULA if you agree. Use an unprivileged user.

## What gets validated

- The packaged server starts through `java -jar`.
- A 1.21.1 client can join and play in a test world.
- The world survives a save and restart without an unintended format upgrade.

## Performance

Exact Beta 0.1.0-beta.1 artifact; single virtual Linux host: **AMD EPYC 9V45 96-Core Processor**, four assigned logical CPUs (0,1,2,3), 9967 MiB reported RAM, Java 21. Three runs per engine and phase, plus separate 60-second 64-villager scenario. No plugins; one protocol client.

| Engine | Cold first chunk | Warm first chunk | Warm RSS | 64-villager RSS | Observed ticks/s |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom 0.1.0-beta.1 | 78.78 s | 1.20 s | 205 MiB | 150 MiB | 20.00 |
| Paper 1.21.1 (133) | 84.11 s | 37.76 s | 1074 MiB | 1108 MiB | 20.17 |
| Spigot 1.21.1 (4344) | 58.92 s | 33.22 s | 758 MiB | 1118 MiB | 19.26 |

These measured results apply only to the tested scenarios; not a claim of overall superiority, maximum capacity or full parity.

[Full comparison and methodology](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.md)

## Capabilities and plugins (Beta)

The native Linux x86-64 server targets Minecraft: Java Edition 1.21.1. Test clients joined and loaded chunks; world saves, entity and chest persistence, and selected block and world-migration scenarios were checked. This is not a claim of full Vanilla parity.

- **Native:** Linux shared libraries targeting the Soulshale plugin ABI. Rust is a supported option, not a requirement; binaries must match the host architecture and ABI. This candidate does not promise support for plugins written for a different Rust server.
- **Java Bukkit/Spigot/Paper plugins:** supported on a compatibility basis through the optional Open Bukkit Layer, not directly by the Rust engine. Shalebloom’s Java launcher targets Java 21; the pinned Open Bukkit Layer 0.1.37 needs Java 25+. The layer is not bundled. Compatibility varies, especially for plugins that rely on Paper or Minecraft internals (NMS).
- **Verification:** LuckPerms 5.5.71 and WorldEdit 7.3.9 set/undo/block orientation were rechecked on exact Beta 0.1.0-beta.1 with the separate corrected Open Bukkit Layer adapter (Java 27). No universal plugin compatibility, Windows or Fabric/NeoForge mod support is claimed.

[Plugin architecture in the upstream docs](https://docs.soulshale.org/how-soulshale-works/plugins)


## Feedback

Use the bug report form for reproducible problems. Ideas and questions are welcome in Issues; keep related follow-ups in the same thread. Please write in English, Russian or Ukrainian.

## Credits

**1.21.1 port and distribution:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), created by [Hannes Thöne (@hthoene)](https://github.com/hthoene) and developed with the [Soulshale contributors](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom is an independent 1.21.1 port, not an official Soulshale release.

[Official site](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Upstream revision `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Apache-2.0 LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Upstream NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Shalebloom JAR terms](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

An unofficial project. Not affiliated with or endorsed by Mojang or Microsoft.


<sub>AI tools assisted in the development of Shalebloom.</sub>
