# Shalebloom Beta · performance

English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

**Artifact provenance:** Shalebloom 0.2.0-beta QA4 Linux native payload. All 18 startup trials and three 64-villager load tests completed in one cloud session. The published universal JAR SHA-256 `04b8a6b5a148e84135664e31d12c81f31d930dd8432f31c406b8b6fdc6344eef` differs from the measured QA4 only in documentation; both native executables and Java classes are identical. These are Linux results, not Windows performance measurements. [Previous beta benchmarks](https://github.com/FmailX/shalebloom/blob/v0.2.0-beta/BENCHMARKS.md).

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/performance-loop-02.en.webp" width="960" alt="Shalebloom Beta Linux benchmark"></a></p>

Exact measured build: Shalebloom 0.2.0-beta QA4 (Linux payload).
Linux x86-64, Java 21; four logical CPUs; seed 42, view 5 / simulation 4, no plugins. Cold starts use a fresh world and generated caches with official input files pre-staged; network blocked. Three runs per phase, rotating order. Median and min–max range. CPU and RSS sampled for five seconds after first playable chunk.
All JVMs use -Xms256M -Xmx2G -XX:ActiveProcessorCount=2. Native Rust memory is not bounded by the JVM cap. RSS sums all server processes and may count shared pages more than once. Results apply only to this one host and fixture.

AMD EPYC 9V45 96-Core Processor; CPU affinity: 0,1,2,3; RAM: 9967 MiB.

| Engine | Cold (s) | Warm (s) | Cold RSS (MiB) | Warm RSS (MiB) | Cold CPU | Warm CPU |
|---|---:|---:|---:|---:|---:|---:|
| Shalebloom Beta | 105.32 (104.73–112.10) | 2.06 (1.62–2.14) | 278.54 (277.50–283.34) | 203.80 (203.11–206.85) | 1.30 (1.22–1.36) | 0.11 (0.08–0.15) |
| Paper 133 | 108.67 (84.67–110.13) | 41.42 (29.21–51.76) | 1358.21 (1270.79–1448.74) | 991.23 (990.52–993.56) | 3.36 (3.16–3.40) | 3.62 (3.57–3.71) |
| Spigot 4344 | 81.58 (73.58–96.10) | 40.32 (39.29–47.27) | 1004.73 (999.09–1016.42) | 648.20 (648.16–706.75) | 3.39 (3.18–3.46) | 3.05 (2.52–3.21) |

![Startup](assets/benchmarks/current/startup.en.png)

## 64 villagers · 60 s

One protocol client, enclosed 64-villager fixture, 25 s settling, then 60 s measurement. Count checked before and after. Values >20 can reflect catch-up/sampling, not sustained >20 TPS. Not MSPT, maximum player capacity, Windows performance, or feature parity.

| Engine | Observed game ticks/s | RSS (MiB) | CPU |
|---|---:|---:|---:|
| Shalebloom Beta | 20.007 | 150.9 | 0.126 |
| Paper 133 | 20.306 | 1319.5 | 1.960 |
| Spigot 4344 | 18.108 | 780.9 | 2.468 |

![Load](assets/benchmarks/current/load.en.png)

SHA-256:
- Shalebloom Beta: `d95e5adf8f34ad72c524b977565a388c5a79cd636787da275e93ca11d838f3c6`
- Paper 133: `39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9`
- Spigot 4344: `e2828227ed7ee5c8766043ae6f707e3c432563b7e9a33aaae507cbb8fdbfb452`
