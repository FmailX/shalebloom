import java.lang.classfile.*;
import java.lang.classfile.instruction.InvokeInstruction;
import java.lang.constant.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class PatchPaths {
    public static void main(String[] args) throws Exception {
        Path input=Path.of(args[0]), output=Path.of(args[1]);
        Files.createDirectories(output);
        Map<String,Integer> expected=Map.of("Light767",1,"GeometryLaunch",4,"FluidLaunch",1,"Brewing767",1,"ItemFallback767",1,"SharedReportPrep767",1);
        ClassFile cf=ClassFile.of();
        try(ZipFile zip=new ZipFile(input.toFile())) {
            for(var e:expected.entrySet()) {
                var name="dev/soulshale/launcher/"+e.getKey()+".class";
                byte[] original=zip.getInputStream(zip.getEntry(name)).readAllBytes();
                int[] count={0};
                byte[] patched=cf.transformClass(cf.parse(original),ClassTransform.transformingMethodBodies((b,element)->{
                    if(element instanceof InvokeInstruction ins &&
                       ins.opcode()==Opcode.INVOKEVIRTUAL &&
                       ins.owner().asInternalName().equals("java/lang/ProcessBuilder") &&
                       ins.name().stringValue().equals("start") &&
                       ins.type().stringValue().equals("()Ljava/lang/Process;")) {
                        count[0]++;
                        b.invokestatic(ClassDesc.of("dev.soulshale.launcher.WindowsChildPaths"),"start",
                            MethodTypeDesc.of(ClassDesc.of("java.lang.Process"),ClassDesc.of("java.lang.ProcessBuilder")));
                    } else b.with(element);
                }));
                if (count[0]!=e.getValue()) throw new IllegalStateException(name+" unexpected count "+count[0]);
                Path file=output.resolve(name);Files.createDirectories(file.getParent());Files.write(file,patched);
                System.out.println(name+" "+count[0]+" calls");
            }
        }
    }
}
