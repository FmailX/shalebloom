<p align="center"><a href="https://github.com/FmailX/shalebloom">← All Minecraft versions</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/banner.svg" width="100%" alt="Shalebloom Minecraft 1.12.2"></a></p>

<p align="center"><strong>Beta roadmap readiness</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/jar-progress.svg?status=qa81" width="520" alt="33% — 4/12 milestones"></a></p>

<p align="center"><sub>33% = 4 of 12 defined development milestones completed at a verified baseline (25 December 2026). Each milestone is weighted equally; this is not complete gameplay compatibility or a release date.</sub></p>

<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Native Rust server port for Minecraft: Java Edition 1.12.2</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft 1.12.2" src="https://img.shields.io/badge/Minecraft%201.12.2-286B56?style=flat"> <img alt="In development" src="https://img.shields.io/badge/Status-In%20development-D5A126?style=flat">&nbsp; <img alt="Linux x86-64 (target)" src="https://img.shields.io/badge/Linux%20x86--64%20(target)-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64 (target)" src="https://img.shields.io/badge/Windows%20x64%20(target)-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center">English · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-ru">Русский</a> · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Report a bug" src="https://img.shields.io/badge/Report%20a%20bug-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Browse issues" src="https://img.shields.io/badge/Browse%20issues-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Project releases" src="https://img.shields.io/badge/Project%20releases-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Support on Boosty" src="https://img.shields.io/badge/Support%20on%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Contact on Discord" src="https://img.shields.io/badge/Contact%20on%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

> [!IMPORTANT]
> **Under development.** No public 1.12.2 JAR or source release is available. The private test runtime is not a production server.

## About this port

Shalebloom is developing an independent native Rust port based on Soulshale for Minecraft: Java Edition 1.12.2. It targets the older edition’s own protocol, mechanics and world format, not a proxy that merely accepts old clients. The published 1.21.1 Beta remains a separate branch.

## Technical targets

| Parameter | Target / state |
| :--- | :--- |
| Game version | Minecraft: Java Edition 1.12.2 |
| Network protocol | 340 |
| World data version | 1343 / Anvil |
| Engine | Native Rust |
| Planned distribution | JAR launcher for Linux and Windows x64 (not verified yet) |
| State | Private development and verification |

## What has been verified so far

- Private protocol 340 TCP test clients can connect, load chunks and persist player state in bounded test scenarios.
- Native Overworld terrain, biome, cave and non-structure population routines have been compared against the original game on selected fixtures.
- World and player saves, initial block interactions, selected crafting and furnace operations, and item/experience physics passed targeted tests.
- The current private runtime deliberately rejects unsupported operations rather than silently modifying unknown data.

## Development roadmap

<p align="center"><a name="roadmap"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/roadmap.en.svg" width="100%" alt="Native port · Road to Beta"></a></p>

A completed stage means its stated baseline passed; broader coverage is tracked separately. The percentage is updated when a milestone is verified, not when code is merely written.

- [x] Reference data and repeatable test runner
- [x] Private protocol connection and chunk transfer
- [x] Basic Overworld terrain and non-structure population
- [x] Local player/world persistence and recovery
- [ ] Full survival inventory and block interactions
- [ ] Structures and remaining world generation
- [ ] Entity behavior, combat and environmental ticks
- [ ] Nether, End and dimension transitions
- [ ] Production protocol integration and authentication
- [ ] Plugin compatibility validation
- [ ] Linux and Windows distributable builds
- [ ] End-to-end release QA and distribution review

**27 December 2026 — verified private milestone:** two protocol-340 clients completed a limited survival flow: stone placement, server-authoritative digging, item spawn/movement, restart and exactly-once pickup. 234 independent chunk-root comparisons across controlled tests, including interrupted mining and pickup, passed. This is a private localhost test mode, not full survival inventory, combat, production authentication or a downloadable Beta. Readiness remains **33% (4/12)** until the next complete roadmap milestone passes.

**Follow-up verification:** the limited whole-stack ejection and recovery tests passed 624 independent chunk-root checks. A false heartbeat timeout during durable world processing was corrected without extending absolute deadlines; both previously failing contact/rejoin scenarios passed, with 312 further independent root checks. These are narrow private tests, not a new complete roadmap milestone.

**Further private verification:** an explicit test mode now supports ordinary main/hotbar clicks, limited 2×2 crafting, durable cursor/grid state across signed chunk movement and interrupted saves, and bounded item actor interaction. 65 successful TCP joins, 31 starts, six forced stops and 702 independently checked chunk roots passed the scoped test set. Containers and full survival integration remain unfinished; readiness is unchanged.

**28 December 2026 — container groundwork:** controlled private tests verified ordinary chest and furnace contents, item movement, merging, pickup, expiry and recovery after interrupted writes. A new shared offline workflow links container destruction, durable movement and pickup under a single world lease. Three distinct test worlds completed 122 command invocations, 288 movement ticks and collection of exactly 150 item units, with 81 independent chunk-root comparisons. Separate pickup and expiry comparisons against original Minecraft 1.12.2 passed. The shared workflow is not yet a full network survival mode; live two-client integration is the next stage. No public 1.12.2 JAR or new completed roadmap criterion; readiness remains **33% (4/12)**.

**28 December 2026 — native Linux network integration:** the full optimized native Linux executable was built and its new explicitly selected, read-only nine-chunk network mode passed 20 actual protocol-340 TCP connections across four controlled worlds and eight clean process runs. Independent verification covered 180 full chunks, 737,280 section block states, 920 inventory slots, 50 item and 30 experience-orb spawn payloads, and 12 heartbeat exchanges. All four saved worlds remained byte-identical after reconnects and restarts. A heartbeat handling error found in the initial run was corrected and the full native executable was retested. The earlier private modes remain separate. This proves admission and state projection only: live container mutation, general survival, Windows and the distributable JAR are still unfinished. Readiness remains **33% (4/12)**.

**Live container interaction:** a subsequent explicitly selected private gameplay mode on the full native Linux executable passed three controlled two-client survival cases involving ordinary timed breaking of occupied chests and a furnace. All 225 item units were preserved after 72 durable movement ticks and clean process restarts; 17 initial drops became 10 surviving actors through seven genuine merges, with three existing experience orbs unchanged. The read-only network regression also passed on the updated executable. Live pickup and general movement are still in development. This is not a distributable Beta and does not change the roadmap percentage.

## Still to verify

Full gameplay, remaining structures and dimensions, production authentication, mature plugin support and cross-platform packages. No performance comparisons will be published until a suitable 1.12.2 build has been tested.

## Community and feedback

[Issues](https://github.com/FmailX/shalebloom/issues) · [Discord](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Boosty](https://boosty.to/fmalix/donate)

## Credits and licensing

**Shalebloom developer:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Upstream engine:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [Contributors](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/)

[Apache-2.0 upstream license](LICENSE) · [Original Soulshale NOTICE](NOTICE) · [License scope](LICENSE-SCOPE.md) · [Shalebloom JAR distribution terms](LICENSE-SHALEBLOOM.md) (no 1.12.2 JAR published).

<sub>Unofficial and independent; not affiliated with Mojang or Microsoft. AI tools assisted development.</sub>
