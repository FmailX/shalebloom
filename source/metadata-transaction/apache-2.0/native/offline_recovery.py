"""Private offline transactional Open Bukkit 0.1.37 Items1.3 installer; POSIX prototype."""
from pathlib import Path
import argparse, hashlib, json, os, re, shutil, stat, tempfile, tomllib, uuid, fcntl, functools

HOST_SHA='c310c883e9d4d197f564d6c81ae8f9ad69e20bf2e83f76c18e61b49c539df569'
HOST_SIZE=31161130
NAMES=('openbukkit.jar','openbukkit-jvm.jar','compat/openbukkit-compat-protocollib.jar')
TXN='.shalebloom-metadata767-txn'
MANAGED='.shalebloom-metadata767-managed'
MANAGED_BYTES=b'metadata767-v1\n'
ASSETS='.shalebloom-layer-assets'
LEGACY_LAYERS=(
 (2735525,'f0b77df22a1d7d61fa05a955e5d9312533308ddbb873abb478b1e0576ce7590e'),
 (2712939,'8fa9bb0ab100e6ae4f51a9bf3a1b8f32be1069bdd15229b761f7e0e7fa117390'),
 (2712472,'eaeb026c98c1c9ae2ee2280bca996cb51913d5b96cab3663fa3f91a3951308b1'),
 (2713022,'1a98bf5c71800f8a8c040aeee0ac3402e7560537883eb3d169441ed35b33fa88'))
LEGACY_JVM=(990323,'f27f5ea63aeeea48a015a14120c73d0724cfd0ed6aca584b41736e34ca929f67')
LEGACY_PL=(
 (157847,'17f4e95bd49a0cd64854fbb73b21d9d4d200709ff16131e1e159378831e80bda'),
 (156859,'fa0057c9ef7214601620e7fbb8a7291bb75132744bfeb341245ddb61c49001f9'),
 (157606,'01ee9c199d57f51264c3836528bbfffa621ea87af0fb7ac4571fd11ce0a5fabc'))
META_LAYERS=(
 ('openbukkit-stock-metadata767.jar',(2715640,'fa5ec15928cce51ec5b3a8da8ba3ccbd8b69edc9e55f03cb239d5b4505fe2905')),
 ('openbukkit-wg-metadata767.jar',(2716190,'6edc0279c2fb89ba6f17ba6823b52b1aa649807320f8be35ea70761f34e542de')),
 ('openbukkit-cp-metadata767.jar',(2715723,'6eecea7df7e7a059f1ecab12ef9ced0ab51b517855e63cea40f77941728f4540')),
 ('openbukkit-wg-cp-metadata767.jar',(2716273,'b0bbb9eb11b9bb820db7de8ad37f79e066d6e5f3ac5c54c77fd30f1387faebb9')))
META_JVM=('openbukkit-jvm-metadata767.jar',(975213,'4d7a69d6bb2551482a2ded36fa536300c7b3b4d055f2caba285f9877cbd32fe3'))
META_PL=('openbukkit-compat-protocollib-metadata767.jar',(167431,'55a06606c6de0dfdfca6dc25c9b8469de6fbd9e92bba28d8189542f40ec51781'))
PINNED_ASSETS=dict((*META_LAYERS,META_JVM,META_PL))
PLUGIN_MASK={(1163769,'48b136938b3cd4816a95887847ff28e56a06fb110103344bb574739c35f9e86c'):1,
 (1910077,'402075d0eca6c3748d67d5b580bc5faf78b1b5ba91446ac15ccc7c7225457a81'):2}
CACHE_NAMES={'jvm-classes.key','jvm-classes.key.pending','jvm-classes.jsa','jvm-classes.classlist','jvm-classes.failed','jvm-classes.args','nms-scan.txt','event-scan.txt'}
CACHE_LEGACY=re.compile(r'(WorldGuard|CoreProtect|QuickShop-Hikari|ProtocolLib)-[0-9a-f]{16}\Z',re.I)
class Refuse(RuntimeError):pass
class Interrupted(BaseException):pass  # tests simulate abrupt termination without rollback

def require(ok,msg):
 if not ok:raise Refuse(msg)
def exists(p):return os.path.lexists(p)
def dircheck(p):
 require(not p.is_symlink() and p.is_dir(),f'not real directory: {p}')
def filecheck(p):
 require(not p.is_symlink() and p.is_file(),f'not regular file: {p}')
def ident(p):
 filecheck(p)
 with p.open('rb') as f:return (os.fstat(f.fileno()).st_size,hashlib.file_digest(f,'sha256').hexdigest())
def pinned(p,expected):require(ident(p)==expected,f'identity mismatch: {p}')
def syncdir(p):
 fd=os.open(p,os.O_RDONLY|os.O_DIRECTORY)
 try:os.fsync(fd)
 finally:os.close(fd)
def copy_new(src,dst,expected,mode=0o600):
 pinned(src,expected)
 with src.open('rb') as inp,os.fdopen(os.open(dst,os.O_CREAT|os.O_EXCL|os.O_WRONLY,mode),'wb') as out:
  shutil.copyfileobj(inp,out);out.flush();os.fsync(out.fileno())
 pinned(dst,expected);syncdir(dst.parent)
def provision_one(src,dst,expected):
 # Atomic publication of verified offline file, never overwrite destination.
 if exists(dst):pinned(dst,expected);return
 tmp=dst.parent/('.shalebloom-provision-'+uuid.uuid4().hex)
 try:
  copy_new(src,tmp,expected)
  try:os.link(tmp,dst)
  except FileExistsError:pinned(dst,expected)
  syncdir(dst.parent);pinned(dst,expected)
 finally:
  if exists(tmp):tmp.unlink();syncdir(tmp.parent)

def replace_verified(src,dst,expected,allowed):
 # Destination mode retained. No unrecognized preimage mutation. Staged original/new copies survive.
 current=ident(dst);require(current in allowed,f'live changed: {dst}')
 if current==expected:return
 meta=dst.stat();mode=stat.S_IMODE(meta.st_mode); fd,name=tempfile.mkstemp(prefix='.shalebloom-metadata-swap-',dir=dst.parent); tmp=Path(name)
 try:
  with os.fdopen(fd,'wb') as out,src.open('rb') as inp:
   pinned(src,expected);shutil.copyfileobj(inp,out);out.flush();os.fchown(out.fileno(),meta.st_uid,meta.st_gid);os.fchmod(out.fileno(),mode);os.fsync(out.fileno())
  pinned(tmp,expected);require(ident(dst)==current,'live preimage changed before swap')
  os.replace(tmp,dst);syncdir(dst.parent);pinned(dst,expected)
 finally:
  if exists(tmp):tmp.unlink();syncdir(tmp.parent)
def layer_paths(plugins):
 dircheck(plugins);layer=plugins/'openbukkit';dircheck(layer);dircheck(layer/'compat');return layer

def exclusive(fn):
 @functools.wraps(fn)
 def wrapped(plugins,*args,**kwargs):
  layer=layer_paths(plugins);path=plugins/'.shalebloom-metadata767-lifecycle.lock'
  fd=os.open(path,os.O_CREAT|os.O_NOFOLLOW|os.O_RDWR,0o600)
  try:
   require(stat.S_ISREG(os.fstat(fd).st_mode),'unexpected lock type')
   try:fcntl.flock(fd,fcntl.LOCK_EX|fcntl.LOCK_NB)
   except BlockingIOError as e:raise Refuse('installer/lifecycle lock occupied') from e
   return fn(plugins,*args,**kwargs)
  finally:os.close(fd)
 return wrapped

def read_version(layer):
 p=layer/'plugin.toml';filecheck(p)
 require(tomllib.loads(p.read_text()).get('version')=='0.1.37','unsupported layer version')
def live_id(layer):return tuple(ident(layer/n) for n in NAMES)
def classify(ids):
 require(len(ids)==3,'bad set')
 layer,jvm,pl=ids
 if layer in LEGACY_LAYERS and jvm==LEGACY_JVM and pl in LEGACY_PL:return ('legacy',LEGACY_LAYERS.index(layer))
 ml=tuple(z[1] for z in META_LAYERS)
 if layer in ml and jvm==META_JVM[1] and pl==META_PL[1]:return ('metadata',ml.index(layer))
 raise Refuse('unrecognized/custom or mixed layer/JVM/ProtocolLib set')
def expected_set(mask):return (META_LAYERS[mask][1],META_JVM[1],META_PL[1])
def hostcheck(host):pinned(host,(HOST_SIZE,HOST_SHA))
def plugin_mask(plugins):
 mask=0
 for p in plugins.glob('*.jar'):
  filecheck(p)
  if p.stat().st_size in {n for n,_ in PLUGIN_MASK}:mask|=PLUGIN_MASK.get(ident(p),0)
 return mask

def assert_idle(plugins):
 # A native startup guard must call equivalent check BEFORE all repairs/discovery or JNI/JVM initialization.
 layer=layer_paths(plugins);require(not exists(layer/TXN),'unfinished metadata transaction; refuse plugin startup until recovered')
 return layer

def managed(plugins):
 marker=plugins/MANAGED
 if not exists(marker):return False
 filecheck(marker);require(marker.read_bytes()==MANAGED_BYTES,'invalid native managed receipt');return True

def set_managed(plugins,enabled):
 marker=plugins/MANAGED
 if enabled and not managed(plugins):
  tmp=plugins/('.shalebloom-metadata-receipt-'+uuid.uuid4().hex)
  try:
   with os.fdopen(os.open(tmp,os.O_CREAT|os.O_EXCL|os.O_WRONLY,0o600),'wb') as f:f.write(MANAGED_BYTES);f.flush();os.fsync(f.fileno())
   os.link(tmp,marker);syncdir(plugins)
  finally:
   if exists(tmp):tmp.unlink();syncdir(plugins)
 elif not enabled and managed(plugins):marker.unlink();syncdir(plugins)

def guard(plugins,host):
 layer=assert_idle(plugins);read_version(layer);kind,mask=classify(live_id(layer))
 if kind=='metadata':
  hostcheck(host);require(mask|plugin_mask(plugins)==mask,'metadata set needs WG/CP mask upgrade before startup')
 elif managed(plugins):raise Refuse('managed metadata receipt conflicts with legacy live set')
 return kind

@exclusive
def provision(plugins,source,source_licenses):
 """Offline exact assets only. Unknown existing file refused; no live writes. Idempotent."""
 layer=assert_idle(plugins);read_version(layer);dircheck(source);dircheck(source_licenses)
 for name,expected in PINNED_ASSETS.items():pinned(source/name,expected)
 pinned(source/'manifest.json',(4766,'8dbb79ef9f9d19dddea5e853ad45b8b02a9f0ff9f0b4e8eb401d0fa3bb73a1d1'))
 # The operator needs upstream source materials/license notices beside any binary distribution.
 for rel,expected in LICENSE_PINS.items():
  p=source_licenses/rel;dircheck(p.parent);pinned(p,expected)
 dest=plugins/ASSETS
 if exists(dest):dircheck(dest)
 else:dest.mkdir(mode=0o700);syncdir(plugins)
 deliver=[(source/name,dest/name,expected) for name,expected in PINNED_ASSETS.items()]
 deliver.append((source/'manifest.json',dest/'metadata767-manifest.json',(4766,'8dbb79ef9f9d19dddea5e853ad45b8b02a9f0ff9f0b4e8eb401d0fa3bb73a1d1')))
 deliver.extend((source_licenses/rel,dest/('metadata767-'+rel.replace('/','-')),expected) for rel,expected in LICENSE_PINS.items())
 for _,dst,expected in deliver:
  if exists(dst):pinned(dst,expected)
 for src,dst,expected in deliver:
  if not exists(dst):provision_one(src,dst,expected)
 return 'verified-six-assets'
LICENSE_PINS={
 'gpl-3.0/LICENSE':(35149,'3972dc9744f6499f0f9b2dbf76696f2ae7ad8af9b23dde66d6af86c9dfb36986'),
 'gpl-3.0/NOTICE':(2560,'5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db'),
 'apache-2.0/LICENSE':(11358,'cfc7749b96f63bd31c3c42b5c471bf756814053e847c10f3eb003417bc523d30'),
 'apache-2.0/SOULSHALE-NOTICE':(4323,'33fee8cb51f38a14a4ded195bbb7e3d21b034f5b226f9b94ab1a7d9b425cd70f'),
 'apache-2.0/OPENBUKKIT-NOTICE':(2560,'5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db'),
}

def cache_paths(layer):
 cache=layer/'cache'
 if not exists(cache):return []
 dircheck(cache);result=[]
 for name in sorted(CACHE_NAMES):
  p=cache/name
  if exists(p):filecheck(p);result.append((p,False))
 legacy=cache/'legacy-api'
 if exists(legacy):
  dircheck(legacy)
  for p in sorted(legacy.iterdir()):
   if CACHE_LEGACY.fullmatch(p.name):dircheck(p);result.append((p,True))
 return result

def clear_generated(layer):
 for p,isdir in cache_paths(layer):
  if isdir:shutil.rmtree(p)
  else:p.unlink()
  syncdir(p.parent)

def write_journal(txn,old,new):
 data={'schema':1,'old':[list(x) for x in old],'new':[list(x) for x in new]}
 tmp=txn/'journal.new';dst=txn/'journal.json'
 with tmp.open('x') as out:json.dump(data,out,sort_keys=True);out.flush();os.fsync(out.fileno())
 os.replace(tmp,dst);syncdir(txn)
def read_journal(txn):
 path=txn/'journal.json';filecheck(path);require(path.stat().st_size<2048,'oversized journal')
 data=json.loads(path.read_text());require(set(data)=={'schema','old','new'} and data['schema']==1,'bad journal schema')
 ident_list=lambda name:tuple(tuple(v) for v in data[name])
 old,new=ident_list('old'),ident_list('new');oldkind,oldmask=classify(old);newkind,newmask=classify(new)
 require(newkind=='metadata' and oldmask|newmask==newmask and new!=old,'invalid/nonmonotonic journal transition')
 return old,new

def validate_txn(layer,txn):
 dircheck(txn);old,new=read_journal(txn)
 for i in range(3):
  pinned(txn/f'old{i}',old[i]);pinned(txn/f'new{i}',new[i])
  require(ident(layer/NAMES[i]) in (old[i],new[i]),'unexpected live artifact during journal recovery')
 cache_paths(layer)  # all relevant paths validated BEFORE any mutation
 return old,new

def finalize(layer,txn):
 # Directory rename is commit visibility point. If crash before rename, recovery revalidates
 # immutable backups/stages. After rename all three artifacts are already verified and cache invalidated.
 done=layer/('.shalebloom-metadata767-completed-'+uuid.uuid4().hex)
 os.rename(txn,done);syncdir(layer)
 # Completed backup is deliberately retained; cannot be used to downgrade through this CLI.
 return done

def apply_txn(layer,txn,host,rollback=False,fault=None):
 hostcheck(host);old,new=validate_txn(layer,txn);target=old if rollback else new
 def inject(stage):
  if fault: fault(stage)
 clear_generated(layer);inject('after-cache-clear')
 for i,n in enumerate(NAMES):
  replace_verified(txn/f'{"old" if rollback else "new"}{i}',layer/n,target[i],(old[i],new[i]));inject(f'after-swap-{i}')
 require(live_id(layer)==target,'inconsistent final set');clear_generated(layer)
 set_managed(layer.parent,classify(target)[0]=='metadata');inject('before-finalize');done=finalize(layer,txn);inject('after-finalize')
 return ('rolled-back' if rollback else 'committed',done)

@exclusive
def install(plugins,host,*,auto_update,server_stopped, fault=None):
 require(server_stopped,'explicit stopped-server confirmation required');layer=assert_idle(plugins);read_version(layer)
 old=live_id(layer);kind,current=classify(old)
 require(kind=='metadata' or not managed(plugins),'managed metadata receipt conflicts with legacy live set')
 if not auto_update:return 'disabled'
 hostcheck(host);want=current|plugin_mask(plugins);new=expected_set(want)
 if old==new:return 'no-op'
 # Explicit migration to native Items1.3+767, never silently applied to arbitrary hosts.
 assets=plugins/ASSETS;dircheck(assets);chosen=(META_LAYERS[want],META_JVM,META_PL)
 for name,expected in chosen:pinned(assets/name,expected)
 cache_paths(layer)
 txn=layer/TXN
 txn.mkdir(mode=0o700);syncdir(layer)
 # All live files untouched until journal durable. Any staging interruption leaves marker; refuse startup.
 for i,n in enumerate(NAMES):
  copy_new(layer/n,txn/f'old{i}',old[i]);copy_new(assets/chosen[i][0],txn/f'new{i}',new[i]);
 if fault:fault('before-journal')
 write_journal(txn,old,new)
 if fault:fault('after-journal')
 return apply_txn(layer,txn,host,fault=fault)

@exclusive
def recover(plugins,host,*,server_stopped,rollback=False,discard_unprepared=False,fault=None):
 require(server_stopped,'explicit stopped-server confirmation required');layer=layer_paths(plugins);read_version(layer);hostcheck(host)
 txn=layer/TXN;dircheck(txn)
 if not exists(txn/'journal.json'):
  require(discard_unprepared and not rollback,'no durable journal; explicit discard-unprepared required')
  kind,_=classify(live_id(layer));require(kind=='metadata' or not managed(plugins),'managed receipt conflicts with legacy live set');return ('discarded-unprepared',finalize(layer,txn))
 require(not discard_unprepared,'durable journal cannot be discarded')
 return apply_txn(layer,txn,host,rollback=rollback,fault=fault)

def main():
 p=argparse.ArgumentParser(description=__doc__);p.add_argument('action',choices=['provision','install','recover','rollback','discard-unprepared','guard']);p.add_argument('--plugins',type=Path,required=True);p.add_argument('--host',type=Path);p.add_argument('--source',type=Path);p.add_argument('--source-licenses',type=Path);p.add_argument('--server-stopped',action='store_true');p.add_argument('--auto-update',action='store_true')
 a=p.parse_args();require(a.action=='guard' or a.server_stopped,'stop server and confirm before modifying anything')
 if a.action=='provision':result=provision(a.plugins,a.source,a.source_licenses)
 elif a.action=='install':
  config=a.plugins.parent/'soulshale.toml';filecheck(config)
  rules=tomllib.loads(config.read_text()).get('plugins',{}).get('openbukkit',{})
  # Explicit requested migration AND on-disk consent; unknown/missing is disabled.
  result=install(a.plugins,a.host,auto_update=a.auto_update and rules.get('auto-update') is True,server_stopped=a.server_stopped)
 elif a.action=='guard':result=guard(a.plugins,a.host)
 else:result=recover(a.plugins,a.host,server_stopped=a.server_stopped,rollback=a.action=='rollback',discard_unprepared=a.action=='discard-unprepared')
 print(result)
if __name__=='__main__':main()
