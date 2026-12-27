#!/usr/bin/env python3
"""Build a narrow local Open Bukkit Layer v0.1.37 CoreProtect tag alias.
Modified upstream Java code retains GPL-3.0-only terms. Never edits the original installation.
"""
import argparse,hashlib,os,subprocess,tempfile,zipfile
from pathlib import Path
BASE={
 "f0b77df22a1d7d61fa05a955e5d9312533308ddbb873abb478b1e0576ce7590e":"eaeb026c98c1c9ae2ee2280bca996cb51913d5b96cab3663fa3f91a3951308b1",
 "8fa9bb0ab100e6ae4f51a9bf3a1b8f32be1069bdd15229b761f7e0e7fa117390":"1a98bf5c71800f8a8c040aeee0ac3402e7560537883eb3d169441ed35b33fa88",
}
SOURCE='63baabc1466e68a6a57643d038a2714378cfef0e0893b41e0614371fa7e7f99c'
PATCHED='21bfbab3eec242b931afdb7e75b530b43f4212c1c90db29662a4b34f130dbe1a'
ENTRY='org/openbukkit/registry/VTag.class'
def sha(b):return hashlib.sha256(b).hexdigest()
def require(value,message):
 if not value:raise SystemExit(message)
def main():
 ap=argparse.ArgumentParser(description=__doc__)
 ap.add_argument('--upstream',required=True,type=Path,help='Exact upstream v0.1.37 source root')
 ap.add_argument('--layer',required=True,type=Path,help='Stock or exact tested WorldGuard-patched layer directory')
 ap.add_argument('--javac',required=True,type=Path,help='Temurin JDK 27.0.1.1 javac')
 ap.add_argument('--out',required=True,type=Path,help='New output JAR (must not exist)')
 a=ap.parse_args();layer=a.layer.resolve();src=a.upstream.resolve()/'bukkit/src/org/openbukkit/registry/VTag.java'
 original=layer/'openbukkit.jar';dest=a.out.resolve();require(not dest.exists()and dest!=original,'Output must be a new local file')
 digest=sha(original.read_bytes());require(digest in BASE,'Unrecognized layer JAR; no edits performed')
 raw=src.read_bytes();require(sha(raw)==SOURCE,'Unrecognized upstream VTag source')
 libs=sorted((layer/'libraries').rglob('*.jar'));require(libs,'Missing layer libraries')
 cp=os.pathsep.join(map(str,[original,layer/'openbukkit-jvm.jar',*libs]))
 with tempfile.TemporaryDirectory(prefix='shalebloom-cp-build-')as tmp:
  root=Path(tmp);d1=root/'before';d2=root/'after';d1.mkdir();d2.mkdir()
  (d1/'VTag.java').write_bytes(raw);(d2/'VTag.java').write_bytes(raw)
  subprocess.check_call(['patch','--batch','--forward','--fuzz=0','-p1','-i',str(Path(__file__).with_name('coreprotect-tag-alias.patch').resolve())],cwd=d2)
  for d in [d1,d2]:subprocess.check_call([str(a.javac.resolve()),'--release','25','-cp',cp,'-d',str(d),str(d/'VTag.java')])
  before=(d1/ENTRY).read_bytes();after=(d2/ENTRY).read_bytes()
  require(sha(after)==PATCHED,'Patched class differs from tested bytecode')
  for d in [d1,d2]:require({p.relative_to(d).as_posix()for p in d.rglob('*.class')}=={ENTRY},'Unexpected compiled class')
  candidate=root/'candidate.jar'
  with zipfile.ZipFile(original)as z,zipfile.ZipFile(candidate,'x')as out:
   require(len(z.namelist())==len(set(z.namelist())),'Duplicate entries')
   require(not any(n.startswith('META-INF/')and n.endswith(('.SF','.RSA','.DSA','.EC'))for n in z.namelist()),'Signed input not supported')
   require(z.read(ENTRY)==before,'Original class is not bit-identical')
   for e in z.infolist():out.writestr(e,after if e.filename==ENTRY else z.read(e))
  with zipfile.ZipFile(original)as z,zipfile.ZipFile(candidate)as out:
   require(z.namelist()==out.namelist()and {n for n in z.namelist()if z.read(n)!=out.read(n)}=={ENTRY},'Unplanned change')
  require(sha(candidate.read_bytes())==BASE[digest],'Candidate differs from tested JAR')
  with dest.open('xb')as f:f.write(candidate.read_bytes())
 print('Verified exact one-class compatibility JAR:',dest,BASE[digest])
if __name__=='__main__':main()
