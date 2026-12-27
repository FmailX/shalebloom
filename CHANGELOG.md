# Changelog

[English](CHANGELOG.md) · [Русский](CHANGELOG.ru.md) · [Українська](CHANGELOG.uk.md)

Verified changes by public version. Beta releases are experimental; see the [release notes](https://github.com/FmailX/shalebloom/releases) for limitations and downloads.

## Shalebloom 0.2.3-beta

- **Added:** Bundled, automatically staged compatibility assets for the exact WorldGuard 7.0.12 and CoreProtect CE 23.0 versions, independent of QuickShop.
- **Fixed:** Refuse startup of the known unsafe layer with exact WorldGuard if the required repair is unavailable; preserve unknown/custom layer components.
- **Optimized:** Avoid redundant repeat metadata cache preflight while retaining every pinned SHA-256 check; use immutable native random-tick flags without changing RNG calls or tick order.
- **Verified:** Linux WorldGuard region protection 14/14 after first start and restart, CoreProtect 10/10 with a controlled fresh SQLite fixture. Actual Windows QuickShop startup and 23 wire checks passed; standalone WorldGuard/CoreProtect live Windows scenarios remain unverified. Linux co-installation with QuickShop passed six purchase/display checks on first boot and six on warm restart; all 12 metadata cache assets unchanged. Paired leaf decay, persistent leaves, grass spread and lava controls matched the prior release.
- **Limitations:** Experimental beta; partial plugin support, no new comparative benchmark or guaranteed startup speedup. Back up worlds before testing. Known issue: wheat on hydrated farmland can disappear, reproduced on both releases; targeted fix pending.

[Release / релиз](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta)

## [0.2.2-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.2-beta) — 27 December 2026

Experimental update for Minecraft Java 1.21.1 (protocol 767), one JAR for Linux and Windows x64.

**Added / fixed**
- Checked native 1.21.1 item metadata codec (Items ABI 1.3) and narrow compatibility fix for the exact tested QuickShop-Hikari 6.3.0.6 + ProtocolLib facade.
- Bundled pinned metadata compatibility components, journaled activation and startup recovery/refusal for known managed states. Unrecognized custom files are preserved.
- Persistent repair cache for exact WorldGuard 7.0.12 / CoreProtect CE 23.0; standalone repairs require separate pinned files, not automatic downloads.
- Native protocol advertising and trusted proxy forwarding fixes; direct connections still require 1.21.1.

**Compatibility / limitations:** Java 21+ (Java 25+ for Open Bukkit plugins). Partial Bukkit/Paper/Spigot support; no generic NMS or universal anti-dupe claim. The previous separate WorldEdit adapter remains unchanged. Unsigned native Windows binaries may be blocked by Smart App Control. Back up all data before use. No new performance comparison.

Independent project by FmailX / Noxar, with AI assistance, based on Soulshale by Hannes Thöne and contributors. Open Bukkit Layer retains its GPL-3.0 and applicable Apache-2.0 licenses. Full corresponding source and notices must accompany bundled GPL components. No official endorsement.

**Verified on the final Linux candidate:** QuickShop-Hikari and pinned item codec (6 test vectors, 1 canonicalization, 7 metadata matches, 10 malformed cases rejected); exact 12-file cache restoration and restart. EssentialsX 2.21.2 fallback was active and 17 scoped checks passed, although its unsupported-version warning is valid. Separate pinned Velocity/Via tests verified 340/768 inventory transfer, replay rejection, pickup and restart in a bounded scenario; 47, 766 and 767 login/chunk/position smoke checks passed. Optional stone visuals for explicitly reviewed blocks do not change server-side identity. No universal cross-version or plugin compatibility claim.

## Development update — 27 December 2026 (source only, no binary release)

- **Verified — private test:** FAWE 2.15.2 Bukkit exact official GitHub build: 8/8 initial and 5/5 warm restart checks; two real clients received exact //set, //undo and second //set results, eight saved blocks and no spawned resources. Scoped private Linux QA; public JAR unchanged.
- **Verified — proxy workaround:** TAB 6.3.0 direct Paper/universal activation failed, but Velocity build 615 plus TAB universal 6.3.0 and VelocityScoreboardAPI 2.1.0 passed 16/16 two-client tests (header/footer, names, nametags, sidebar and forwarding). Proxy-local placeholders only; published JAR unchanged.
- **Verified — private test:** Verified archived EssentialsX 2.21.0-dev+121-f7a8f86, Vault and LuckPerms on the private Linux candidate: two non-operator clients, balances 100/25→85/40, overdraft denied, home teleport and private messages, 7/7 warm-restart checks. Historical development build explicitly includes 1.21.1; not current stable support or a downgrade recommendation. Public JAR unchanged.
- **Verified (source only):** Integrated six pinned Open Bukkit compatibility components into the single JAR. 23/23 Java staging tests; actual isolated Linux boot and warm restart passed, with 12 verified resources staged once and exact files retained. Windows validation pending. Source only; published JAR unchanged. [Source and scope](source/metadata-delivery/).
- **Added:** Expanded optional external stone fallback from three to 28 reviewed full cubes across six version transitions, retaining 132,467 other mapping entries.
- **Verified:** 33 block states across five real TCP protocol clients; fresh 1.8 and 1.12.2 chunks. Canonical Survival placement, five repeated placement requests, false creative-slot claim, throw and pickup to legacy and native clients; independent saved inventory counts and canonical world blocks after restart.
- **Limitations:** External proxy experiment, no universal compatibility/anti-duplication claim and no new binary or performance benchmark.
- **Fixed (source only):** Native protocol 767 configuration defaults and safe rejection of unsupported versions; BungeeCord-compatible command suggestion identifiers. Private Linux candidate passed BungeeCord 2121 and Velocity 3.5.1-615 joins, chunks, trigger completion, switching between two backends, UUID/IP forwarding and direct untrusted login rejection.
- **Fixed (experimental layer sources):** WorldGuard 7.0.12 region checks (14/14) and CoreProtect CE 23.0 logging, rollback and restore (10/10); stock 0.2.1-beta remains unchanged and is not safe to rely on for either protection or rollback. [Compatibility and plugin test details](COMPATIBILITY.md).
- **Verified (released JAR):** Limited EssentialsX/Vault/LuckPerms, Multiverse-Core and QuickShop-Hikari functionality. QuickShop's virtual item display remains unresolved; tested workaround is `display-items: false`.
- **Added (verified source only):** Persistent SHA-pinned Open Bukkit repair storage and staged compatibility updates; seven Linux launches and 24/24 scoped WorldGuard/CoreProtect functional checks passed. Published JAR unchanged; assets must be pre-provisioned and Windows is not yet verified.

## Development update — 26 December 2026 (source only, no binary release)

- **Added:** Optional [external ViaBackwards stone fallback generator](source/stone-fallback/README.md) for three single-state cubes, exact pinned artifact verification and non-overwriting local output.
- **Verified:** Actual 1.12.2 and 1.21.1 TCP clients: eight block states including three replacements, old full chunk, canonical mining and two-client chest transfer/restart before and after the overrides.
- **Limitations:** Not built into Shalebloom; three supported experimental substitutions only, no universal anti-dupe claim or new benchmark. Published JAR unchanged.

## [0.2.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta) — 24 December 2026

- **Fixed:** WorldEdit Bukkit 7.3.8/7.3.9 adapter compatibility with Open Bukkit Layer 0.1.37; stale WorldEdit and JVM class caches are refreshed selectively.
- **Verified:** Linux and Windows 11, `//set`, `//undo`, restart, fresh layer installation, and clean saves. All published assets match SHA-256.
- **Limitations:** partial plugin compatibility; Windows signing remains unresolved. No new full benchmark; existing measurements refer to 0.2.0-beta.

## [0.2.0-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.0-beta) — 24 December 2026

- **Added:** Windows x64 native executable in the same JAR as Linux x86-64.
- **Fixed:** stale/corrupt native cache re-extraction and child-JVM paths containing Unicode or spaces.
- **Added:** separately distributed SHA-256-pinned Windows GNU Open Bukkit Layer 0.1.37 with verified local auto-install.
- **Verified:** four isolated Windows test cases and Linux starts/saves; 18 startup comparisons and 3 load runs.
- **Known limitations:** unsigned Windows native executable may be blocked by Smart App Control; BAT does not bypass this. Partial Java plugin compatibility; no universal Vanilla parity.

## [0.1.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) — 24 December 2026

- **Fixed:** repetitive entity-tracking overload messages now appear as a first warning and minute-level summaries, with a recovery notice after sustained normal tracking.
- **Improved:** repeated server catch-up warnings are grouped while preserving real delay counts and peak values.
- **Changed:** semantic beta versioning in the JAR, console and version commands.
- **Known limitations:** reduced logging does not eliminate overload itself. Linux x86-64 only; partial Java plugin compatibility.

## [0.1.0-beta.2](https://github.com/FmailX/shalebloom/releases/tag/v0.1.0-beta.2) — 24 December 2026

- **Fixed:** client disconnect triggered by the `/enchant` command when encoding legacy enchantment item data.
- **Changed:** valid hidden enchantment tooltips are preserved; world format is unchanged.

## [0.1.0-beta.1](https://github.com/FmailX/shalebloom/releases/tag/v0.1.0-beta.1) — 24 December 2026

- **Added:** first public Linux beta for Minecraft Java Edition 1.21.1, packaged as a Java JAR launcher for the native Rust engine.
- **Added:** verified local download/cache preparation, selected gameplay and world-save checks, optional partial Bukkit compatibility.

**Private Linux source experiment (2026-12-27):** [native 767 metadata and QuickShop-Hikari 6.3.0.6](source/metadata-767/README.md) verified virtual displays for two TCP clients, chunk unload/reload/reconnect, no phantom pickups and two purchases/two sales across restarts returning stock, inventory and balances to initial values. 7/7 exact metadata round-trips and 10/10 malformed inputs refused. Source only; only the workaround above is available in the published JAR. Three-artifact installer and Windows validation remain pending.

**Native metadata transaction — private Linux candidate:** [source and verified scope](source/metadata-transaction/README.md). 11/11 native fixture tests; actual automatic installation before JVM, buyer QuickShop purchase/restart, interrupted three-file recovery before JVM, three corrupt/unprepared/lock refusals and final healthy restart. All assets/config hashes retained. Known Essentials warnings and occasional deferred QuickShop async shop loading remain; exact preprovisioned assets required. No Windows claim or public JAR change.
