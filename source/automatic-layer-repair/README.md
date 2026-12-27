# Automatic layer repair — source-only experiment

[English](README.md) · [Русский](README.ru.md) · [Українська](README.uk.md)

**Not included in the published 0.2.1-beta JAR.** This is a private Linux-tested source change, not a new binary release or certification of full WorldGuard/CoreProtect compatibility.

The native installer detects exact SHA-256/size matches for WorldGuard 7.0.12 and CoreProtect CE 23.0 with Open Bukkit Layer 0.1.37. It chooses the union of already installed and needed repairs, never downgrades or replaces an unknown customized layer, honors auto-update, verifies and stages an artifact before replacement, and invalidates only relevant generated class caches. The repair asset store is `plugins/.shalebloom-layer-assets/`, outside native plugin-cache pruning. Assets must be pre-provisioned with the exact identities in the patch; no unpublished automatic download URL is configured.

## Verified privately on Linux

Seven actual server starts using candidate SHA-256 `9377ac9a090a04e944d00c8c2849fb1e85fbc0a1982ceec44d06fa08cc991f9f`: disabled repair and modified/unknown layer unchanged, corrupted asset refused; stock → WorldGuard repair → combined WorldGuard/CoreProtect repair after restart without re-staging; no downgrade when WorldGuard was removed or repeat repair when unchanged. Three asset hashes and the existing Open Bukkit config remained byte-identical across launches. 14/14 scoped region checks and 10/10 scoped CoreProtect block-log/rollback/restore checks before and after restart, persisted region owner and SQLite integrity verified. Slow synchronous plugin tasks remain; no new benchmark or Windows test.

Patch base: `crates/soulshale-plugin-bridge/src/openbukkit.rs`, SHA-256 recorded in MANIFEST.tsv. Apply only to the exact pinned 1.21.1 source with the existing WorldEdit adapter repair; do not overwrite a custom layer. [WorldGuard Java source experiment](../worldguard-compat/) and [CoreProtect Java source experiment](../coreprotect-compat/) have separate upstream GPL terms. The public JAR remains unchanged; do not rely on its stock WorldGuard protection or CoreProtect rollback.
