# Shalebloom .73: startup and memory

English · [Русский](BENCHMARKS.ru.md) · [Українська](BENCHMARKS.uk.md)

**Experimental Linux Beta candidate · Minecraft: Java Edition 1.21.1 · tested December 20, 2026.**

![Visual comparison of Shalebloom, Paper and Spigot](benchmark-comparison.en.png)

## Results

| Engine | First chunk, cold | First chunk, restart | RSS, cold | RSS, restart |
| :--- | ---: | ---: | ---: | ---: |
| Shalebloom .73 | 36.38 s | 1.20 s | 277 MiB | 205 MiB |
| Paper 1.21.1 (build 133) | 51.35 s | 21.90 s | 1,204 MiB | 1,037 MiB |
| Spigot 1.21.1 (4344) | 35.28 s | 22.43 s | 825 MiB | 699 MiB |

Shalebloom had the fastest restart and lowest sampled memory use in this scenario. Spigot reached the first chunk about 1.10 s sooner on a cold start. These results do not rank the engines under sustained player or plugin load.

## Method

- 18 successful runs: three cold/restart pairs per engine. The run order rotated on the same Linux x86-64 host, with each test pinned to the same four logical CPUs. All engines were launched with Temurin Java 21.0.13.1 (256 MiB initial heap, 2 GiB maximum for the JVM; these limits do not bound Shalebloom’s native memory).
- One local Minecraft 1.21.1 protocol test client, no server plugins, seed 42, view distance 5 and simulation distance 4. A cold run starts a fresh world and prepares local reports; a restart reopens the same world. Official downloads were staged before timing. Shalebloom used its optional parallel cache preparation.
- Time runs from process launch to the client’s first usable chunk. Memory is process-tree RSS over a five-second window after that event, measured as the median per run, then summarized by the median across repeats. This is not PSS, peak memory, or a TPS test.
- One Spigot pair was excluded and rerun from a fresh fixture after a nonzero shutdown. All reported pairs completed startup and shutdown successfully. The earlier Preview 6 test used different startup criteria, PSS and a different workload; the numbers are not directly comparable.

## Test log excerpts

![Actual server and client output from the first successful cold run for each engine](benchmark-logs.en.png)

## Capabilities and plugins (Beta)

The native Linux x86-64 server targets Minecraft: Java Edition 1.21.1. Test clients joined and loaded chunks; world saves, entity and chest persistence, and selected block and world-migration scenarios were checked. This is not a claim of full Vanilla parity.

- **Native:** Linux shared libraries targeting the Soulshale plugin ABI. Rust is a supported option, not a requirement; binaries must match the host architecture and ABI. This candidate does not promise support for plugins written for a different Rust server.
- **Java Bukkit/Spigot/Paper plugins:** supported on a compatibility basis through the optional Open Bukkit Layer, not directly by the Rust engine. Shalebloom’s Java launcher targets Java 21; the pinned Open Bukkit Layer 0.1.37 needs Java 25. The layer is not bundled. Compatibility varies, especially for plugins that rely on Paper or Minecraft internals (NMS).
- **Verification:** LuckPerms and basic WorldEdit operations with an adapter were exercised on an earlier development build, not revalidated for this candidate. This benchmark uses no plugins. Windows and Fabric/NeoForge mod support are not part of this Beta.

[Plugin architecture in the upstream docs](https://docs.soulshale.org/how-soulshale-works/plugins)

<details>
<summary>Exact artifact hashes (SHA-256)</summary>

- Shalebloom .73: `3ab6241332dab811e3ff822dd01527d62f9b5670b36678d0f1ae0c98144672c3`
- Paper 1.21.1 (build 133): `39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9`
- Spigot 1.21.1 (4344): `078c50d34b1afc8e9dcb786c66260767786ba5d80a1265d650d5783ab4522ac2`

</details>

## Upstream attribution

Shalebloom ports [Soulshale](https://github.com/hthoene/soulshale) by [Hannes Thöne (@hthoene)](https://github.com/hthoene) and its [contributors](https://github.com/hthoene/soulshale/graphs/contributors). See the [official site](https://soulshale.org/) and the pinned upstream [LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) and [NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE).
