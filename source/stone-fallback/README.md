# Optional stone fallback — external proxy experiment

[English](README.md) · [Русский](README.ru.md) · [Українська](README.uk.md)

**Source-only update, 26 December 2026.** The published Shalebloom 0.2.1-beta JAR is unchanged. This optional helper generates three local ViaBackwards blockstate overrides from the exact pinned official dependencies (Velocity 3.5.1 build 615, ViaVersion 5.13.2, ViaBackwards 5.13.2). It does not modify any JAR, item mapping, or server world. ViaRewind 4.2.1 was present in the tested proxy for older clients. See the [artifact SHA-256 list](../../COMPATIBILITY.md).

| Block | First missing-version hop | Legacy 1.12.2 state before → after | Native 1.21.1 state |
|---|---|---:|---:|
| tuff_bricks | 1.20.3 → 1.20.2 | 64 → 16 | 21904 |
| cherry_planks | 1.19.4 → 1.19.3 | 84 → 16 | 20 |
| copper_block | 1.17 → 1.16.2 | 720 → 16 | 22938 |

The three blocks are inert, single-state, full-collision cubes. Only the single corresponding blockstate at each first unsupported version transition changes; the remaining 70,708 mapping entries are unchanged. This is not a blanket substitution for all new blocks, nor a cross-version mechanics implementation. The visual appearance may differ from actual hardness, drops and interactions. Intermediate client versions were not individually tested. Native 1.21.1 remains unchanged. Do not use this experiment without backups and testing your plugins/world.

## Linux test installation

1. Stop the **separate Velocity proxy**, not the game server. Back up the entire proxy configuration, especially any existing mapping files. Obtain the exact official artifacts linked in the compatibility report and put them beside `StoneFallback.java`. Java 21 was used for the test.
2. In that directory, generate the overrides into a new empty directory:

```bash
java --class-path 'ViaVersion-5.13.2.jar:ViaBackwards-5.13.2.jar:velocity-3.5.1-615.jar' StoneFallback.java stone-overrides
```

The tool refuses wrong artifact hashes, inconsistent mappings, or a nonempty output directory. Review the three generated files. If any matching file already exists under the proxy's `plugins/viabackwards/`, stop and reconcile manually; never overwrite another mapping. Otherwise copy the three files there and restart the proxy. The game server JAR stays unchanged. To revert, stop the proxy and remove only the generated mapping files (if they still match the printed hashes), restore any previous configuration and restart. Generated data are not included in this repository; the helper uses your local copies of the dependencies. Dependencies retain their own [ViaVersion](https://github.com/ViaVersion/ViaVersion), [ViaBackwards](https://github.com/ViaVersion/ViaBackwards) and [Velocity](https://github.com/PaperMC/Velocity) licenses. This is not an official Via plugin or Mojang product.

## Verified results

On the exact Linux 0.2.1-beta JAR with a loopback-only modern-forwarding proxy and actual TCP clients 1.12.2 and 1.21.1, three substituted cubes appeared as stone to the old client and retained exact original state IDs on the native client. Five supported controls (stone, cobblestone, bricks, oak and acacia planks) were unchanged. All eight old-client block states were also decoded from an actual fresh full chunk packet. After a Survival mining action, both clients received air and independent saved player NBT confirmed one original tuff_bricks block and one pickaxe with one durability consumed, no stone/cobblestone substitute. Two old clients transferred 8 tuff bricks and 6 cobblestone through a shared chest; the old protocol represented both as ID 4, with Via's marker present only on tuff. Stale/repeated shift clicks and a false diamond stack claim did not create items. Reconnect, chest reopen and independent saved player NBT confirmed exact canonical counts, without retained translation markers, both before and after the overrides. These tests are narrow and do not prove complete anti-duplication safety. No performance benchmark or new binary release.
