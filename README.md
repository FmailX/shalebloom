<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom — native Rust server port for Java Edition 1.21.1"></a></p>

<p align="center"><strong>JAR readiness</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="JAR readiness"></a></p>

<sub>This tracks verified milestones, not lines of code. The build is in final validation.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server port for Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><code>RUST</code> · <code>JAVA EDITION 1.21.1</code> · <code>LINUX TARGET</code></p>
<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><strong>Report a bug</strong></a> · <a href="https://github.com/FmailX/shalebloom/issues">Browse issues</a> · <a href="https://github.com/FmailX/shalebloom/releases">Releases</a></p>
<p align="center"><a href="https://boosty.to/fmalix/donate">Support development</a> · <a href="https://discord.com/users/571002723294773261">Contact on Discord</a></p>

Shalebloom adapts [Soulshale](https://github.com/hthoene/soulshale) to run **1.21.1 natively**. The target is a Linux server with a familiar `java -jar` entry point, not a newer server that merely accepts older clients.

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
