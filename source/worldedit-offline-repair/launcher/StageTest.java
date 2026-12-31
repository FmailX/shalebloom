package dev.soulshale.launcher;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import java.util.jar.*;
public class StageTest {
 static final String NAME="Shalebloom-WorldEdit-compat-7.3.8-7.3.9.jar";
 static final String ASSET="soulshale/worldedit-repair137/"+NAME;
 static Path root, plugin, adapter, valid, corrupt, missing, wrongSize, extra;
 static void check(boolean b,String label) {if(!b)throw new AssertionError(label);System.out.println("PASS "+label);}
 static byte[] read(Path p)throws Exception{return Files.readAllBytes(p);}
 static Path world(String n,boolean with)throws Exception{
  Path p=Files.createDirectories(root.resolve(n).resolve("plugins"));
  if(with)Files.copy(plugin,p.resolve("worldedit.jar")); return p.getParent();
 }
 static Path dest(Path p){return p.resolve("plugins/.shalebloom-layer-assets").resolve(NAME);}
 static Path conventional(Path p){return p.resolve("plugins/.cache").resolve(NAME);}
 static void run(Path p,String platform,Path src)throws Exception{MetadataAssets767.prepare(p,platform,src);}
 static void zip(Path p,byte[] data,boolean more)throws Exception{
  try(var out=new JarOutputStream(Files.newOutputStream(p))){
   if(data!=null){out.putNextEntry(new JarEntry(ASSET));out.write(data);out.closeEntry();}
   if(more){out.putNextEntry(new JarEntry("soulshale/worldedit-repair137/unexpected"));out.write(1);out.closeEntry();}
  }
 }
 public static void main(String[] a)throws Exception {
  root=Files.createDirectories(Path.of(a[0]));plugin=Path.of(a[1]);adapter=Path.of(a[2]);
  byte[] exact=read(adapter),other=exact.clone();other[0]^=1;
  valid=root.resolve("valid.jar");corrupt=root.resolve("corrupt.jar");missing=root.resolve("missing.jar");wrongSize=root.resolve("wrongSize.jar");extra=root.resolve("extra.jar");
  zip(valid,exact,false);zip(corrupt,other,false);zip(missing,null,false);zip(wrongSize,Arrays.copyOf(exact,exact.length-1),false);zip(extra,exact,true);
  Path p=world("supported739",true);run(p,"linux-x86_64",valid);
  check(Arrays.equals(exact,read(dest(p)))&&!Files.exists(conventional(p)),"official 7.3.9 staged exact bytes only in separate cache");
  var time=Files.getLastModifiedTime(dest(p));run(p,"linux-x86_64",valid);
  check(time.equals(Files.getLastModifiedTime(dest(p)))&&Arrays.equals(exact,read(dest(p))),"matching asset preserved");
  p=world("existingConventional",true);Files.createDirectories(conventional(p).getParent());Files.write(conventional(p),other);run(p,"linux-x86_64",valid);
  check(Arrays.equals(other,read(conventional(p)))&&Arrays.equals(exact,read(dest(p))),"conventional cache left unchanged by Java");
  p=world("unsupportedPlatform",true);run(p,"unsupported",valid);check(!Files.exists(dest(p)),"unsupported platform skipped");
  p=world("missingPlugins",false);Path bare=root.resolve("bare");Files.createDirectory(bare);run(bare,"linux-x86_64",valid);check(!Files.exists(bare.resolve("plugins")),"missing plugins not created");
  p=world("noPlugin",false);run(p,"linux-x86_64",valid);check(!Files.exists(dest(p)),"no plugin skipped");
  p=world("unrelated",false);Files.write(p.resolve("plugins/unrelated.jar"),new byte[]{1,2,3});run(p,"linux-x86_64",valid);check(!Files.exists(dest(p)),"other plugin skipped");
  p=world("unsupportedSize",true);Files.write(p.resolve("plugins/worldedit.jar"),new byte[]{1});run(p,"linux-x86_64",valid);check(!Files.exists(dest(p)),"wrong plugin size skipped");
  p=world("conflict",true);Files.createDirectories(dest(p).getParent());Files.write(dest(p),other);run(p,"linux-x86_64",valid);check(Arrays.equals(other,read(dest(p))),"unknown staged cache preserved");
  for(Path resource:List.of(corrupt,missing,wrongSize,extra)){
   p=world(resource.getFileName().toString()+"world",true);run(p,"linux-x86_64",resource);check(!Files.exists(dest(p)),"reject "+resource.getFileName());
  }
 }
}
