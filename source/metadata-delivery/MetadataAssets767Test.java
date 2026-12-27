package dev.soulshale.launcher;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.*;
import java.io.*;
public final class MetadataAssets767Test {
 static final String P="soulshale/metadata767/", L="linux-x86_64";
 static Path jar, qs, root;
 static int pass;
 static Path dir(String n,boolean plugin)throws Exception{
    Path p=Files.createDirectory(root.resolve(n)); Path plugins=Files.createDirectory(p.resolve("plugins"));
    if(plugin)Files.copy(qs,plugins.resolve("renamed.jar"));
    return p;
 }
 static Path cache(Path d){return d.resolve("plugins").resolve(MetadataAssets767.CACHE);}
 static void ok(boolean b,String n){if(!b)throw new AssertionError(n);System.out.println("PASS "+(++pass)+" "+n);}
 static void refuse(Path d,Path j,String n)throws Exception{
    try{MetadataAssets767.prepare(d,L,j);throw new AssertionError("accepted "+n);}
    catch(IOException e){ok(true,n+" ["+e.getMessage()+"]");}
 }
 static void all(Path d)throws Exception{
    for(var p:MetadataAssets767.PINS)if(!MetadataAssets767.matches(cache(d).resolve(p.name()),p))throw new AssertionError(p.name());
 }
 static long count(Path d)throws Exception{if(!Files.exists(cache(d)))return 0;try(var s=Files.list(cache(d))){return s.count();}}
 static Path variant(String n,String mode)throws Exception{
    Path out=root.resolve(n+".jar");
    try(ZipFile in=new ZipFile(jar.toFile());ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(out))){
      int c=0;
      for(var p:MetadataAssets767.PINS){
        if(c++==0 && mode.equals("missing"))continue;
        z.putNextEntry(new ZipEntry(P+p.name()));
        byte[] b=in.getInputStream(in.getEntry(P+p.name())).readAllBytes();
        if(c==1 && mode.equals("badsha"))b[0]^=1;
        if(c==1 && mode.equals("oversize"))b=Arrays.copyOf(b,b.length+1);
        z.write(b);z.closeEntry();
      }
      if(mode.equals("traversal")){z.putNextEntry(new ZipEntry(P+"../evil.jar"));z.write(1);z.closeEntry();}
    }
    return out;
 }
 public static void main(String[] args)throws Exception{
    jar=Path.of(args[0]);qs=Path.of(args[1]);root=Files.createTempDirectory("metadata-delivery-test-");
    try {
      Path vanilla=dir("vanilla",false);
      MetadataAssets767.prepare(vanilla,L,jar);ok(count(vanilla)==0,"no plugin skips");
      Path windows=dir("windows",true); MetadataAssets767.prepare(windows,"windows-x86_64",jar);ok(count(windows)==0,"Windows compatibility staging disabled");
      Path wrong=dir("wrong",false);Files.write(wrong.resolve("plugins/fake.jar"),new byte[4713949]);MetadataAssets767.prepare(wrong,L,jar);ok(count(wrong)==0,"same-size wrong plugin skipped");
      Path symplugin=dir("symplugin",false);Files.createSymbolicLink(symplugin.resolve("plugins/sym.jar"),qs);MetadataAssets767.prepare(symplugin,L,jar);ok(count(symplugin)==0,"symlink plugin skipped");
      Path good=dir("good",true);MetadataAssets767.prepare(good,L,jar);all(good);ok(count(good)==12,"exact renamed plugin provisions 12 entries");
      var first=MetadataAssets767.PINS.getFirst();Path firstPath=cache(good).resolve(first.name());var m=Files.getLastModifiedTime(firstPath);
      MetadataAssets767.prepare(good,L,jar);all(good);ok(m.equals(Files.getLastModifiedTime(firstPath)),"warm cache no overwrite");
      Files.delete(firstPath);MetadataAssets767.prepare(good,L,jar);all(good);ok(count(good)==12,"partial cache resumes");
      Path receipt=dir("receipt",false);Files.writeString(receipt.resolve("plugins/.shalebloom-metadata767-managed"),"metadata767-v1\n");MetadataAssets767.prepare(receipt,L,jar);all(receipt);ok(count(receipt)==12,"managed receipt triggers without QuickShop");
      Path bad=dir("bad",true);Files.createDirectory(cache(bad));Files.writeString(cache(bad).resolve(first.name()),"custom");
      refuse(bad,jar,"unknown destination refusal");ok(count(bad)==1 && Files.readString(cache(bad).resolve(first.name())).equals("custom"),"no partial publication or overwrite");
      Path symlink=dir("symlink",true);Files.createSymbolicLink(cache(symlink),cache(good));refuse(symlink,jar,"symlink cache refusal");
      Path symdest=dir("symdest",true);Files.createDirectory(cache(symdest));Files.createSymbolicLink(cache(symdest).resolve(first.name()),firstPath);refuse(symdest,jar,"symlink destination refusal");
      for(String mode:List.of("missing","badsha","oversize","traversal")){
         Path d=dir(mode,true);refuse(d,variant(mode,mode),mode+" archive refusal");ok(count(d)==0,mode+" leaves no staged payloads");
      }
      Path duplicate=dir("duplicate",true);refuse(duplicate,Path.of(args[2]),"duplicate resource refusal");ok(count(duplicate)==0,"duplicate leaves no staged payloads");
      Path concurrent=dir("concurrent",true);
      try(var ex=Executors.newFixedThreadPool(2)){var a=ex.submit(()->{MetadataAssets767.prepare(concurrent,L,jar);return null;});var b=ex.submit(()->{MetadataAssets767.prepare(concurrent,L,jar);return null;});a.get();b.get();}
      all(concurrent);ok(count(concurrent)==12,"concurrent publication exact and no overwrite");
    }finally{try(var s=Files.walk(root)){for(Path p:s.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}}
 }
}
