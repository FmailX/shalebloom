# Shalebloom · Minecraft 1.21.1 · integrated compatibility delivery

**Development source and verified Linux QA only. No binary release is included.** The private candidate keeps one standard server JAR while making six exact Open Bukkit metadata767 components available without separate operator installation. Twelve resources (six components, manifest and licenses/notices) are staged only for the exact supported QuickShop artifact or an existing managed receipt. No arbitrary download, changes to custom components, or redistribution of Minecraft game data. Windows activation remains disabled pending native validation.

## Verification

- 23/23 actual Java fixture checks: exact pins, archive size/digest checks, missing/duplicate/invalid resources, path traversal, safe skip, concurrent extraction, preservation of existing files and custom assets.
- Actual fresh isolated Linux startup, using preseeded verified vanilla/report/runtime/dependency caches but **no compatibility asset cache or receipt**: twelve resources extracted directly from JAR; exact native metadata transaction activated before JVM load; QuickShop enabled; six vectors, seven exact metadata results, ten malformed rejected; reached Done and clean save.
- Actual warm restart: no restaging/reinstallation, unchanged hashes and modification times, same metadata probe and clean save. Earlier transactional native proof covers purchase and restart persistence, not repeated in this specific wrapper check.
- LuckPerms dependency cache was not preseeded (offline load failed); known Essentials version/material-tag issues remain. No universal plugin compatibility, Windows activation, or startup performance claim.

## Reproduction and corresponding source

JDK21; `package.py` accepts the exact previously tested base JAR (SHA-256 `0a400ca7f297ab4ed8dc9db0e8920fd088e5e610fc63a60b1d3b6c524dd02a4d`), compiled launcher overlay, six exact built Java artifacts and license source. No proprietary game data is distributed here. Build the six assets using the [metadata767 source](../metadata-767) and [transactional source](../metadata-transaction) and the [pinned upstream Open Bukkit Layer source](https://github.com/hthoene/open-bukkit-layer/tree/908eccc93a1038eac5b2c934c60fb86fbabc9eea). Upstream source archive SHA-256 `62a21ebe37dd4c5c53b6f06251708eff0d7f268582103b1af759cd0a006d1f7a`; exact build/license ledger in `CORRESPONDING-SOURCE.md`. The upstream archive and previous native source archive are separate inputs, not nested in this public source directory. Private QA package bytes 43,255,266; SHA-256 `afe5f37b430a2e04759d590d1d62ca9a322cdbeb21a1b710a0fb5d165be4187b` reproduced byte for byte.

Shalebloom downstream maintenance: FmailX / Vladyslav. Original Soulshale and Open Bukkit Layer: Hannes Thöne and contributors. Retain all original notices, Apache-2.0 and GPL-3.0 respectively; source and license requirements remain applicable.
