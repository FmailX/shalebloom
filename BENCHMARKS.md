# Shalebloom Linux Beta comparison

English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/performance-loop-smooth.en.webp" width="960" alt="Performance"></a></p>

**Artifact provenance:** Shalebloom release 0.1.0-beta.2 (SHA-256 below). The 18 startup trials were captured in one cloud session; after cloud recovery the three load runs were repeated together on the matching virtual hardware configuration, using cloned warm-world templates and the exact pinned artifacts. The physical host is not asserted to be identical. Reported RAM: 9967 MiB; Debian 13, Linux 6.18.64. No 0.1.1-beta comparison is implied.

Same host · 3 trials per phase · Java 21 · view 5 / simulation 4 · no plugins.
Cold: fresh world and generated caches, official inputs staged; no network.
Median and min–max range. This is not a TPS or player-capacity benchmark.

| Core | Cold (seconds) | Warm (seconds) | Cold (MiB) | Warm (MiB) |
|---|---:|---:|---:|---:|
| Shalebloom Beta | 83.01 (78.95–94.71) | 1.03 (0.94–1.62) | 276 (274–280) | 204 (201–208) |
| Paper 133 | 76.65 (66.09–92.02) | 35.57 (31.04–40.92) | 1239 (1217–1262) | 986 (876–1040) |
| Spigot 4344 | 65.07 (53.92–72.28) | 32.96 (30.20–33.62) | 681 (680–750) | 647 (636–788) |

SHA-256:

- Shalebloom Beta: 2980cd59649d4783ca81164e9b7ae87a3973961c63b4d11403ef320785368f99
- Paper 133: 39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9
- Spigot 4344: e2828227ed7ee5c8766043ae6f707e3c432563b7e9a33aaae507cbb8fdbfb452


![Comparison](assets/benchmarks/current/comparison.en.png)

Method: AMD EPYC 9V45 96-Core Processor, four logical CPUs (0,1,2,3), Temurin Java 21.0.13.1. All JVMs use -Xms256M -Xmx2G -XX:ActiveProcessorCount=2; the Rust native memory is not bounded by the JVM heap cap. Timing from process launch to first chunk observed by the local client. RSS sums the process tree for five seconds after first chunk; shared pages may be counted multiple times. Three pairs per core, rotating order, seed 42. All 18 starts and saves succeeded. These are one-host measured results, not a capacity guarantee.

Separate load scenario: 64 living villagers, one connected client, same enclosed platform, count verified before and after each run. Game time sampled over 60 seconds after 25 seconds of settling. Values above 20 reflect catch-up/sampling, not sustained TPS above 20. Not an MSPT test, not large-scale player or plugin load.


CPU: mean logical-core equivalents of the server process tree in the same post-first-chunk sample window (1.0 = one fully busy logical CPU); median of 3 runs per phase, not peak or load capacity.

| Engine | Cold CPU | Warm CPU |
|---|---:|---:|
| Shalebloom Beta | 0.891 | 0.114 |
| Paper 133 | 3.334 | 3.469 |
| Spigot 4344 | 3.320 | 3.164 |

Earlier QA10/RC1: separate optional plugin compatibility tested with LuckPerms 5.5.71 and WorldEdit 7.3.8 using adapted Open Bukkit Layer 0.1.37. The benchmark is without plugins; no universal compatibility is claimed.

![Real server/client log excerpts](assets/benchmarks/current/benchmark-logs.en.png)

## Extended 60-second scenario

Values above 20 reflect observed game-time progression during catch-up and sampling, not sustained TPS above Minecraft’s nominal 20. The extended measurement below is the primary load result. Identical 64-villager fixture, one protocol client, 25 seconds of settling, then 60 seconds of observation; counts verified before/after, all saves succeeded. RSS and CPU are measured during the same minute. This is not a measurement of MSPT, maximum concurrent players, or general feature parity.

| Engine | Ticks | Elapsed (s) | Observed ticks/s | RSS (MiB) | CPU cores |
|---|---:|---:|---:|---:|---:|
| Shalebloom Beta | 1201 | 60.053 | 19.999 | 171.8 | 0.085 |
| Paper 133 | 1140 | 60.051 | 18.984 | 1046.5 | 1.892 |
| Spigot 4344 | 1202 | 60.052 | 20.016 | 990.7 | 1.073 |

![Load comparison](assets/benchmarks/current/load-comparison.en.png)


## Hardware and raw evidence

```text
x86_64
model name	: AMD EPYC 9V45 96-Core Processor
Affinity: 0,1,2,3
Host available logical CPUs: 9
MemTotal:       10206448 kB
MemAvailable:    8296504 kB
Kernel: Linux 6.18.64
OS: PRETTY_NAME="Debian GNU/Linux 13 (trixie)"
CPU cgroup quota: Memory cgroup limit: Java: openjdk version "21.0.13.1" 2026-11-17 LTS
```

[Startup CSV](assets/benchmarks/current/trials.csv) · [Load CSV](assets/benchmarks/current/load-60s.csv) · [SHA-256](assets/benchmarks/current/artifact-hashes.txt)

[Shalebloom trace](assets/benchmarks/current/load-trace.shale.csv) · [Paper trace](assets/benchmarks/current/load-trace.paper.csv) · [Spigot trace](assets/benchmarks/current/load-trace.spigot.csv)

[Previous Beta 1 results (historical)](https://github.com/FmailX/shalebloom/blob/ad33835a483abb4acda57aa5d4074e012bc0e208/BENCHMARKS.md)
