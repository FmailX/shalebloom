# Experimental CoreProtect tag compatibility — 1.21.1

**Source-only engineering update. The public 0.2.1-beta server JAR remains unchanged.** On isolated Linux, stock Open Bukkit Layer 0.1.37 loaded CoreProtect Community Edition 23.0 but failed to initialize its database because the newer Bukkit API's bamboo-support tag was null. Logging/rollback did not work. The patch adapts the newer `minecraft:supports_bamboo` lookup to the live native 1.21.1 `minecraft:bamboo_plantable_on` tag only when the former is missing. It does not substitute empty membership, invent blocks, or overwrite existing tags.

Tested with the [official CoreProtect 23.0 artifact](https://modrinth.com/project/coreprotect/version/anOhDobp), LuckPerms 5.5.71 and the published Shalebloom JAR (SHA-256 `14d989e02d5a48c025c2a25b8000e144177d6434c3e7813250969837da4cde15`). The tag-only patch passed five live checks using two real protocol-767 test clients, plus five restart checks: normal block edits, actual rollback and restore, persisted history, rollback/restore of a prior break after restart, and uninterrupted connections. Independent SQLite examination confirmed exactly the two expected user block log records and restored rollback state. A combined local WorldGuard + CoreProtect patch also passed the five initial CoreProtect checks. **Limitations:** entity damage by block events are not delivered by this layer, other CoreProtect features, versions, Windows, large rollbacks and production security are not certified.

## Reproduction

Use an unmodified official layer install or the exact previously tested WorldGuard-patched layer. Obtain source from [Open Bukkit Layer v0.1.37](https://github.com/hthoene/open-bukkit-layer/tree/v0.1.37), and use Python 3, GNU patch and Temurin JDK 27.0.1.1.

```sh
python3 build_coreprotect_compat.py --upstream /path/to/open-bukkit-layer-v0.1.37 --layer /path/to/plugins/openbukkit --javac /path/to/jdk-27/bin/javac --out /path/to/new-local-compat.jar
```

The builder verifies exact source and base hashes, original class bit-identical recompilation and one altered class only, then writes a new local JAR. The tested tag-only generated output SHA-256 is `eaeb026c98c1c9ae2ee2280bca996cb51913d5b96cab3663fa3f91a3951308b1`. The combined tested output is `1a98bf5c71800f8a8c040aeee0ac3402e7560537883eb3d169441ed35b33fa88`. No original layer installation is changed automatically.

## Licensing

The modified upstream `VTag.java` is GPL-3.0-only; the patch retains that license and upstream contributor attribution, with the original GPL license supplied here. No compiled third-party JAR or proprietary Minecraft content is redistributed. The build utility is independent Shalebloom tooling.
