#!/usr/bin/env python3
"""Private QA packaging. Exact base, exact asset pin list, no network."""
import copy, hashlib, pathlib, re, sys, zipfile
base, compiled, runtime, license_dir, out = map(pathlib.Path,sys.argv[1:])
def sha(data): return hashlib.sha256(data).hexdigest()
assert sha(base.read_bytes())=="0a400ca7f297ab4ed8dc9db0e8920fd088e5e610fc63a60b1d3b6c524dd02a4d"
assert not out.exists()
java=(pathlib.Path(__file__).parent/'postimage/dev/soulshale/launcher/MetadataAssets767.java').read_text()
pins={name:(int(n),h) for name,n,h in re.findall(r'new Pin\("([^"]+)",(\d+),"([a-f0-9]{64})"\)',java)}
assert len(pins)==12
mapping={'metadata767-manifest.json':runtime/'manifest.json',
'metadata767-gpl-3.0-LICENSE':license_dir/'gpl-3.0/LICENSE',
'metadata767-gpl-3.0-NOTICE':license_dir/'gpl-3.0/NOTICE',
'metadata767-apache-2.0-LICENSE':license_dir/'apache-2.0/LICENSE',
'metadata767-apache-2.0-SOULSHALE-NOTICE':license_dir/'apache-2.0/SOULSHALE-NOTICE',
'metadata767-apache-2.0-OPENBUKKIT-NOTICE':license_dir/'apache-2.0/OPENBUKKIT-NOTICE'}
assets={}
for name,(n,h) in pins.items():
    data=mapping.get(name,runtime/name).read_bytes()
    assert len(data)==n and sha(data)==h,name
    assets['soulshale/metadata767/'+name]=data
prefix='dev/soulshale/launcher/'
def add(dst,name,data):
    info=zipfile.ZipInfo(name,(1980,1,1,0,0,0));info.compress_type=zipfile.ZIP_STORED;info.external_attr=0o644<<16
    dst.writestr(info,data)
with zipfile.ZipFile(base) as src:
    names=src.namelist()
    assert len(names)==len(set(names))
    assert not any(n.upper().startswith('META-INF/') and n.upper().endswith(('.SF','.RSA','.DSA','.EC')) for n in names)
    assert not any(n.startswith('soulshale/metadata767/') for n in names)
    assert sha(src.read(prefix+'BootstrapDownload.class'))=='fe6c185e8ab5c5952457a4e82a079272646104c03724fbe77f52a495ecdf9a61'
    assert src.read(prefix+'BootstrapDownload$Pinned.class')==(compiled/prefix/'BootstrapDownload$Pinned.class').read_bytes()
    replacement=prefix+'BootstrapDownload.class'
    with zipfile.ZipFile(out,'x',compression=zipfile.ZIP_STORED) as dst:
        for i in src.infolist():
            dst.writestr(copy.copy(i),(compiled/replacement).read_bytes() if i.filename==replacement else src.read(i))
        for p in [compiled/prefix/'MetadataAssets767.class',compiled/prefix/'MetadataAssets767$Pin.class']:
            assert prefix+p.name not in names
            add(dst,prefix+p.name,p.read_bytes())
        for name,data in assets.items():add(dst,name,data)
    with zipfile.ZipFile(out) as dst:
        assert dst.testzip() is None
        assert all(dst.read(x)==src.read(x) for x in names if x!=replacement)
        assert all(dst.read(x)==v for x,v in assets.items())
        assert len(dst.namelist())==len(names)+len(assets)+2
print(out.stat().st_size,sha(out.read_bytes()),'all pre-existing entries unchanged except exact launcher entry; 12 pinned resources')
