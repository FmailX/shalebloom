#!/bin/bash
set -euo pipefail
: "${BASE:?}" "${RUNTIME:?}" "${LICENSE_SOURCE:?}" "${OUTPUT:?}" "${QS:?}"
here=$(cd "$(dirname "$0")"&&pwd); cd "$here"
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
mkdir "$tmp/compiled"
javac --release 21 -cp "$BASE" -d "$tmp/compiled" postimage/dev/soulshale/launcher/*.java
python package.py "$BASE" "$tmp/compiled" "$RUNTIME" "$LICENSE_SOURCE" "$OUTPUT"
python - "$OUTPUT" "$tmp/duplicate.jar" <<'PY'
import sys,zipfile
with zipfile.ZipFile(sys.argv[1]) as src,zipfile.ZipFile(sys.argv[2],'x') as out:
    names=[n for n in src.namelist() if n.startswith('soulshale/metadata767/')]
    for n in names: out.writestr(n,src.read(n))
    out.writestr(names[0],src.read(names[0]))
PY
javac --release 21 -cp "$tmp/compiled" -d "$tmp/compiled" MetadataAssets767Test.java
java -cp "$tmp/compiled" dev.soulshale.launcher.MetadataAssets767Test "$OUTPUT" "$QS" "$tmp/duplicate.jar"
