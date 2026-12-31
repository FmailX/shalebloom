# Shalebloom WorldEdit source supplement

This archive contains the complete adapter sources and the launcher and native integration changes. It excludes the rest of the server, game data, dependencies and binaries. Run `sh check.sh` here with GNU patch and coreutils to verify the files and all three patch round trips.

## Rebuild the adapter

Use Bash and Eclipse Temurin 25.0.5.1+2 on Linux x86_64. The tested JDK archive SHA-256 is 760f91b22c3efc9bd1b64ff950598231be82928cc807e30691a0e7a2995a62c0. Set INPUTS to an absolute directory containing official WorldEdit Bukkit 7.3.9 as worldedit.jar and Open Bukkit Layer 0.1.37 with its 64 libraries. The Linux layer archive SHA-256 is f35b3e3b8cb8fe3c01a34b9bed9b9534903b898bcd3122814b19765a219f7184. Use a fresh build directory. The classpath below uses only listed inputs.

```bash
set -euo pipefail
root=$PWD
(cd "$INPUTS" && sha256sum -c "$root/adapter/inputs.sha256")
cp=
while read -r digest file; do
  cp="${cp:+$cp:}$INPUTS/$file"
done < adapter/inputs.sha256
mkdir build
mkdir build/classes
javac --release 25 -proc:none -cp "$cp" -d build/classes adapter/src/org/openbukkit/compat/worldedit/*.java
jar --create --file build/adapter.jar --date=2026-12-22T00:00:00Z -C build/classes .
```

The three modified Java sources reproduced all five adapter class files in verification. ZIP metadata can change the archive digest. Do not substitute a rebuild for the pinned resource unless the complete file matches. The accepted file is 15508 bytes with SHA-256 69a202c0fe682a7aed99cb2759ac4957560a2e33adf4154111543042b41ca249. The source patch compares adapter/upstream with adapter/src.

## Integrate in matching source trees

Compare the target files with native/before.rs and launcher/before.java first. Apply native/native.patch with `patch -F0 -p1` from the server source root and launcher/launcher.patch with the same command from the Java source root. Compare the results with the supplied after files. Use the existing locked server build and Java release 21 launcher build. BootstrapDownload.java is unchanged context. StageTest.java takes a fresh directory, the official plugin path and the pinned adapter path. The archived validation covered 13 staging scenarios.

Include exactly one resource under the following prefix in the launcher archive.

```
soulshale/worldedit-repair137/Shalebloom-WorldEdit-compat-7.3.8-7.3.9.jar
```

Replace the legacy separate-download notice with SHALEBLOOM-WORLDEDIT-NOTICE.txt. Supply the source supplement alongside the distribution. Keep license files and notices outside the strict resource prefix.

The launcher stages in plugins/.shalebloom-layer-assets. The native installer retains a verified plugins/.cache entry as first choice and leaves unknown cache entries untouched. When the conventional entry is absent, auto-setup must be enabled for activation from staging. Auto-update and the stock adapter check still apply. No TLS changes are required.
