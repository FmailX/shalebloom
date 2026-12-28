# Cross-version client compatibility — verified 2026-12-26

## Current 0.2.3-beta — 27 December 2026

[Release and exact corresponding source](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta). The automatic pinned WorldGuard 7.0.12/CoreProtect CE 23.0 repair is now bundled. Exact Linux stock with updates disabled refused before listening; repaired WorldGuard passed 7/7 region checks on first boot and restart (14/14). Controlled fresh SQLite CoreProtect passed 5/5 + 5/5; QuickShop coinstallation under verified union passed 6/6 + 6/6 and all exact cache files remained unchanged on restart. Actual Windows QuickShop startup and 23 wire checks passed, but separate WorldGuard/CoreProtect live Windows scenarios remain unverified. Unknown/custom configurations are not certified safe. The old warning below concerns 0.2.1-beta and unpatched 0.2.2-beta, not an assurance of production safety for the current experimental Beta. Paired no-plugin leaf/grass/lava mechanics matched previous release. Wheat on hydrated farmland disappeared on both tested releases; targeted fix pending. No new comparative benchmark or cross-version parity claim.

---

The published **0.2.1-beta** JAR was tested on Linux with Java 21, real TCP protocol clients, a loopback-only backend, a separate Velocity proxy with modern forwarding, and pinned Via plugins. Offline-mode identities were used only in an isolated test; this is not a production security configuration. The backend remained Minecraft 1.21.1 (protocol 767). PASS means login, Join Game, acknowledged position and initial chunk receipt, **not all gameplay mechanics**.

| Client | Protocol | Velocity + Via | Direct Bukkit Via |
|---|---:|---|---|
| 1.8.x | 47 | PASS | FAIL |
| 1.12.2 | 340 | PASS | FAIL |
| 1.20.5–1.20.6 | 766 | PASS | FAIL |
| 1.21–1.21.1 | 767 | PASS | PASS (native protocol only) |
| 1.21.2–1.21.3 | 768 | PASS | FAIL |

Direct installation on Open Bukkit Layer 0.1.37 did not initialize ViaVersion: `NoClassDefFoundError: io/netty/util/concurrent/GenericFutureListener`. ViaBackwards and ViaRewind then failed because the ViaVersion platform was not loaded. Native 767 continued to work. Use a separate compatible proxy for experiments; do not assume direct Bukkit Via support.

## Block translation and inventory integrity

A real 1.12.2 protocol client received the following visual substitutions from the proxy: stone → stone (16); cherry planks → acacia planks (84); copper block → bricks (720); tuff bricks → cobblestone (64). The numbers are legacy combined block state IDs. These are display substitutes, not server-side changes. In Survival, mining tuff bricks with a diamond pickaxe produced exactly one original `minecraft:tuff_bricks`. A restart, repeated dig attempts at the now-air block, and a forged creative-slot diamond stack sent while in Survival did not add items in this scenario. An independent player NBT reader confirmed one pickaxe and one tuff brick block; no stone, cobblestone or diamonds. This does not establish a general anti-duplication guarantee. A blanket stone substitution is not implemented. A limited, optional external proxy generator for 28 reviewed block states is now available (see below). Legacy clients have rendering and feature limitations, including unsupported vertical world ranges and blocks/items.

## Tested artifact SHA-256

- [Shalebloom 0.2.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta): `14d989e02d5a48c025c2a25b8000e144177d6434c3e7813250969837da4cde15`
- [Velocity 3.5.1 build 615](https://papermc.io/downloads/velocity): `b4e3164df5377346854dc6cb9e6a78022b1946ff69e89676313f5f6f1c6f0fb3`
- [ViaVersion 5.13.2](https://github.com/ViaVersion/ViaVersion/releases/tag/5.13.2): `89272f936bc2248a0329a35962f1d8ef56ce0fb4f1bab203ecb6145502f4dc00`
- [ViaBackwards 5.13.2](https://github.com/ViaVersion/ViaBackwards/releases/tag/5.13.2): `5fa205c1fc9d2c87553bae9ef6f97a1519f4c17c71b5438ae58a46ac0e600dc0`
- [ViaRewind 4.2.1](https://github.com/ViaVersion/ViaRewind/releases/tag/4.2.1): `6a3e948325025d521c881fc1be55aca4069ad58e1e8eca00aea90f0c2d4f74a6`

These are documentation-only findings; no new binary or performance claim.


**Optional source-only experiment (27 December):** [stone fallback for 28 reviewed full cubes](source/stone-fallback/README.md). ViaBackwards on a separate pinned proxy displays missing block identifiers as stone, without changing server-side items or blocks. 33 block states verified simultaneously on actual protocol clients 1.8, 1.12.2, 1.16.5, 1.19.3 and 1.21.1; supported states and fresh 1.8/1.12.2 chunks were correct. Survival placement, repeat claims, throwing and pickup preserved canonical item identities in tested cases. Not universal cross-version safety; no updated JAR.

## WorldGuard region protection (2026-12-27)

> [!WARNING]
> **WorldGuard 7.0.12 is not safe for production region protection on Shalebloom 0.2.1-beta.** Isolated two-client testing confirmed that some denied block interactions were not enforced when the Open Bukkit compatibility layer raised an event-dispatch error. Do not rely on WorldGuard for access control in this build. A repair is being tested.

> A source-only experimental patch passed all seven region checks before and after restart on Linux (14/14). The public JAR remains unchanged; coverage is limited. [Experimental source patch](https://github.com/FmailX/shalebloom/tree/9ad612f480bba4b4738676027ee9498d2cf65017/source/worldguard-compat).

## Plugin compatibility checks (2026-12-27)

**CoreProtect Community Edition 23.0:** on the published stock 0.2.1-beta, database initialization failed and rollback did not work. The separate experimental source patch passed 10/10 scoped Linux checks, including restart, block logging, rollback and restore; exact SQLite records verified. EntityDamageByBlockEvent is not delivered by the layer. The released JAR remains unchanged; do not rely on stock CoreProtect for history or rollback.

**EssentialsX 2.21.2 + EssentialsChat + EssentialsSpawn + Vault 1.7.3-b131 + LuckPerms 5.5.71:** exploratory tests on the exact released JAR (EssentialsX does not officially list 1.21.1 for this version). Verified balance, payment, overdraft refusal without debit, home and spawn teleport, private and public chat with permission prefix, persistence after restart, and uninterrupted connections. Startup logged an unsupported server warning and failed the PaperMaterialTagProvider initialization; tested fallback functions nevertheless passed. No claim of full compatibility.

**Multiverse-Core 5.9.0:** actual custom flat world creation and teleport worked; two clients in distinct worlds observed independent blocks, and the custom world's diamond block and the Overworld's stone block survived a clean restart. Wider permissions and world-management tests remain pending.

**BungeeCord build 2121:** the exact published 0.2.1-beta JAR accepted the forwarded identity in an isolated setup with IP forwarding, but the client was disconnected when BungeeCord rejected the `minecraft:trigger.objectives` command completion identifier. A fix is being tested; do not treat the released JAR as fully BungeeCord-compatible. Velocity modern forwarding is covered separately above. Never expose an unsigned legacy-forwarding backend directly to the internet; restrict its port to trusted proxy addresses.

**Private Linux candidate:** the [BungeeCord/Velocity source fix](source/bungee-compat/README.md) passed actual protocol 767 join/chunk loading, command completion, switching between two backends and back, exact UUID/IP forwarding, and direct backend login rejection. This is not yet a change to the published JAR or a Windows verification.

[CoreProtect source patch / патч](https://github.com/FmailX/shalebloom/tree/d83d067443ed1e8c53008ba67eb7471167893f00/source/coreprotect-compat)

**QuickShop-Hikari 6.3.0.6:** partially compatible on the exact released 0.2.1-beta with Open Bukkit Layer 0.1.37, LuckPerms, Vault and EssentialsX. Default virtual item display raises ProtocolLib `MAP_CHUNK` / `ChunkCoordIntPair` field errors. With `display-items: false`, direct interaction and zero tax, two non-operator clients created a shop, bought an item, restarted, and bought again; stock 10 → 9 → 8, buyer inventory 0 → 1 → 2, balances 100/100 → 105/95 → 110/90, persisted in H2 across restart. No MAP_CHUNK errors in this workaround test. Display compatibility is unresolved; this is not full plugin support.

**Automatic repair (private Linux candidate):** [verified source patch](https://github.com/FmailX/shalebloom/tree/481f0305b4c09188d3cbdc54443b04f23768e53b/source/automatic-layer-repair) adds persistent pinned assets and staged stock → WorldGuard → combined WorldGuard/CoreProtect repair across seven real starts. 24/24 scoped functional assertions passed (14 WorldGuard, 10 CoreProtect); configuration, persistent assets, region and database integrity retained. Disabled/custom/corrupt cases did not replace the layer; no downgrade or repeated install. Assets must be provisioned locally. Not included in the published JAR and not Windows-tested.

**Private Linux source experiment (2026-12-27):** [native 767 metadata and QuickShop-Hikari 6.3.0.6](source/metadata-767/README.md) verified virtual displays for two TCP clients, chunk unload/reload/reconnect, no phantom pickups and two purchases/two sales across restarts returning stock, inventory and balances to initial values. 7/7 exact metadata round-trips and 10/10 malformed inputs refused. Source only; only the workaround above is available in the published JAR. Three-artifact installer and Windows validation remain pending.

## Cross-version inventory conservation — private Linux candidate (2026-12-27)

Tested Minecraft 1.21.1 (protocol 767), private combined candidate SHA-256 `c310c883e9d4d197f564d6c81ae8f9ad69e20bf2e83f76c18e61b49c539df569`, through an isolated Velocity 3.5.1 build 615 proxy with ViaVersion 5.13.2, ViaBackwards 5.13.2 and ViaRewind 4.2.1. The published 0.2.1-beta JAR is unchanged.

- Two real TCP clients (1.12.2 / protocol 340 and 1.21.2–1.21.3 / protocol 768) passed scoped chest transfers, cursor pickup/drop/close, shift-click, stale-action replay, disconnect with a carried stack, pickup after restart and rejection of a predicted newer-only item. Independent saved player NBT and world-entity reads confirmed canonical item identities and exact counts after three full restarts: no extra or missing items in the tested scenarios.
- Stock Via displays tuff bricks as cobblestone for 1.12.2. The already published [optional stone-fallback generator](source/stone-fallback/README.md) changes 28 reviewed block states across six local mapping tables; the latest test rechecked tuff bricks as ordinary stone on 1.12.2 while preserving the original world block and its item identity. Item mappings remain stock Via; no universal item substitution.
- Protocols 47 (1.8), 766 (1.20.5–1.20.6) and 767 (1.21–1.21.1) also passed login/initial chunks/position smoke checks only.

Not a general anti-duplication, arbitrary-version, security or Windows compatibility guarantee. A separate compatible proxy is required; direct Bukkit Via remains unsupported. Old clients retain rendering and feature limitations. Source and test documentation only; no new downloadable binary.

**PlaceholderAPI 2.12.3 + LuckPerms 5.5.71:** private combined Linux 1.21.1 candidate only (published JAR unchanged). 11/11 scoped assertions passed with two real protocol-767 TCP clients and three clean starts: contextual player/world/online/permission placeholders through an isolated QA expansion, unknown placeholder passthrough, allowed /papi parse, denied guest red permission message, plugin reload and full restart preserving permission results without reassigning them. Network-dependent eCloud/update/security-check features were not verified (outbound intentionally blocked; no safety flags changed). Third-party expansions, TAB and Windows are unverified.

**Native metadata transaction — private Linux candidate:** [source and verified scope](source/metadata-transaction/README.md). 11/11 native fixture tests; actual automatic installation before JVM, buyer QuickShop purchase/restart, interrupted three-file recovery before JVM, three corrupt/unprepared/lock refusals and final healthy restart. All assets/config hashes retained. Known Essentials warnings and occasional deferred QuickShop async shop loading remain; exact preprovisioned assets required. No Windows claim or public JAR change.

## Integrated Open Bukkit metadata delivery — private Linux QA (2026-12-27)

[Verified launcher source and exact test scope](source/metadata-delivery/): 23/23 Java checks and actual isolated startup plus warm restart. Twelve pinned resources staged once from a single JAR with known stock layer and local verified vanilla/report/runtime/dependency caches preseeded (no compatibility asset cache or receipt). QuickShop enabled; six vectors, seven exact metadata outputs, ten malformed rejected; no restaging, exact hashes/mtimes retained. LuckPerms dependency cache was not seeded; offline load failed, existing Essentials errors remain. Windows activation not validated. No new public JAR or benchmark.

## Archived EssentialsX 1.21.1 development build — private Linux QA (2026-12-27)

[Official historical artifact](https://repo.essentialsx.net/snapshots/net/essentialsx/EssentialsX/2.21.0-SNAPSHOT/EssentialsX-2.21.0-20241021.175705-85.jar) (4,187,772 bytes, SHA-256 `15e2f5d51e70e672e4ee17b21a6fcc0ed3fcd8fb4c3f1ad35ef5b60fe5192bf4`), [exact upstream commit](https://github.com/EssentialsX/Essentials/tree/f7a8f86850c9c4f9dee9b6120e6da151cbe81ed0). Its source explicitly includes 1.21.1 in the supported-version set. EssentialsX 2.21.2 instead targets 1.21.8, not 1.21.1; do not spoof the server version. Historical development builds may lack later fixes: not a production recommendation to downgrade data.

Private bundled Linux candidate with Vault 1.7.3-b131 and LuckPerms 5.5.71, verified local dependencies, two real native protocol 767 TCP peers and no OP: /balance, /pay 15 (100/25 to 85/40), 500 overdraft denied/no debit, /sethome, /home actual position, /msg. No unsupported-version or MaterialTags provider exception. Warm restart 7/7 verified including balances, home, permissions, overdraft denial and message delivery. No spawn module/full plugin coverage, Windows or current stable certification claimed. Public 0.2.1-beta unchanged; prior details above remain scoped to their exact versions and build hashes.

## TAB 6.3.0 through Velocity — private Linux QA (2026-12-27)

Direct installation on the tested private Shalebloom backend failed for both official TAB 6.3.0 Paper-targeted and universal JARs. The Paper build requires recognized Paper; the universal build fails to initialize its Paper 1.21.1 implementation because it uses direct NMS. Two clients nevertheless retained native player information and did not disconnect. No direct Bukkit TAB compatibility is claimed, and server identity was not spoofed.

Working isolated arrangement: TAB universal 6.3.0 and VelocityScoreboardAPI **2.1.0** on **Velocity 3.5.1 build 615**, not in the backend plugins folder. Universal TAB SHA-256 `cc3abae189503a34d4d70aa869a9d9e85f9b6328b55588d26c0fbb52bf2a2000`; scoreboard API SHA-256 `dbf3fb5bf9b153880362ee7c471d211147d3800ed6ff1352d128efdbe8aff05a`. Two real native protocol767 clients, modern forwarding with exact UUID/IP and direct backend refusal: 16/16 checks passed for configured header/footer (online=2), both formatted names, nametag/team packets, sidebar objective/display slot 1, joining/chunks/position and no unexpected disconnects. Both proxy and backend stopped cleanly. API 2.1.3 rejected because it requires a newer Velocity, 2.0.0 worked with a version-range warning; the tested combination uses 2.1.0. Only proxy-local placeholders verified; no backend TAB bridge, universal plugin parity, Windows, or production-security configuration claimed. Published JAR unchanged.

## FastAsyncWorldEdit 2.15.2 — private Linux QA (2026-12-27)

[Exact official GitHub Bukkit artifact](https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.15.2/FastAsyncWorldEdit-Bukkit-2.15.2.jar), 14,169,809 bytes, SHA-256 `d884b2833ae2e0b3e4bcad9669c716aa5b442a70b0e7a841f126ddaae42f71be`, commit e9ed0d1bb63921a4139eadbbacdf0ebf4030fcc1. Official release includes a 1.21.1 registry/tree fix. The separate Modrinth artifact has different published hashes, so this test does not claim both are byte-identical.

On the private bundled candidate, the existing Open Bukkit FAWE adapter was selected automatically. Two actual native protocol767 peers; operator placed an eight-block selection with //set gold_block, //undo restored air, second //set placed the same eight blocks. Each peer independently received exactly 24 updates (8 gold state2091, 8 air=0, 8 gold). Warm restart retained all eight, adjacent air unchanged, no item entities in examined 10-block radius and independently decoded both saved player inventories empty. First run 8/8 and restart 5/5, clean stops and no unexpected kicks. Offline update check and generic performance warning remain. No all-feature/lighting/NMS/performance, Windows, or production compatibility claim; published JAR unchanged.

## Shalebloom 0.2.2-beta — additional verified Linux scope

- **QuickShop-Hikari 6.3.0.6:** bundled pinned metadata components activate only for the exact tested plugin or recognized managed receipt, with hash verification, startup journal recovery and refusal of ambiguous custom files. Final Linux restore and warm launch both passed the native metadata probe: 6 vectors, 1 canonicalization, 7 exact metadata matches, 10 malformed cases rejected; all 12 cached files had unchanged checksums and timestamps on restart. The WorldGuard/CoreProtect-only persistent repair assets are a separate route; they are not bundled. Do not rely on unpatched WorldGuard for protection or unpatched CoreProtect for rollback.
- **EssentialsX 2.21.2 / Vault / LuckPerms:** 10 first-boot and 7 warm checks passed on the exact branded candidate, including two real non-op clients, balance, pay, rejected overdraft, home teleport, private messages and persistence. The Bukkit material-tag fallback returned the expected tested tags; the official version warning and PaperMaterialTagProvider error remain. This is not a supported-version declaration or full compatibility.
- **External Velocity 3.5.1-615 and Via plugins:** final candidate repeated real protocol 340 and 768 inventory transfer, stale click rejection, canonical item drop/pickup and reconnect. Independent saved player NBT preserved exact item identities and totals (3 tuff bricks; 1 tuff brick + 3 cobblestone), empty chest and no saved dropped items. In separate restart check, 47, 766 and 767 received login, first chunks and position. Optional reviewed full-cube visual mappings rendered tuff bricks as stone on 340 while preserving native world identity. These mappings are not bundled, and item substitution remains Via reversible placeholders. No universal cross-version safety, gameplay or anti-duplication claim.

## Safe proxy deployment

Legacy BungeeCord-compatible forwarding is not an authentication boundary by itself. Keep every backend listener on a private interface or behind a firewall that permits only the intended proxy. Configure `proxy.trusted-proxies` with valid, narrow addresses or CIDR ranges and check startup logs for configuration warnings. Do not rely on an empty allowlist. Prefer signed Velocity modern forwarding with a strong shared secret when your client/proxy setup supports it, and keep the frontend authentication appropriate to your network. Validate direct backend connection rejection in an isolated test before opening the proxy to players. These precautions apply even when a proxy compatibility test passes; they are deployment guidance, not a new binary release or universal security guarantee. [PaperMC forwarding guide](https://docs.papermc.io/velocity/player-information-forwarding/) · [Securing backend servers](https://docs.papermc.io/velocity/security/).

## ViaVersion 5.2.1 — direct Bukkit plugin test (2026-12-27)

The [official ViaVersion 5.2.1 artifact](https://github.com/ViaVersion/ViaVersion/releases/tag/5.2.1) (SHA-256 `2b1f370bd81be6055dd1e6cce46926bd852b235e6448d66bda6c95fbac962ac3`) did **not** load directly through Open Bukkit Layer 0.1.37 on the published Shalebloom 0.2.3-beta or the private 0.2.4-beta Linux candidate. The actual startup reports an unavailable Java Netty class and disabled NMS mode for 1.21.1. Both servers remained usable by two native protocol-767 clients and stopped cleanly. The same artifact loaded and listed both clients successfully on Paper 1.21.1 build 133. Do not rely on the direct Bukkit installation for cross-version connections. External Velocity with Via plugins is a distinct setup; see the current qualification below. No cross-version login was attempted in this direct-plugin test, and no new binary was published.

## External Velocity / Via — current release qualification (2026-12-27)

The published **[Shalebloom 0.2.3-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta)** Linux build (JAR SHA-256 `897b72d3f4c2fa8a27f97ea6fcb781cc7695f18c233692c3a306b6d9f1e0e821`) passed 5/5 ordinary TCP client joins through official Velocity 3.5.1 build 615, ViaVersion 5.13.2, ViaBackwards 5.13.2 and ViaRewind 4.2.1: protocols 47 (1.8.x), 340 (1.12.2), 766 (1.20.5–1.20.6), 767 (1.21–1.21.1) and 768 (1.21.2–1.21.3). Each reached play, received an initial chunk and confirmed its position. A private 0.2.4-beta Linux candidate passed the same checks; no new JAR was published.

Two simultaneous real protocol 340/768 clients also passed ordinary shift-click chest transfers and a clean server/proxy restart: the older client retained four canonical tuff bricks, the newer retained three cobblestone, and the chest was empty. Independent saved player NBT (DataVersion 3955) confirmed exact identities/counts and no Via metadata. The unchanged server block was tuff bricks; stock Via displayed it as cobblestone (legacy state 64), **not ordinary stone**. Optional reviewed stone visual mappings described above are not bundled. These are isolated loopback Linux tests with modern forwarding and test identities, not production authentication, a Windows/graphical-client test, or a guarantee of all gameplay or anti-duplication protection. Use the safe deployment guidance above.

**Optional stone visual requalification:** With the same reviewed six local ViaBackwards overrides, both current Linux builds passed 33/33 actual protocol 340/767 block updates (28 missing cubes as ordinary stone and 5 unchanged controls), all 33 fresh legacy chunk states and canonical block identities after restart, plus the same ordinary 340/768 chest transfers and saved inventory checks. See the [optional source-only helper and installation instructions](source/stone-fallback/README.md). Nothing is bundled; this is not universal substitution or a general anti-duplication guarantee.

## EssentialsX 2.21.0 — narrow command compatibility (2026-12-27)

The [official EssentialsX 2.21.0 JAR](https://github.com/EssentialsX/Essentials/releases/tag/2.21.0) (SHA-256 `5704322a54836b984b110f7e2208baed1886c2efed4446b497e67e512fec90c5`) loaded and enabled via Open Bukkit Layer 0.1.37 on the exact public 0.2.3-beta and private 0.2.4-beta Linux builds. Two actual native protocol-767 clients joined. An operator set `/sethome lab` at (0.5, 101, 0.5), returned from (8.5, 101, 0.5) with `/home lab`, and returned again after a clean restart; saved plugin YAML confirmed the home in both builds. Paper 1.21.1 build 133 passed the same initial home test. All processes stopped cleanly.

This is **partial compatibility**: EssentialsX 2.21.0 reported an unsupported-server-version warning on both Shalebloom and Paper 1.21.1. On Shalebloom specifically, its PaperMaterialTagProvider failed to initialize because the compatibility layer's newer Paper API expected a missing material tag. It selected its Bukkit fallback instead. A narrow isolated tag fixture confirmed the cause; an API-only correction is being evaluated, not shipped. The offline fixture also deliberately blocked network update checks. No full EssentialsX, Windows, graphical-client or performance claim; no new binary.

## Vault 1.7.3 / EssentialsX 2.21.0 / LuckPerms 5.5.71 — direct service API check (2026-12-28)

The [official Vault 1.7.3-b131 release](https://github.com/MilkBowl/Vault/releases/tag/1.7.3) (JAR SHA-256 `a6b5ed97f43a5cf5bbaf00a7c8cd23c5afc9bd003f849875af8b36e6cf77d01d`) registered EssentialsX Economy, LuckPerms Permission and LuckPerms Chat providers via stock Open Bukkit Layer 0.1.37 on the exact public 0.2.3-beta and private 0.2.4-beta Linux builds. Two native protocol-767 non-operator clients joined each fresh server and after a clean restart. A separate QA plugin used Vault's actual economy API to deposit 17 and withdraw 5 test currency units (balance 0 → 12; the other player's balance stayed 0). The Vault permission API returned true for the explicitly granted test permission and false for the other player's explicitly denied permission, including after restart. Independent saved EssentialsX YAML confirmed balances 12 and 0. Paper 1.21.1 build 133 passed the same test. All six process runs stopped cleanly.

This confirms the tested economy and permission service calls and Chat provider registration, not full Vault or chat metadata compatibility. The EssentialsX version warning and known material-tag fallback described above remain. Linux loopback QA with test identities and network update checks blocked; no Windows/graphical-client or performance claim and no new binary.

## Multiverse-Core 4.3.14 and 5.8.2 — worlds and restart (2026-12-28)

**Recommended tested version: [Multiverse-Core 5.8.2](https://modrinth.com/plugin/multiverse-core/version/5.8.2).** Its official JAR (SHA-256 `792252b6bbcf17c94ab8385e595281c830d7a40c946aea1832d8a010702bb630`) created a normal extra world, teleported an actual native 767 client there and back to the Overworld, and repeated both teleports after a clean restart on the exact public 0.2.3-beta and private 0.2.4-beta Linux builds. The second client remained in the original world throughout. Stock Open Bukkit Layer 0.1.37 and its 64 verified libraries were used.

[Multiverse-Core 4.3.14](https://modrinth.com/plugin/multiverse-core/version/4.3.14) (SHA-256 `27630e97c68612f2ccd1af729055528e22887923cce6f6cecc34e45583e5ae11`) created the world and teleported correctly initially on both Shalebloom builds, but listed it as unloaded after restart and could not teleport there. The older plugin checks for a standalone world folder, while the actual saved world was inside `world/dimensions/minecraft/qa_extra`; it was not deleted. Paper 1.21.1 build 133 passed the same creation, teleport and restart tests with both plugin versions.

In two additional isolated migration tests, replacing 4.3.14 with 5.8.2 reloaded the already saved world in place, restored teleporting and preserved its original seed and exact world-generation settings file. All ten pre-existing region files across the two worlds remained present (six byte-identical; four changed during gameplay/save). Back up your world and plugin settings before upgrading; do not delete or manually move a world just because version 4.3.14 calls it unloaded. All 14 test processes stopped cleanly. These narrow Linux tests do not establish compatibility of all Multiverse features, addons, world contents or Windows. No new JAR published.

## Plugin version commands — profile configuration (2026-12-28)

If `/version Multiverse-Core` reports an incorrect argument while `/plugins` lists the plugin, check `soulshale.toml`. The `vanilla` profile disables Bukkit's version commands by default; the `balanced` profile enables them. To retain your existing gameplay profile, set this in the existing `[commands]` section (create it if absent) and restart:

```toml
[commands]
bukkit-commands = true
```

Use unquoted plugin names, for example `/version Multiverse-Core`, `/ver Multiverse-Core`, or `/version Open Bukkit Layer`. Use a permission plugin to manage `bukkit.command.version` if needed. The quoted name returned the same no-match result on Paper. Five actual isolated Linux runs on released 0.2.3-beta, private 0.2.4-beta and Paper 1.21.1 build 133 confirmed the scoped console and two-client behaviour with Multiverse-Core 5.8.2, including the negative vanilla-profile control and explicit setting on 0.2.3-beta. No plugin parser or binary change was required, and no new JAR was published.

## TAB 6.3.0 / 5.5.0 — direct and Velocity compatibility (2026-12-28)

**Direct Bukkit installation is not supported in the tested builds.** On the exact public 0.2.3-beta and private 0.2.4-beta Linux builds, stock Open Bukkit Layer 0.1.37 could not initialize [TAB 6.3.0](https://github.com/NEZNAMY/TAB/releases/tag/6.3.0) (both official JAR variants) or [TAB 5.5.0](https://github.com/NEZNAMY/TAB/releases/tag/5.5.0). The Paper-specific 6.3.0 variant rejected the platform, the universal variant failed its Paper NMS provider, and 5.5.0 failed on missing Netty `ChannelDuplexHandler`. Both versions worked in the scoped direct Paper 1.21.1 build 133 control. A plugin's presence in `/plugins` is not proof of working features.

**Verified alternative: run TAB on the Velocity proxy, not inside Shalebloom.** Use Velocity 3.5.1 build 615, Java 25, the universal `TAB.v6.3.0.jar` and [VelocityScoreboardAPI 2.1.0](https://github.com/NEZNAMY/VelocityScoreboardAPI/releases/tag/2.1.0), both in the proxy's `plugins/` directory. Follow the safe modern-forwarding guidance above. In both Shalebloom builds, two actual protocol-767 clients received TAB header/footer, teams for both players, the player-list score objective/display slot and scores for both players. Proxy console `btab parse <player> %player%` and `btab parse <player> %online%` returned the correct test name and online count (2). Without ScoreboardAPI, header/footer still worked; scoreboard-dependent features were unavailable. Version 2.1.3 failed on Java 21 (requires Java 25) and then rejected Velocity 3.5.1 on Java 25 (requires Velocity 4.4.1+), so do not simply substitute it into this combination.

16 scoped isolated Linux scenarios, 24 actual processes stopped cleanly. The sidebar, below-name, backend PlaceholderAPI integration, cross-version clients and Windows were not qualified here. No performance or graphical-client claim; no new JAR published.

## WorldEdit 7.3.9 — schematic interchange (2026-12-28)

With the existing repaired WorldEdit compatibility adapter on Open Bukkit Layer 0.1.37, the official WorldEdit Bukkit 7.3.9 JAR (SHA-256 `75df26f120ff424e62cba3a6e41b3b4e496251d5613b3c55c5f35b96bd8fd57c`) passed a scoped schematic round-trip on the exact public 0.2.3-beta and private 0.2.4-beta Linux builds. An administrator copied and saved three blocks (an oak log with horizontal axis, a diamond block and a chest containing exactly three diamonds). Independent gzip NBT inspection confirmed Sponge schematic version 3, DataVersion 3955, exact palette, dimensions and chest contents. After clearing and restarting, `//schem load` and `//paste -o` restored the original blocks and contents; a later restart, offset paste and `//undo` preserved the original.

In additional actual cross-import tests, the Paper 1.21.1 build 133 schematic was imported into both Shalebloom builds, and the public Shalebloom schematic was imported into Paper. The same three blocks and chest contents survived the offset paste, and undo left the original intact. The saved files were not byte-identical; their tested contents were compatible. All 12 isolated processes stopped cleanly, and the second client received 63 verified block updates across the runs. This used the existing verified adapter preinstalled; automatic adapter download was not tested here. These are small administrator-created schematics, not a guarantee of all block entities, entities, rotations, large structures, survival anti-duplication, arbitrary versions, Windows or performance. No new JAR published.

## Furnace, hopper and stored experience — gameplay regression (2026-12-28)

With plugins disabled, the exact released 0.2.3-beta and private 0.2.4-beta Linux builds matched Paper 1.21.1 build 133 in two narrow tests. Two raw gold items smelted naturally; both connected native 767 clients saw the two ingots, a real shift-click transferred both to one player's inventory, the other saw an empty output, and only the first player received two experience points. A clean restart preserved the result. In a separate test, a hopper delivered two ingots into a chest without awarding experience; the furnace's stored recipe count persisted across restart. Powering the hopper and manually collecting a third naturally smelted ingot awarded exactly three experience points once. A further restart preserved two ingots in the chest, one in the player's inventory, three experience points, an empty furnace output and cleared recipe count. Independent saved player NBT confirmed the item and experience totals. All 15 actual isolated processes stopped cleanly. This is not a general anti-duplication, all-recipe, crash-recovery, Windows or performance guarantee; no new JAR published.

## Brewing and drinking potions — gameplay regression (2026-12-28)

With plugins disabled, the exact released 0.2.3-beta and private 0.2.4-beta Linux builds matched Paper 1.21.1 build 133 in the tested brewing sequence. Three water bottles brewed naturally into awkward potions, remaining fuel 19; after a clean restart they brewed into strength potions, remaining fuel 18. Two actual native 767 clients saw the same potion components. One player took the three potions using real shift-clicks; the other saw each bottle removed. The three potion components persisted after restart. A separate interrupted mid-brew clean restart resumed the partial brewing process and finished with three awkward potions and fuel still 19.

The player then drank one strength potion via ordinary survival input. The actual effect packet and server state confirmed Strength, the inventory held two unchanged strength potions and one empty glass bottle, and the peer had neither items nor the effect. After another clean restart, the effect persisted with decreased duration, not a renewed effect, and the inventory stayed exact. Independent saved player NBT confirmed these results. All 21 isolated processes stopped cleanly. This is a scoped compatibility check, not a guarantee of other recipes, custom potion effects, crash recovery, Windows, performance or general anti-duplication protection; no new JAR published.
