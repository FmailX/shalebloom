<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom — native Rust server port for Java Edition 1.21.1"></a></p>

<p align="center"><strong>JAR readiness</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="JAR readiness"></a></p>

<sub>This tracks verified milestones, not lines of code. The build is in final validation.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server port for Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Report a bug" src="https://img.shields.io/badge/Report%20a%20bug-8E4B66?style=for-the-badge"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Browse issues" src="https://img.shields.io/badge/Browse%20issues-344B61?style=for-the-badge&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Releases" src="https://img.shields.io/badge/Releases-24685E?style=for-the-badge"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Support on Boosty" src="https://img.shields.io/badge/Support%20on%20Boosty-A9572B?style=for-the-badge&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Contact on Discord" src="https://img.shields.io/badge/Contact%20on%20Discord-505DC1?style=for-the-badge&amp;logo=discord&amp;logoColor=white"></a></p>

## What is Shalebloom?

Shalebloom is a standalone server for hosting multiplayer worlds in **Minecraft: Java Edition 1.21.1 on Linux (x86-64)**. It adapts [Soulshale](https://github.com/hthoene/soulshale) to run 1.21.1 natively, not just to let older clients connect. This repository is where you can follow development, report issues and download verified builds once they are released.

The **server engine** accepts connections, runs the world one tick at a time, generates chunks and saves world data. Shalebloom compiles that engine from Rust into a native Linux executable. The `server.jar` packages it with a Java launcher, so the startup command is still `java -jar server.jar`. Java Edition is the game edition, not the language of the engine.

### Why Rust?

- **Memory control.** The Rust engine manages memory through [ownership](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), without relying on a garbage collector.
- **Room to optimize.** Native code and control over data layout let us tune memory use, chunk loading and tick time. Lower RAM usage and more consistent ticks are goals, not measured advantages over Paper.
- **Compatibility is separate.** A JAR launcher does not make Shalebloom a drop-in replacement for Paper or Spigot. World migration and Java plugin compatibility are tested separately and are not guaranteed.

> [!NOTE]
> **In development.** No builds have been published for download. Test builds are not for production servers or original worlds.

## At a glance

| | Target |
| :--- | :--- |
| Game version | Minecraft: Java Edition **1.21.1** |
| Engine | Native **Rust** |
| Distribution | Linux `server.jar` launcher |
| Release status | Pre-release validation pending |

## Downloads

Verified builds and SHA-256 checksums will appear under [Releases](https://github.com/FmailX/shalebloom/releases). No artifacts have been published.

## What gets validated

- The packaged server starts through `java -jar`.
- A 1.21.1 client can join and play in a test world.
- The world survives a save and restart without an unintended format upgrade.

## Performance

Comparison with Paper 1.21.1 is planned. There are no benchmark results yet.

Tests will use the same hardware, world copies, view and simulation distances, and scripted player workload. We'll run each scenario multiple times and report median and p95 tick time (MSPT), peak process memory (RSS), and CPU usage. World generation and play in pre-generated chunks will be measured separately, with exact builds and settings recorded alongside the results.

## Feedback

Use the bug report form for reproducible problems. Ideas and questions are welcome in Issues; keep related follow-ups in the same thread. Please write in English, Russian or Ukrainian.

## Credits

**1.21.1 port and distribution:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), distributed upstream under [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). Release artifacts will retain applicable upstream notices.

[Shalebloom JAR terms](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

An unofficial project. Not affiliated with or endorsed by Mojang or Microsoft.
