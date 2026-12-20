# Development & verification

[Benchmarks (English)](BENCHMARKS.md) · [Результаты (русский)](BENCHMARKS.ru.md) · [Результати (українська)](BENCHMARKS.uk.md)

These cards use real build and test logs from Shalebloom Linux Beta .73 for Minecraft: Java Edition 1.21.1. The log excerpts were laid out for readability; they are not in-game screenshots.

## Rust build and packaging

The Rust release build completed. The archive check verified that repackaging the documentation left the runtime files unchanged.

![Rust compiler output, archive verification, and license-file checks](development-build-beta73.png)

## First launch and world persistence

A clean launch fetched the required official server files. In a separate fixture, a Minecraft 1.21.1 test client moved items into a chest and confirmed the saved contents after a clean restart.

![First-launch log, test-client connection, and chest persistence after restart](development-test-beta73.png)

These checks cover the scenarios shown, not every game mechanic or plugin. See the [benchmark methodology](BENCHMARKS.md) for what the performance runs measured.

## Upstream attribution

Shalebloom ports [Soulshale](https://github.com/hthoene/soulshale) by [Hannes Thöne (@hthoene)](https://github.com/hthoene) and its [contributors](https://github.com/hthoene/soulshale/graphs/contributors). See the [official site](https://soulshale.org/) and the pinned upstream [LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) and [NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE).
