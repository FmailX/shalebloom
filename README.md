<p align="center"><img src="./banner.svg" width="100%" alt="Shalebloom — native Rust server port for Java Edition 1.21.1"></p>

# Shalebloom

**A native Rust server port for Minecraft: Java Edition 1.21.1.**

Shalebloom adapts [Soulshale](https://github.com/hthoene/soulshale) to run **1.21.1 natively**. The target is a standalone Linux server with a familiar `java -jar` entry point, not a newer server that merely accepts older clients.

> [!NOTE]
> **In development.** There is no downloadable build yet. Do not use this repository on a production server or point an experimental build at an original world.

## At a glance

| | Target |
| :--- | :--- |
| Game version | Minecraft: Java Edition **1.21.1** |
| Engine | Native **Rust** |
| Distribution | Linux `server.jar` launcher |
| Release status | Pre-release validation pending |

## Downloads

Verified server builds and their checksums will appear under [Releases](../../releases). No artifacts have been published.

## What gets validated

- The packaged server starts through `java -jar`.
- A 1.21.1 client can join and play in a test world.
- Worlds survive a save and restart without an unintended format upgrade.
- Performance claims are measured against an equivalent workload, not inferred from the implementation language.

## Credits

**1.21.1 port and distribution:** Noxar. **Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), distributed upstream under [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). Release artifacts will retain applicable upstream notices.

An unofficial project. Not affiliated with or endorsed by Mojang or Microsoft.
