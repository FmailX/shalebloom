# Shalebloom · Minecraft 1.21.1 · metadata767 transactional compatibility source

**Development source and measured Linux QA only. No binary release is included.** Shalebloom is maintained downstream by FmailX / Vladyslav, based on Hannes Thöne’s Soulshale and Open Bukkit Layer. This update adds a verified three-file metadata compatibility transaction at native startup. Existing WorldGuard/CoreProtect layer variants are retained; only exact known artifacts are upgraded. An interrupted or corrupt managed installation refuses startup before Open Bukkit/JVM execution, rather than loading inconsistent Java components.

## What was verified

- 11/11 native Rust tests using exact local assets: 32 legacy/metadata mask transitions, process interruption/recovery, cross-language journal recovery, lock contention, corrupt and mixed-set refusal.
- Actual private Linux candidate automatically installed the three verified files before JVM load. Exact native protocol 767 metadata tests passed (7 exact vectors, 10 malformed packets rejected). The owner and, after clean restart, buyer received the virtual item display; real purchase moved one stone, leaving stock 9, inventory 1 and balances 105/95. The result persisted after another clean restart. Initial buyer view/far-chunk timeout is recorded as a limitation.
- Deliberate interrupted mixed set recovered before JVM startup and enabled WorldGuard, CoreProtect and the other seven tested Bukkit plugins. Corrupt managed layer, incomplete journal and held lifecycle lock all refused startup with exit code 1 before plugin loading. A final healthy restart retained exact checked hashes and configuration.

Exact test scope and limitations are in `TESTED-SCOPE.json`. No universal Paper/Spigot compatibility, Windows metadata activation or performance superiority is claimed. Essentials version/material-tag provider errors, occasional QuickShop asynchronous shop-load timeout (deferred to chunk loading), and slow synchronous plugin tasks remain. Real Linux test used separately provisioned exact artifacts; no automatic public download or Windows release is supplied.

## Source and attribution

- Native Rust source, external recovery prototype and exact patches: `apache-2.0/native/` (Apache-2.0, complete upstream NOTICE in `apache-2.0/`). The `integration.patch` differs from the verified `as-built-integration.patch` only in `#[cfg(test)]` annotations and a module-qualified subprocess filter; runtime code is byte-identical.
- Items 1.3 ABI and Java/GPL component source changes, exact preimages, build helpers, source-linked tests, and Apache/GPL license/NOTICE texts are included in `prerequisites/metadata767/`.
- [Soulshale upstream](https://github.com/hthoene/soulshale), [Soulshale website](https://soulshale.org), [Open Bukkit Layer v0.1.37](https://github.com/hthoene/open-bukkit-layer/tree/v0.1.37), [Shalebloom](https://github.com/FmailX/shalebloom).

Read `SOURCE-AND-BUILD.md` before applying a patch. This is a source-only component bundle, not a complete server source checkout and not a distribution authorization for binaries. No Minecraft code/assets, compiled JARs, class files, native executables, customer configs or databases are included.
