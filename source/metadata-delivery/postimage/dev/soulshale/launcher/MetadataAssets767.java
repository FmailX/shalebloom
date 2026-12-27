// Shalebloom downstream launcher asset staging.
// SPDX-License-Identifier: Apache-2.0
package dev.soulshale.launcher;

import java.io.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;

/** Stages immutable, verified, bundled assets; native code alone controls live activation. */
final class MetadataAssets767 {
    private static final String PREFIX = "soulshale/metadata767/";
    static final String CACHE = ".shalebloom-layer-assets";
    record Pin(String name, long size, String sha) {}
    static final Pin QUICKSHOP = new Pin("QuickShop-Hikari", 4713949,
        "329fac34099df29fd970c429e1574bdd8242a595a68082e379724440bfb1f52a");
    static final List<Pin> PINS = List.of(
        new Pin("openbukkit-stock-metadata767.jar",2715640,"fa5ec15928cce51ec5b3a8da8ba3ccbd8b69edc9e55f03cb239d5b4505fe2905"),
        new Pin("openbukkit-wg-metadata767.jar",2716190,"6edc0279c2fb89ba6f17ba6823b52b1aa649807320f8be35ea70761f34e542de"),
        new Pin("openbukkit-cp-metadata767.jar",2715723,"6eecea7df7e7a059f1ecab12ef9ced0ab51b517855e63cea40f77941728f4540"),
        new Pin("openbukkit-wg-cp-metadata767.jar",2716273,"b0bbb9eb11b9bb820db7de8ad37f79e066d6e5f3ac5c54c77fd30f1387faebb9"),
        new Pin("openbukkit-jvm-metadata767.jar",975213,"4d7a69d6bb2551482a2ded36fa536300c7b3b4d055f2caba285f9877cbd32fe3"),
        new Pin("openbukkit-compat-protocollib-metadata767.jar",167431,"55a06606c6de0dfdfca6dc25c9b8469de6fbd9e92bba28d8189542f40ec51781"),
        new Pin("metadata767-manifest.json",4766,"8dbb79ef9f9d19dddea5e853ad45b8b02a9f0ff9f0b4e8eb401d0fa3bb73a1d1"),
        new Pin("metadata767-gpl-3.0-LICENSE",35149,"3972dc9744f6499f0f9b2dbf76696f2ae7ad8af9b23dde66d6af86c9dfb36986"),
        new Pin("metadata767-gpl-3.0-NOTICE",2560,"5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db"),
        new Pin("metadata767-apache-2.0-LICENSE",11358,"cfc7749b96f63bd31c3c42b5c471bf756814053e847c10f3eb003417bc523d30"),
        new Pin("metadata767-apache-2.0-SOULSHALE-NOTICE",4323,"33fee8cb51f38a14a4ded195bbb7e3d21b034f5b226f9b94ab1a7d9b425cd70f"),
        new Pin("metadata767-apache-2.0-OPENBUKKIT-NOTICE",2560,"5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db")
    );
    private MetadataAssets767() {}
    static void prepare(Path dir, String platform) throws IOException {
        if (!"linux-x86_64".equals(platform)) return;
        try {
            prepare(dir, platform, Path.of(MetadataAssets767.class.getProtectionDomain().getCodeSource().getLocation().toURI()));
        } catch (java.net.URISyntaxException | RuntimeException e) {
            throw new IOException("cannot locate bundled resource archive", e);
        }
    }
    static void prepare(Path dir, String platform, Path sourceJar) throws IOException {
        if (!"linux-x86_64".equals(platform)) return;
        Path plugins = dir.resolve("plugins");
        if (Files.notExists(plugins, LinkOption.NOFOLLOW_LINKS)) return;
        requireDir(plugins);
        if (!needed(plugins)) return;
        Path cache = plugins.resolve(CACHE);
        if (Files.notExists(cache, LinkOption.NOFOLLOW_LINKS)) {
            try { Files.createDirectory(cache); } catch (FileAlreadyExistsException ignored) {}
        }
        requireDir(cache);
        if (!Files.isRegularFile(sourceJar, LinkOption.NOFOLLOW_LINKS))
            throw new IOException("bundled resource archive is not a regular file");
        Map<String,Pin> expected = new HashMap<>();
        for (Pin pin : PINS) expected.put(PREFIX + pin.name, pin);
        Map<Pin,Path> staged = new LinkedHashMap<>();
        try (JarFile jar = new JarFile(sourceJar.toFile(), false)) {
            Set<String> seen = new HashSet<>();
            for (var entries=jar.entries(); entries.hasMoreElements();) {
                JarEntry e=entries.nextElement();
                if (!e.getName().startsWith(PREFIX)) continue;
                if (e.getName().equals(PREFIX) && e.isDirectory()) continue;
                Pin p=expected.get(e.getName());
                if (p==null || e.isDirectory() || !seen.add(e.getName()) || e.getSize()!=p.size)
                    throw new IOException("invalid bundled metadata entry: " + e.getName());
            }
            if (seen.size()!=PINS.size()) throw new IOException("incomplete bundled metadata entries");
            // Refuse unknown cache contents at any fixed destination before publishing anything.
            for (Pin p:PINS) {
                Path target=cache.resolve(p.name);
                if (!Files.notExists(target, LinkOption.NOFOLLOW_LINKS) && !matches(target,p))
                    throw new IOException("unrecognized cache file: "+p.name);
            }
            // Validate every missing resource before publishing any file.
            for (Pin p:PINS) {
                Path target=cache.resolve(p.name);
                if (matches(target,p)) continue;
                Path tmp=Files.createTempFile(cache,".metadata767-", ".tmp");
                staged.put(p,tmp);
                try (InputStream in=jar.getInputStream(jar.getJarEntry(PREFIX+p.name));
                     FileChannel out=FileChannel.open(tmp,StandardOpenOption.WRITE,LinkOption.NOFOLLOW_LINKS)) {
                    if (!checked(in,Channels.newOutputStream(out),p)) throw new IOException("resource hash/length mismatch: "+p.name);
                    out.force(true);
                }
            }
            for (var e:staged.entrySet()) {
                requireDir(plugins); requireDir(cache);
                Path dest=cache.resolve(e.getKey().name);
                try { Files.createLink(dest,e.getValue()); }
                catch (FileAlreadyExistsException ex) {
                    if (!matches(dest,e.getKey())) throw new IOException("concurrent unknown cache file: "+dest,ex);
                } catch (UnsupportedOperationException ex) { throw new IOException("filesystem lacks safe no-overwrite publication",ex); }
            }
            if (!staged.isEmpty())
                System.out.println("[Shalebloom jar] Staged verified Metadata767 compatibility assets locally ("+staged.size()+" files).");
        } finally {
            for (Path tmp:staged.values()) Files.deleteIfExists(tmp);
        }
    }
    private static boolean needed(Path plugins) throws IOException {
        Path receipt=plugins.resolve(".shalebloom-metadata767-managed");
        if (Files.isRegularFile(receipt,LinkOption.NOFOLLOW_LINKS) && Files.size(receipt)==15) {
            try (InputStream in=read(receipt)) {
                if (Arrays.equals(in.readNBytes(16),"metadata767-v1\n".getBytes(java.nio.charset.StandardCharsets.US_ASCII))) return true;
            }
        }
        try (DirectoryStream<Path> entries=Files.newDirectoryStream(plugins)) {
            for (Path path:entries) if (path.getFileName().toString().endsWith(".jar") && matches(path,QUICKSHOP)) return true;
        }
        return false;
    }
    private static void requireDir(Path path) throws IOException {
        if (!Files.isDirectory(path,LinkOption.NOFOLLOW_LINKS)) throw new IOException("not a real directory: "+path);
    }
    private static InputStream read(Path path) throws IOException {
        return Channels.newInputStream(Files.newByteChannel(path,Set.of(StandardOpenOption.READ,LinkOption.NOFOLLOW_LINKS)));
    }
    static boolean matches(Path path,Pin p) throws IOException {
        if (!Files.isRegularFile(path,LinkOption.NOFOLLOW_LINKS) || Files.size(path)!=p.size) return false;
        try (InputStream in=read(path)) { return checked(in,null,p); }
    }
    private static boolean checked(InputStream in,OutputStream out,Pin p) throws IOException {
        MessageDigest sha;
        try { sha=MessageDigest.getInstance("SHA-256"); }
        catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
        long count=0; byte[] buffer=new byte[65536]; int n;
        while ((n=in.read(buffer))!=-1) {
            count+=n;
            if (count>p.size) return false;
            sha.update(buffer,0,n);
            if (out!=null) out.write(buffer,0,n);
        }
        return count==p.size && HexFormat.of().formatHex(sha.digest()).equals(p.sha);
    }
}
