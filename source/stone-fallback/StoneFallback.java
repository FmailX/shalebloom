/*
 * Shalebloom optional experimental external ViaBackwards mapping generator.
 * GPL dependencies are not modified or redistributed. Only locally installed
 * pinned artifacts are read. Generated compatibility tables stay local.
 * Original Shalebloom source: see ../SOURCE-TERMS.md; applicable third-party terms remain unchanged.
 */
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.nbt.tag.CompoundTag;
import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;

public final class StoneFallback {
    record Hop(String from, String to, String block, int state, int expected, int sourceSize, int targetSize) {}
    // Fixed reviewed single-state full cubes; copper retains native weathering.
    static final List<Hop> HOPS = List.of(
        new Hop("1.20.3", "1.20.2", "tuff_bricks", 21904, 21081, 26644, 24276),
        new Hop("1.20.3", "1.20.2", "polished_tuff", 21492, 21081, 26644, 24276),
        new Hop("1.20.3", "1.20.2", "chiseled_tuff", 21903, 6541, 26644, 24276),
        new Hop("1.20.3", "1.20.2", "chiseled_tuff_bricks", 22315, 21081, 26644, 24276),
        new Hop("1.19.4", "1.19.3", "cherry_planks", 20, 19, 23725, 23232),
        new Hop("1.19.3", "1.19", "bamboo_planks", 22, 17, 23232, 21448),
        new Hop("1.19.3", "1.19", "bamboo_mosaic", 23, 17, 23232, 21448),
        new Hop("1.19", "1.18", "mud_bricks", 4873, 1485, 21448, 20342),
        new Hop("1.19", "1.18", "packed_mud", 4872, 1485, 21448, 20342),
        new Hop("1.17", "1.16.2", "tuff", 17714, 14, 20342, 17112),
        new Hop("1.17", "1.16.2", "copper_block", 17817, 1429, 20342, 17112),
        new Hop("1.17", "1.16.2", "raw_copper_block", 20338, 1428, 20342, 17112),
        new Hop("1.17", "1.16.2", "raw_iron_block", 20337, 1428, 20342, 17112),
        new Hop("1.17", "1.16.2", "raw_gold_block", 20339, 1427, 20342, 17112),
        new Hop("1.17", "1.16.2", "deepslate_bricks", 19919, 15847, 20342, 17112),
        new Hop("1.17", "1.16.2", "deepslate_tiles", 19508, 15847, 20342, 17112),
        new Hop("1.17", "1.16.2", "polished_deepslate", 19097, 16258, 20342, 17112),
        new Hop("1.17", "1.16.2", "cobbled_deepslate", 18686, 16258, 20342, 17112),
        new Hop("1.17", "1.16.2", "calcite", 17715, 5, 20342, 17112),
        new Hop("1.17", "1.16.2", "smooth_basalt", 20336, 4002, 20342, 17112),
        new Hop("1.17", "1.16.2", "cracked_deepslate_tiles", 20332, 15847, 20342, 17112),
        new Hop("1.17", "1.16.2", "cracked_deepslate_bricks", 20331, 15847, 20342, 17112),
        new Hop("1.17", "1.16.2", "chiseled_deepslate", 20330, 15847, 20342, 17112),
        new Hop("1.16", "1.15", "netherite_block", 15826, 1433, 17104, 11337),
        new Hop("1.16", "1.15", "blackstone", 15839, 4999, 17104, 11337),
        new Hop("1.16", "1.15", "polished_blackstone", 16250, 8719, 17104, 11337),
        new Hop("1.16", "1.15", "polished_blackstone_bricks", 16251, 8719, 17104, 11337),
        new Hop("1.16", "1.15", "cracked_polished_blackstone_bricks", 16252, 8719, 17104, 11337)
    );
    static final Map<String,String> SHA = Map.of(
        "ViaVersion-5.13.2.jar","89272f936bc2248a0329a35962f1d8ef56ce0fb4f1bab203ecb6145502f4dc00",
        "ViaBackwards-5.13.2.jar","5fa205c1fc9d2c87553bae9ef6f97a1519f4c17c71b5438ae58a46ac0e600dc0",
        "velocity-3.5.1-615.jar","b4e3164df5377346854dc6cb9e6a78022b1946ff69e89676313f5f6f1c6f0fb3"
    );
    static void require(boolean value,String reason) {
        if(!value) throw new IllegalStateException(reason);
    }
    static String sha(Path p) throws Exception {
        MessageDigest d=MessageDigest.getInstance("SHA-256");
        try(InputStream f=Files.newInputStream(p)){byte[] b=new byte[65536];int n;while((n=f.read(b))!=-1)d.update(b,0,n);}
        return HexFormat.of().formatHex(d.digest());
    }
    static void validateClasspath() throws Exception {
        Set<String> checked=new HashSet<>();
        for(String x:System.getProperty("java.class.path").split(java.util.regex.Pattern.quote(File.pathSeparator))){
            Path p=Path.of(x).toAbsolutePath().normalize();
            String name=p.getFileName().toString();
            if(SHA.containsKey(name)){
                require(checked.add(name),"Duplicate pinned artifact "+name);
                require(Files.isRegularFile(p)&&sha(p).equals(SHA.get(name)),"SHA-256 mismatch: "+name);
            } else require(Files.isDirectory(p),"Unexpected classpath artifact "+name);
        }
        require(checked.equals(SHA.keySet()),"Exactly the three pinned official JARs are required");
        // Verify that the classes themselves came from the pinned artifacts.
        require(Path.of(MappingDataLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getFileName().toString().equals("ViaVersion-5.13.2.jar"),"Unexpected ViaVersion class origin");
        require(Path.of(com.viaversion.viabackwards.api.data.BackwardsMappingDataLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getFileName().toString().equals("ViaBackwards-5.13.2.jar"),"Unexpected ViaBackwards class origin");
    }
    static void zigzag(ByteArrayOutputStream out,int v){
        int n=(v<<1)^(v>>31);
        while((n&~127)!=0){out.write((n&127)|128);n>>>=7;}out.write(n);
    }
    static void header(DataOutputStream out,int t,String name)throws IOException{out.writeByte(t);out.writeUTF(name);}
    static void integer(DataOutputStream out,String n,int val)throws IOException{header(out,3,n);out.writeInt(val);}
    static byte[] encode(Mappings m,Set<Integer> states)throws IOException{
        ByteArrayOutputStream data=new ByteArrayOutputStream();int last=0;
        for(int i=0;i<m.size();i++){int v=states.contains(i)?1:m.getNewId(i);zigzag(data,v-last);last=v;}
        ByteArrayOutputStream root=new ByteArrayOutputStream();
        try(DataOutputStream out=new DataOutputStream(root)){
            header(out,10,"");integer(out,"version",2);header(out,10,"blockstates");
            header(out,1,"id");out.writeByte(0);integer(out,"size",m.size());integer(out,"mappedSize",m.mappedSize());
            header(out,7,"val");out.writeInt(data.size());data.writeTo(out);out.writeByte(0);out.writeByte(0);
        }
        return root.toByteArray();
    }
    record Generated(String file,byte[] bytes) {}
    public static void main(String[] args)throws Exception{
        if(args.length!=1)throw new IllegalArgumentException("Usage: java -cp <pinned jars> StoneFallback.java <new-empty-output-directory>");
        validateClasspath();
        Path dir=Path.of(args[0]).toAbsolutePath().normalize();
        if(Files.exists(dir,LinkOption.NOFOLLOW_LINKS)) require(Files.isDirectory(dir,LinkOption.NOFOLLOW_LINKS),"Output must be a real directory");
        else Files.createDirectories(dir);
        try(var entries=Files.list(dir)){require(entries.findAny().isEmpty(),"Output directory must be empty; never overwrite existing mappings");}
        MappingDataLoader a=new MappingDataLoader(com.viaversion.viabackwards.api.data.BackwardsMappingDataLoader.class,"assets/viabackwards/data/");
        MappingDataLoader v=new MappingDataLoader(MappingDataLoader.class,"assets/viaversion/data/");
        MappingDataLoader.loadGlobalIdentifiers();
        List<Generated> generated=new ArrayList<>();
        Map<String,List<Hop>> grouped=new LinkedHashMap<>();
        Set<String> names=new HashSet<>();
        for(Hop h:HOPS){
            require(names.add(h.block),"Duplicate reviewed block "+h.block);
            grouped.computeIfAbsent("mappings-"+h.from+"to"+h.to+".nbt",k->new ArrayList<>()).add(h);
        }
        int totalChanges=0;
        for(var group:grouped.entrySet()){
            String filename=group.getKey();
            Hop first=group.getValue().get(0);
            var from=v.identifiersFromGlobalIds(v.loadNBT("identifiers-"+first.from+".nbt"),"blocks");
            var to=v.identifiersFromGlobalIds(v.loadNBT("identifiers-"+first.to+".nbt"),"blocks");
            require(from.contains("stone")&&to.contains("stone"),"Stone unavailable: "+filename);
            CompoundTag original=a.loadNBT(filename);
            Mappings m=a.loadMappings(original,"blockstates");
            Set<Integer> states=new HashSet<>();
            for(Hop h:group.getValue()){
                require(from.contains(h.block)&&!to.contains(h.block),"Block availability precondition: "+h.block);
                require(m.size()==h.sourceSize&&m.mappedSize()==h.targetSize&&m.getNewId(h.state)==h.expected&&m.getNewId(1)==1&&h.expected!=1,"Mapping preimage changed: "+h.block);
                require(states.add(h.state),"Duplicate reviewed state: "+h.state);
            }
            byte[] bytes=encode(m,states);
            CompoundTag parsed=MappingDataLoader.MAPPINGS_READER.read(new ByteArrayInputStream(bytes));
            require(parsed.keySet().equals(Set.of("version","blockstates")),"Unexpected non-blockstate mapping");
            Mappings candidate=a.loadMappings(parsed,"blockstates");
            require(candidate.size()==m.size()&&candidate.mappedSize()==m.mappedSize(),"Wrong table size");
            int changes=0;
            for(int i=0;i<m.size();i++){
                if(candidate.getNewId(i)!=m.getNewId(i)){
                    require(states.contains(i)&&candidate.getNewId(i)==1,"Unexpected changed state "+i);changes++;
                }
            }
            require(changes==states.size(),"Incorrect changed state count");
            totalChanges+=changes;
            generated.add(new Generated(filename,bytes));
            for(Hop h:group.getValue())System.out.printf(Locale.ROOT,"%s %s -> %s: state %d %d -> 1%n",h.block,h.from,h.to,h.state,h.expected);
            System.out.printf(Locale.ROOT,"%s: %d reviewed states changed; %d other states unchanged; items untouched%n",filename,changes,m.size()-changes);
        }
        require(totalChanges==HOPS.size(),"Incorrect total changed state count");
        for(Generated g:generated){Path dest=dir.resolve(g.file);Files.write(dest,g.bytes,StandardOpenOption.CREATE_NEW);System.out.println(g.file+" SHA-256 "+sha(dest));}
        System.out.println("Generated "+generated.size()+" local overrides for "+totalChanges+" reviewed blocks. No JAR, item mapping, or server world changed.");
    }
}
