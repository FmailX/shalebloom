# Experimental WorldGuard compatibility patch — Minecraft 1.21.1

**Source-only engineering update, not a new Shalebloom release.** The published 0.2.1-beta JAR is unchanged and remains unsuitable for relying on WorldGuard region protection without additional verification.

This narrow patch targets the exact Open Bukkit Layer [v0.1.37](https://github.com/hthoene/open-bukkit-layer/tree/v0.1.37) used in our isolated Linux test. WorldGuard 7.0.12, WorldEdit 7.3.9 (with the existing compatibility adapter) and LuckPerms 5.5.71 were installed together. The patch adapts missing legacy entity names and resolves the original 1.21.1 trim-template item tag through the native registry; the compatibility cache version is incremented. Two native protocol-767 test clients confirmed seven checks: guest break/place/chest access denied within a region, the equivalent actions allowed outside, and non-operator owner break allowed. This is limited coverage: other entities, flags, explosions, fluids, pistons, use interactions, other plugin versions and Windows have not been comprehensively verified. Do not treat this as a universal WorldGuard compatibility or production security guarantee.

## Reproduce the local build

Obtain the exact upstream source tag and unmodified layer installation from authorized sources. With Python 3, GNU patch and Temurin JDK 27.0.1.1 installed, run in a disposable copy:

```sh
python3 build_worldguard_compat.py --upstream /path/to/open-bukkit-layer-v0.1.37 --layer /path/to/unmodified/plugins/openbukkit --javac /path/to/jdk-27/bin/javac --out /path/to/new-local-compat.jar
```

The builder checks original JAR/source digests, requires bit-identical recompilation of the original classes, verifies exactly three changed class hashes, writes a new file without changing the existing installation, and rejects unexpected entries. Tested local output SHA-256: `8fa9bb0ab100e6ae4f51a9bf3a1b8f32be1069bdd15229b761f7e0e7fa117390`. This is not a recommendation to deploy the patch on a public server.

## Licensing

The modified upstream files are GPL-3.0-only, as indicated by their upstream SPDX notices. Copyright and authorship of the upstream Open Bukkit Layer remain with its contributors. The patch is distributed under GPL-3.0-only with the accompanying upstream license. The separate build utility is Shalebloom tooling; no proprietary Minecraft resources, server JAR, or compiled third-party JAR are redistributed.
