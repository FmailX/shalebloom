# Shalebloom Linux Beta comparison

English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

<p align="center"><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.en.mp4?v=motion2"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/motion-preview.en.gif" width="800" alt="Watch the benchmark video"></a><br><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.en.mp4?v=motion2"><strong>▶ Watch the benchmark video · MP4 · 34 s</strong></a></p>

<sub>Animated startup race, measured 60-second memory traces, and actual test logs. Not gameplay footage.</sub>



Raw 60-second RSS traces: [Shalebloom](assets/benchmarks/beta-0.1.0-beta.1/load-trace.shale.csv) · [Paper](assets/benchmarks/beta-0.1.0-beta.1/load-trace.paper.csv) · [Spigot](assets/benchmarks/beta-0.1.0-beta.1/load-trace.spigot.csv)
Same host · 3 trials per phase · Java 21 · view 5 / simulation 4 · no plugins.
Cold: fresh world and generated caches, official inputs staged; no network.
Median and min–max range. This is not a TPS or player-capacity benchmark.

| Core | Cold (seconds) | Warm (seconds) | Cold (MiB) | Warm (MiB) |
|---|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 78.78 (74.08–85.79) | 1.20 (1.16–1.28) | 273 (269–274) | 205 (204–206) |
| Paper 133 | 84.11 (83.74–92.28) | 37.76 (35.61–44.78) | 1295 (1216–1484) | 1074 (999–1165) |
| Spigot 4344 | 58.92 (55.39–73.90) | 33.22 (31.86–37.98) | 858 (668–1012) | 758 (730–821) |

SHA-256:

- Shalebloom Beta 0.1.0-beta.1: 34b3b5315041379f7af83fd8eb1125eddc6974075347557e565379a980c24f95
- Paper 133: 39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9
- Spigot 4344: e2828227ed7ee5c8766043ae6f707e3c432563b7e9a33aaae507cbb8fdbfb452


![Comparison](assets/benchmarks/beta-0.1.0-beta.1/comparison.en.png)

Method: AMD EPYC 9V45 96-Core Processor, four logical CPUs (0,1,2,3), Temurin Java 21.0.13.1. All JVMs use -Xms256M -Xmx2G -XX:ActiveProcessorCount=2; the Rust native memory is not bounded by the JVM heap cap. Timing from process launch to first chunk observed by the local client. RSS sums the process tree for five seconds after first chunk; shared pages may be counted multiple times. Three pairs per core, rotating order, seed 42. All 18 starts and saves succeeded. These are one-host measured results, not a capacity guarantee.

Separate load scenario: 64 living villagers, one connected client, same enclosed platform, count verified before and after each run. Game time sampled over 60 seconds after 25 seconds of settling. Values above 20 reflect catch-up/sampling, not sustained TPS above 20. Not an MSPT test, not large-scale player or plugin load.


CPU: mean logical-core equivalents of the server process tree in the same post-first-chunk sample window (1.0 = one fully busy logical CPU); median of 3 runs per phase, not peak or load capacity.

| Engine | Cold CPU | Warm CPU |
|---|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1.498 | 0.092 |
| Paper 133 | 2.800 | 3.466 |
| Spigot 4344 | 3.356 | 2.726 |

Exact Beta was separately tested with LuckPerms 5.5.71 and WorldEdit 7.3.9 (set/undo/block orientation) via Open Bukkit Layer 0.1.37 and the corrected optional adapter on Java 27. The core benchmark is without plugins; no universal compatibility is claimed.

![Real server/client log excerpts](assets/benchmarks/beta-0.1.0-beta.1/benchmark-logs.en.png)

## Extended 60-second scenario

Values above 20 reflect observed game-time progression during catch-up and sampling, not sustained TPS above Minecraft’s nominal 20. The extended measurement below is the primary load result. Identical 64-villager fixture, one protocol client, 25 seconds of settling, then 60 seconds of observation; counts verified before/after, all saves succeeded. RSS and CPU are measured during the same minute. This is not a measurement of MSPT, maximum concurrent players, or general feature parity.

| Engine | Ticks | Elapsed (s) | Observed ticks/s | RSS (MiB) | CPU cores |
|---|---:|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1201 | 60.054 | 19.999 | 150.2 | 0.076 |
| Paper 133 | 1211 | 60.052 | 20.166 | 1108.3 | 0.938 |
| Spigot 4344 | 1156 | 60.026 | 19.258 | 1118.2 | 1.583 |

![Load comparison](assets/benchmarks/beta-0.1.0-beta.1/load-comparison.en.png)

## Hardware and raw evidence

Exact Beta artifact; single virtual Linux host: **AMD EPYC 9V45 96-Core Processor**, four assigned logical CPUs (0,1,2,3), 9967 MiB reported RAM, Java 21. Three runs per engine and phase, plus separate 60-second 64-villager scenario. No plugins; one protocol client.

```text
x86_64
model name	: AMD EPYC 9V45 96-Core Processor
Affinity: 0,1,2,3
Host available logical CPUs: 9
MemTotal:       10206448 kB
MemAvailable:    9336660 kB
Kernel: Linux 6.18.64
OS: PRETTY_NAME="Debian GNU/Linux 13 (trixie)"
CPU cgroup quota: not exposed
Memory cgroup limit: not exposed
Java: openjdk version "21.0.13.1" 2026-11-17 LTS
```

[CSV — startup](assets/benchmarks/beta-0.1.0-beta.1/trials.csv) · [CSV — 60s load](assets/benchmarks/beta-0.1.0-beta.1/load-60s.csv) · [Hashes](assets/benchmarks/beta-0.1.0-beta.1/artifact-hashes.txt) · [Visual report MP4](assets/benchmarks/beta-0.1.0-beta.1/summary.en.mp4?v=motion2)


## First launch with 4 visible CPUs

Optional flag `-Dshalebloom.cache.parallel=true`: 4 visible CPU cores and at least 3 GiB RAM recommended. Official inputs staged, empty generated cache; network downloads excluded. This comparison concerns startup only, not runtime. In these trials the flag was slower and used more peak memory; leave it off unless measured on your host.

![First launch with 4 visible CPUs](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.en.png)

[CSV](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.csv)

![Test environment](assets/benchmarks/beta-0.1.0-beta.1/hardware.en.png)
Video is a visual report based on real measurements and log excerpts, not recorded gameplay.
