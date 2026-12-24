package dev.soulshale.launcher;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** Shalebloom compatibility change: prepare relative child-JVM paths on Windows.
 *  Native server logic remains unchanged. Based on Soulshale Apache-2.0 launcher. */
final class WindowsChildPaths {
    private WindowsChildPaths() {}
    static String relative(Path cwd, String value) {
        if (value.isEmpty()) return value;
        String suffix = "";
        if (value.endsWith("\\*") || value.endsWith("/*")) {
            suffix = File.separator + "*"; value = value.substring(0, value.length()-2);
        }
        try {
            Path p = Path.of(value);
            if (!p.isAbsolute()) return value + suffix;
            Path rel = cwd.relativize(p.normalize());
            String s = rel.toString();
            return (s.isEmpty() ? "." : s) + suffix;
        } catch (IllegalArgumentException ex) { return value + suffix; }
    }
    static Process start(ProcessBuilder pb) throws IOException {
        if (!System.getProperty("os.name").startsWith("Windows") || pb.directory()==null) return pb.start();
        List<String> a = new ArrayList<>(pb.command());
        if (a.isEmpty()) return pb.start();
        String exe=Path.of(a.get(0)).getFileName().toString();
        if (!exe.equalsIgnoreCase("java") && !exe.equalsIgnoreCase("java.exe")) return pb.start();
        Path cwd=pb.directory().toPath().toAbsolutePath().normalize();
        for(int i=1;i<a.size();i++) {
            String arg=a.get(i);
            if (arg.equals("-cp") || arg.equals("-classpath") || arg.equals("--class-path")) {
                if (++i>=a.size()) throw new IOException("Missing child JVM classpath");
                String[] parts=a.get(i).split(Pattern.quote(File.pathSeparator),-1);
                for(int j=0;j<parts.length;j++)parts[j]=relative(cwd,parts[j]);
                a.set(i,String.join(File.pathSeparator,parts));
            } else if (!arg.startsWith("-") && !arg.startsWith("@")) a.set(i,relative(cwd,arg));
        }
        pb.command(a);
        return pb.start();
    }
}
