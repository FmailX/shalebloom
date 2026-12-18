# Shalebloom performance benchmark

English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

**Scope: Minecraft: Java Edition 1.21.1, Linux x86-64, one client, no server plugins.** This compares the specified builds in a small repeatable scenario. It does not measure large multiplayer servers, mod/plugin overhead, or Windows performance.

| Engine | Playable (s) | Steady PSS (MiB) | Fill peak PSS (MiB) | Steady P50 (ms/tick) | Steady P95 (ms/tick) | Fill response P50 (ms) | Fill-window P95 (ms/tick) | Fill CPU (CPU-s) |
| :--- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Preview 6 | 3.75 | 221.2 | 222.9 | 1.6 | 21.1 | 46.5 | 30.5 | 0.6 |
| Paper 1.21.1 build 133 | 20.41 | 943.8 | 951.3 | 3.2 | 7.8 | 59.0 | 27.3 | 2.5 |
| Spigot 1.21.1 (4344) | 19.92 | 697.5 | 705.7 | 3.7 | 7.6 | 72.5 | 34.9 | 4.3 |

In this test, Shalebloom's steady memory use was **77% lower than Paper** and **68% lower than Spigot**. Time to a playable connection was **82% lower than Paper** and **81% lower than Spigot**. The P95 was higher on Shalebloom than on both alternatives in the steady window, and higher than Paper's during fills. The startup and memory gains did not translate into uniformly smoother ticks. Lower is better for every column.

## How it was measured

- **Host:** shared Linux VM, AMD EPYC 7763, each server pinned to the same four logical CPUs. The client ran on a separate logical CPU. OpenJDK 21.0.13.1 on all three launch commands, with `-Xms256M -Xmx2G -XX:+UseG1GC`. These JVM limits govern the launcher, not Shalebloom's native process.
- **World:** a separate copy of the same Java 1.21.1 Vanilla Anvil world for each run, seed 42. View distance and simulation distance both set to 4, target 20 TPS, same local 1.21.1 protocol test client and no third-party plugins. Spark's included profiler was disabled on Paper. Cached runtime dependencies were present. Engines ran one at a time; order rotated each round.
- **Playable:** time from launching `java -jar` until the test client received a spawn position and at least nine chunk packets after the console reported ready. This is measured outside the engine, not copied from the server's own startup timer. The test begins from a copied Vanilla world, so this figure can include world preparation or layout conversion.
- **Steady:** the client was teleported to the same coordinates, with eight seconds of warm-up and ten seconds of sampling. PSS is proportional set size (shared memory divided among the processes that use it). It includes the full server process tree, including the Java launcher on Shalebloom; it excludes the test client. Peak means the highest sample taken during the workload, not an instantaneous bound.
- **Fill:** six alternating `/fill` commands over the same already-loaded 16×16×16 volume, changing 4,096 blocks per command. The harness required each command to report all 4,096 changes and checked both corners on the authoritative server. Response time begins at console submission and ends at the success response, so it includes command scheduling. Fill CPU is the server process tree's accumulated user and system CPU time for the complete sequence, including the validation steps and the short fixed pauses between fills.
- **Tick time:** reported by each engine's `/tick query` over its latest 100 ticks, once at the end of the steady window and again immediately after the fill sequence. A P95 of 10 ms means 95% of sampled ticks took about 10 ms or less. This is not a full gameplay trace, and the engines' work inside each tick is not necessarily identical.
- The headline table uses the **median of three runs** per engine. No pilot or failed run is included. This is a short test, not a basis for a blanket “faster than Paper” claim or an estimate of maximum player capacity.

## Individual runs

| Engine | Playable (s) | Steady PSS (MiB) | Fill peak PSS (MiB) | Steady P50 (ms/tick) | Steady P95 (ms/tick) | Fill response P50 (ms) | Fill-window P95 (ms/tick) | Fill CPU (CPU-s) |
| :--- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Preview 6 · run 1 | 3.75 | 221.7 | 225.6 | 1.6 | 21.1 | 46.0 | 30.5 | 0.6 |
| Shalebloom Preview 6 · run 2 | 3.31 | 203.2 | 206.8 | 1.4 | 22.0 | 49.0 | 13.9 | 0.4 |
| Shalebloom Preview 6 · run 3 | 3.80 | 221.2 | 222.9 | 1.6 | 9.9 | 46.5 | 44.3 | 0.7 |
| Paper 1.21.1 build 133 · run 1 | 20.41 | 943.8 | 951.3 | 3.2 | 43.4 | 58.0 | 27.3 | 2.5 |
| Paper 1.21.1 build 133 · run 2 | 20.27 | 1033.6 | 1036.2 | 3.1 | 7.8 | 64.5 | 35.6 | 3.3 |
| Paper 1.21.1 build 133 · run 3 | 27.56 | 936.4 | 946.3 | 3.3 | 6.4 | 59.0 | 16.4 | 2.4 |
| Spigot 1.21.1 (4344) · run 1 | 19.92 | 707.7 | 716.6 | 3.7 | 8.2 | 64.0 | 34.9 | 4.0 |
| Spigot 1.21.1 (4344) · run 2 | 19.28 | 692.0 | 696.4 | 3.8 | 6.8 | 77.5 | 29.3 | 4.3 |
| Spigot 1.21.1 (4344) · run 3 | 20.26 | 697.5 | 705.7 | 3.2 | 7.6 | 72.5 | 40.7 | 4.3 |

## Exact builds

| Engine | Build | SHA-256 |
| :--- | :--- | :--- |
| Shalebloom | Private Linux Preview 6 for Minecraft 1.21.1 | `4081f5599ab25aab19cd837c63316f99d6400c9174763413449fcfec00c4b317` |
| [Paper](https://fill.papermc.io/v3/projects/paper/versions/1.21.1/builds/133) | 133, `3cb8529` | `39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9` |
| [Spigot](https://www.spigotmc.org/wiki/buildtools/) | `4344-Spigot-a759b62-19bf846`, built with BuildTools #203 | `30570d2c81411157ae3d9280cdf5f50cfe76db40607e209622efc865622c3b13` |

The private Shalebloom benchmark artifact is not a public download. Repeat the benchmark against the exact release build before using these figures to describe a release.
