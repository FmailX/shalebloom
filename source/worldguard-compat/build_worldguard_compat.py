#!/usr/bin/env python3
"""Build a narrow local Open Bukkit Layer 0.1.37 legacy API compatibility patch.

Shalebloom original tooling; the upstream source modifications retain
the upstream GPL-3.0-only terms. No server, original jar or cache is modified.
"""
import argparse,hashlib,os,subprocess,tempfile,zipfile
from pathlib import Path
BASE='f0b77df22a1d7d61fa05a955e5d9312533308ddbb873abb478b1e0576ce7590e'
SRC={
 'LegacyApi.java':'0595f5ef6811929ffb73c4bd13b25d44ab31d9e1e8ade9c0da94c2b12859c7ad',
 'LegacyNames.java':'c2e232afb74ecb53d33eac01dd457093810ee9fd937ebb29b327daf487cae54d',
}
PATCHED={
 'org/openbukkit/LegacyNames$1.class':'600b3fd7b880c4c1d78ffc0de0da6a6cd3cc396dca153c7adaadc987e972fb0e',
 'org/openbukkit/LegacyNames.class':'102dccede3148791dab8fd1db8ea141ad68f13800d24514fadc17cedb71382dc',
 'org/openbukkit/LegacyApi.class':'b12b3a103e3fbebf4869c659a19863943e348a964255fc127016cb8c39bca342',
}
def sha(data):return hashlib.sha256(data).hexdigest()
def require(value,message):
 if not value:raise SystemExit(message)
def main():
 ap=argparse.ArgumentParser(description=__doc__)
 ap.add_argument('--upstream',required=True,type=Path,help='Exact official v0.1.37 source root (extracted locally)')
 ap.add_argument('--layer',required=True,type=Path,help='Existing unmodified plugins/openbukkit directory (read-only input)')
 ap.add_argument('--javac',required=True,type=Path,help='Temurin JDK 27.0.1.1 javac path')
 ap.add_argument('--out',required=True,type=Path,help='New output JAR path; never overwrites')
 a=ap.parse_args();layer=a.layer.resolve();source=a.upstream.resolve()/'bukkit/src/org/openbukkit'
 original=layer/'openbukkit.jar';dest=a.out.resolve()
 require(not dest.exists() and dest!=original,'Output must be a new local file')
 require(sha(original.read_bytes())==BASE,'Not the exact supported Open Bukkit Layer 0.1.37 openbukkit.jar')
 libs=sorted((layer/'libraries').rglob('*.jar'))
 require(libs,'Missing the layer libraries')
 cp=os.pathsep.join(map(str,[original,layer/'openbukkit-jvm.jar',*libs]))
 with tempfile.TemporaryDirectory(prefix='shalebloom-wg-build-')as tmp:
  root=Path(tmp);dirs=[root/'original',root/'patched'];outputs=[root/'original-classes',root/'patched-classes']
  for d,o in zip(dirs,outputs):
   d.mkdir();o.mkdir()
  for name,expected in SRC.items():
   raw=(source/name).read_bytes();require(sha(raw)==expected,'Wrong upstream source SHA-256: '+name)
   (dirs[0]/name).write_bytes(raw)
   (dirs[1]/name).write_bytes(raw)
  patch=Path(__file__).with_name('worldguard-compat.patch').resolve()
  subprocess.check_call(['patch','--batch','--forward','--fuzz=0','-p1','-i',str(patch)],cwd=dirs[1])
  for d,o in zip(dirs,outputs):
   subprocess.check_call([str(a.javac.resolve()),'--release','25','-cp',cp,'-d',str(o),*[str(d/name)for name in sorted(SRC)]])
  before={str(p.relative_to(outputs[0])).replace(os.sep,'/'):p.read_bytes()for p in outputs[0].rglob('*.class')}
  after={str(p.relative_to(outputs[1])).replace(os.sep,'/'):p.read_bytes()for p in outputs[1].rglob('*.class')}
  require(before.keys()==after.keys(),'Recompiled class set changed')
  changes={n:after[n]for n in after if after[n]!=before[n]}
  require({n:sha(b)for n,b in changes.items()}==PATCHED,'Patched class hashes do not match tested build')
  temp=root/'candidate.jar'
  with zipfile.ZipFile(original)as z,zipfile.ZipFile(temp,'x')as out:
   require(len(z.namelist())==len(set(z.namelist())),'Duplicate jar entries')
   require(not any(n.startswith('META-INF/')and n.endswith(('.SF','.RSA','.DSA','.EC'))for n in z.namelist()),'Signed input is not supported')
   for n,b in before.items():require(z.read(n)==b,'Original class is not bit-identical: '+n)
   for e in z.infolist():out.writestr(e,changes.get(e.filename,z.read(e)))
  with zipfile.ZipFile(original)as old,zipfile.ZipFile(temp)as new:
   require(old.namelist()==new.namelist(),'Jar entries changed')
   require({n for n in old.namelist()if old.read(n)!=new.read(n)}==set(changes),'Unexpected changed jar entry')
  # Exclusive creation; no existing JAR/installation is modified.
  with dest.open('xb')as f:f.write(temp.read_bytes())
 print('Generated local compatibility JAR:',dest)
 print('SHA-256:',sha(dest.read_bytes()))
 print('Verified exactly three class replacements; the original server and layer remain unchanged.')
if __name__=='__main__':main()
