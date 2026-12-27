# Optional stone fallback — external proxy experiment

[English](README.md) · [Русский](README.ru.md) · [Українська](README.uk.md)

**Source-only update, 27 December 2026 (Warsaw time).** The published Shalebloom 0.2.1-beta JAR is unchanged. The optional helper now generates six local ViaBackwards blockstate overrides for 28 reviewed blocks using the exact pinned official Velocity 3.5.1 build 615, ViaVersion 5.13.2 and ViaBackwards 5.13.2 artifacts. ViaRewind 4.2.1 was present in the test. No JAR, item mapping or server world is modified. See the [artifact SHA-256 list](../../COMPATIBILITY.md).

| First missing-version hop | Blocks |
|---|---|
| 1.20.3 → 1.20.2 | `tuff_bricks`, `polished_tuff`, `chiseled_tuff`, `chiseled_tuff_bricks` |
| 1.19.4 → 1.19.3 | `cherry_planks` |
| 1.19.3 → 1.19 | `bamboo_planks`, `bamboo_mosaic` |
| 1.19 → 1.18 | `mud_bricks`, `packed_mud` |
| 1.17 → 1.16.2 | `tuff`, `copper_block`, `raw_copper_block`, `raw_iron_block`, `raw_gold_block`, `deepslate_bricks`, `deepslate_tiles`, `polished_deepslate`, `cobbled_deepslate`, `calcite`, `smooth_basalt`, `cracked_deepslate_tiles`, `cracked_deepslate_bricks`, `chiseled_deepslate` |
| 1.16 → 1.15 | `netherite_block`, `blackstone`, `polished_blackstone`, `polished_blackstone_bricks`, `cracked_polished_blackstone_bricks` |

All 28 have one state, full collision, and the same shape set, light and fluid predicates as stone according to local 1.21.1 reports. 27 are ordinary Block instances; copper is a weathering block and retains its real server-side behavior. Exactly 28 mapping entries change; the other 132,467 entries across the six tables are unchanged. Visual stone does not change hardness, interaction or drops; this is not blanket substitution or universal anti-duplication protection. Back up and test before use.

## Linux test installation

1. Stop the **separate Velocity proxy**, not the game server. Back up the entire proxy configuration, especially any existing mapping files. Obtain the exact official artifacts linked in the compatibility report and put them beside `StoneFallback.java`. Java 21 was used for the test.
2. In that directory, generate the overrides into a new empty directory:

```bash
java --class-path 'ViaVersion-5.13.2.jar:ViaBackwards-5.13.2.jar:velocity-3.5.1-615.jar' StoneFallback.java stone-overrides
```

The tool refuses wrong artifact hashes, inconsistent mappings, or a nonempty output directory. Review the six generated files. If any matching file already exists under the proxy's `plugins/viabackwards/`, stop and reconcile manually; never overwrite another mapping. Otherwise copy the six files there and restart the proxy. The game server JAR stays unchanged. To revert, stop the proxy and remove only the generated mapping files (if they still match the printed hashes), restore any previous configuration and restart. Generated data are not included in this repository; the helper uses your local copies of the dependencies. Dependencies retain their own [ViaVersion](https://github.com/ViaVersion/ViaVersion), [ViaBackwards](https://github.com/ViaVersion/ViaBackwards) and [Velocity](https://github.com/PaperMC/Velocity) licenses. This is not an official Via plugin or Mojang product.

If upgrading from the earlier three-block experiment, back up and reconcile its existing files before installing the six new overrides. Do not overwrite custom mappings or mix old and new tables. The generated tables are deliberately not distributed.
## Verified results

**Expanded verification:** Real TCP clients for Minecraft 1.8 (47), 1.12.2 (340), 1.16.5 (754), 1.19.3 (761) and 1.21.1 (767), connected simultaneously to the exact Linux release through the pinned proxy, received all 33 expected block states (28 reviewed blocks and 5 supported controls). Where a block exists in the intermediate client it retained the expected version-specific state; missing identifiers mapped to stone. Fresh full chunks decoded on both 1.8 and 1.12.2 matched all 33 states. Generator outputs were deterministic; nonempty output was refused. No Windows test or new JAR.

**Earlier three-block test:**

On the exact Linux 0.2.1-beta JAR with a loopback-only modern-forwarding proxy and actual TCP clients 1.12.2 and 1.21.1, three substituted cubes appeared as stone to the old client and retained exact original state IDs on the native client. Five supported controls (stone, cobblestone, bricks, oak and acacia planks) were unchanged. All eight old-client block states were also decoded from an actual fresh full chunk packet. After a Survival mining action, both clients received air and independent saved player NBT confirmed one original tuff_bricks block and one pickaxe with one durability consumed, no stone/cobblestone substitute. Two old clients transferred 8 tuff bricks and 6 cobblestone through a shared chest; the old protocol represented both as ID 4, with Via's marker present only on tuff. Stale/repeated shift clicks and a false diamond stack claim did not create items. Reconnect, chest reopen and independent saved player NBT confirmed exact canonical counts, without retained translation markers, both before and after the overrides. These tests are narrow and do not prove complete anti-duplication safety. No performance benchmark or new binary release.

In additional Survival placement/drop trials a 1.12.2 client placed canonical tuff bricks (stone to the old client, original tuff to 1.21.1), five repeated placement requests did not consume extra blocks, and a forged creative-slot request created no diamonds. One thrown block was collected by another legacy client in one trial and by a native client in another. The server confirmed the placed block; independent saved player NBT confirmed one tuff brick remaining with the sender and one with the recipient (the two original cobblestone items also remained). No translation tags persisted in server inventories.

After a clean restart the server independently confirmed all 33 canonical block identities and the placed tuff block; the 1.12.2 full chunk matched the expected visual states again. Player NBT counts were unchanged after restart.

## Current release requalification (27 December 2026)

The exact published 0.2.3-beta Linux JAR and private 0.2.4-beta Linux candidate both passed the optional six-map generator and actual two-client protocol 340/767 test: 28 reviewed full cubes displayed as ordinary stone (state 16) to 1.12.2, five supported controls stayed unchanged, and all 33 native states and canonical server block identities were correct. After a clean backend/proxy restart, a fresh legacy chunk decoded all 33 expected states and the server reconfirmed all 33 originals. With these same optional mappings installed, ordinary simultaneous 340/768 chest shift-click transfers and a separate clean restart preserved exactly four tuff bricks and three cobblestone in independent saved player NBT, with an empty chest and no persistent Via item metadata. The mappings are visual only, local and optional; no universal compatibility, duplication-prevention, Windows, or production authentication guarantee. No new JAR or generated mapping files were published.
