#!/bin/sh
set -eu
sha256sum -c MANIFEST.sha256
patch -s -F0 -o - native/before.rs <native/native.patch | cmp - native/after.rs
patch -s -F0 -o - launcher/before.java <launcher/launcher.patch | cmp - launcher/after.java
p=org/openbukkit/compat/worldedit
patch -s -F0 -o - adapter/upstream/$p/OpenBukkitAdapter.java <adapter/worldedit-7.3.8.patch | cmp - adapter/src/$p/OpenBukkitAdapter.java
for c in OpenBukkitWorldAccess OpenBukkitBlockMaterial; do cmp adapter/upstream/$p/$c.java adapter/src/$p/$c.java; done
echo 'Patch round trips OK'
