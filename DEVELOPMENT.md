# Shalebloom Beta — development and verification
English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

**Current version 0.2.0-beta — Linux and Windows x64; Minecraft 1.21.1.**

Exact QA4 Windows 11 isolated test: no-plugin startup, corrupted archive rejection, native install from SHA-256-pinned GNU Open Bukkit archive, LuckPerms permission persistence after restart. All four stopped cleanly. Linux QA4: 18 startup trials and 3 64-villager load tests, all clean saves. Published JAR has equivalent native/Java code and updated docs. Direct GitHub download of the final JAR, both separate Open Bukkit archive and source, and SHA256SUMS was verified byte-for-byte; auto-download inside Windows has not been separately rerun. Windows signing/reputation remains unresolved.

## Current Windows and Linux test logs (0.2.0-beta)

Real excerpts from isolated test-console logs, laid out for readability (not gameplay screenshots).

### English
![Windows and Linux verification](assets/benchmarks/current/benchmark-logs.en.png)

### Русский
![Проверка Windows и Linux](assets/benchmarks/current/benchmark-logs.ru.png)

### Українська
![Перевірка Windows та Linux](assets/benchmarks/current/benchmark-logs.uk.png)

## Historical 0.1.0-beta.1 verification — Linux

**Version 0.1.0-beta.1**, Minecraft Java 1.21.1, Linux x86-64.
The images below are real excerpts from compilation and protocol-client test logs laid out for readability, not game screenshots. Earlier RC tests were conducted separately.

## English

![Verification](assets/benchmarks/beta-0.1.0-beta.1/verification.en.png)

[Benchmark report](BENCHMARKS.md)

## Русский

![Verification](assets/benchmarks/beta-0.1.0-beta.1/verification.ru.png)

[Benchmark report](BENCHMARKS.ru.md)

## Українська

![Verification](assets/benchmarks/beta-0.1.0-beta.1/verification.uk.png)

[Benchmark report](BENCHMARKS.uk.md)

Upstream: [Soulshale](https://github.com/hthoene/soulshale) by [Hannes Thöne](https://github.com/hthoene) and contributors. Port/development: [Noxar (@FmailX)](https://github.com/FmailX). Not affiliated with Mojang or Microsoft. No universal parity or legal clearance is claimed.
