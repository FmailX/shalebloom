<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-banner.svg" width="100%" alt="Shalebloom — native Rust server software"></a></p>

<p align="center"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server software for Minecraft: Java Edition</strong></p>

<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft Java Edition" src="https://img.shields.io/badge/Minecraft-Java%20Edition-286B56?style=flat"> <img alt="Status" src="https://img.shields.io/badge/Project-Active-24685E?style=flat"></a></p>

<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>

## Choose your Minecraft version

| Minecraft version | Status | Explore |
| :--- | :--- | :--- |
| **1.21.1** | 🟢 **Public Beta** | [Version page and documentation](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1) · [Beta release](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta) |
| **1.12.2** | 🟡 **In development** | [Development and roadmap](https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2) |

> [!NOTE]
> The 1.12.2 branch contains a development overview and roadmap; there is no public build yet. Performance and compatibility results are version-specific.

## About Shalebloom

Shalebloom develops independent native Rust server ports for Minecraft: Java Edition based on [Soulshale](https://github.com/hthoene/soulshale). The aim is efficient hosting, careful version-specific world and protocol behavior, reproducible tests, and a practical server experience.

The server engine is Rust. Published distributions may package platform-native executables in a Java launcher JAR. Java plugin compatibility, required Java versions, operating systems and known limitations are documented separately for each version.

## From launcher to game world

<p align="center"><a name="overview-architecture"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-architecture.en.svg" width="100%" alt="Simplified Shalebloom architecture: Java launcher, Rust engine, client and optional plugin layers"></a></p>

Rust handles the native server runtime. The launcher offers a familiar startup command, while Java plugins use a separate compatibility layer where supported. This lets the project optimize the native engine without claiming that every plugin or every Minecraft mechanic already works.

## What makes Shalebloom different?

| Area | Approach |
| :--- | :--- |
| **Performance** | Native memory management, chunk processing and tick execution; measure actual CPU, memory and startup behavior. |
| **Version fidelity** | Each port targets its own protocol and mechanics, rather than simply translating packets from an older client. |
| **World safety** | Verify saving, restarting and migration on disposable world copies before recommending deployment. |
| **Plugin ecosystem** | Native ABI plugins and a separate Open Bukkit Layer for supported Java plugins; compatibility is checked per plugin. |
| **Distribution** | The published 1.21.1 Beta uses one JAR with Linux x86-64 and Windows x64 native components. Other ports are verified separately. |

## Performance · measured examples

<p align="center"><a name="overview-performance"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-performance.en.svg" width="100%" alt="Measured Linux warm startup and 64-villager memory: Shalebloom, Paper and Spigot"></a></p>

The figures come from the **Minecraft 1.21.1 Linux** benchmark of the 0.2.0-beta QA4 build, not from an untested 1.12.2 build.

| Metric | Shalebloom | Paper 133 | Spigot 4344 |
| :--- | ---: | ---: | ---: |
| Cold start to first playable chunk | 105.32 s | 108.67 s | **81.58 s** |
| Repeat start to first playable chunk | **2.06 s** | 41.42 s | 40.32 s |
| Repeat-start RSS | **203.80 MiB** | 991.23 MiB | 648.20 MiB |
| RSS with 64 villagers | **150.9 MiB** | 1319.5 MiB | 780.9 MiB |
| Observed game ticks/s with 64 villagers | 20.007 | 20.306 | 18.108 |

**Test host:** AMD EPYC 9V45, 4 logical CPUs, 9967 MiB RAM, Linux x86-64, Java 21; no plugins. Eighteen startup trials and three 64-villager load runs. Cold measurements use pre-staged official inputs and fresh generated caches. RSS sums all server processes. Values over 20 ticks/s reflect catch-up and sampling, not sustained >20 TPS.

The warm-start and memory results are promising; Spigot was faster in this cold-start fixture. Results are not a guarantee of higher capacity, universal superiority or Windows performance.

[Full report, charts and methodology](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.md)

## Development in practice

<p align="center"><a name="benchmark-logs"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/benchmark-logs.en.png" width="100%" alt="Actual test-console excerpts from the 1.21.1 Beta on Linux and Windows"></a></p>

**Example:** real excerpts from isolated Linux and Windows tests of the 0.2.0-beta build, laid out for readability. These are test logs rather than gameplay screenshots. The separate development report records startup, saving and plugin checks.

[Development and verification](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md) · [Native source patch](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/README.md)

## Roadmap

| Port | Current stage | Next focus |
| :--- | :--- | :--- |
| 1.21.1 | Public Beta on Linux and Windows | Regression fixes, compatibility, reliable saves and reproducible performance testing |
| 1.12.2 | Native port in development | Protocol and world format, inventory, crafting, furnaces, physics and wider gameplay verification |
| Other Minecraft versions | Planned | Select separately and verify each implementation before announcing releases |

A public Beta is for testing, not a promise of complete Vanilla parity or universal Paper/Spigot compatibility.

## Get started

1. Choose a published Minecraft version above and review its compatibility notes.
2. Download its JAR and verify the checksum; create a separate test directory and back up your worlds.
3. For the published 1.21.1 Beta, install Java 21+, rename the downloaded JAR to `server.jar`, then launch the server:

```bash
java -jar server.jar nogui
```

Java plugins in the current Beta require Java 25+ and Open Bukkit Layer. Read the version instructions for Windows Smart App Control restrictions and plugin limitations. Do not disable system security to run the server.

[Installation, memory guidance and downloads](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1)

## Project goals

- Reduce resource usage without hiding trade-offs.
- Compare actual performance with established servers under documented, reproducible conditions.
- Test native behavior against the original Minecraft version and preserve worlds safely.
- Expand supported Minecraft versions as separate, independently verified ports.

## Community and feedback

[Report a bug](https://github.com/FmailX/shalebloom/issues/new/choose) · [Issues](https://github.com/FmailX/shalebloom/issues) · [All releases](https://github.com/FmailX/shalebloom/releases)

[Support the project](https://boosty.to/fmalix/donate) · [Contact the developer](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J)

## Credits and licensing

**Shalebloom developer:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [contributors](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/) · [Apache-2.0 LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Upstream NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

Shalebloom is independent and unofficial, not affiliated with Mojang or Microsoft. Upstream Apache-2.0 rights are unaffected. See the [license scope](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Source terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md).

<sub>AI tools assisted in the development of Shalebloom.</sub>
