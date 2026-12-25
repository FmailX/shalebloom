# Shalebloom — Minecraft 1.12.2

[Project overview](https://github.com/FmailX/shalebloom) · [Русский](README.ru.md) · [Українська](README.uk.md)

> [!IMPORTANT]
> **Under development — no public 1.12.2 build is available.** This branch is an announcement and development status page, not a downloadable server.

Shalebloom is working on a native Rust port targeting Minecraft: Java Edition **1.12.2** (protocol 340). This is separate from the published 1.21.1 Beta and is intended to run the older game's own mechanics and world format, not simply allow old clients to connect.

## Current development

- Native protocol, chunk data, world generation and saving.
- Inventory, crafting, furnaces, item physics and other survival mechanics, with differential tests against the original game.
- Broader gameplay, login, plugin compatibility, platform builds and performance comparisons still require work and verification.

The release date and complete compatibility are not announced. The existing [1.21.1 Beta](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1) remains available.

## Credits

Shalebloom: [Noxar (@FmailX)](https://github.com/FmailX). Upstream: [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne](https://github.com/hthoene) and [contributors](https://github.com/hthoene/soulshale/graphs/contributors). Upstream Apache-2.0 rights remain unchanged. AI tools assisted development. Unofficial project, not affiliated with Mojang or Microsoft.
