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
    private static final String LEGACY_PREFIX = "soulshale/layer-repair137/";
    static final Pin QUICKSHOP = new Pin("QuickShop-Hikari", 4713949,
        "329fac34099df29fd970c429e1574bdd8242a595a68082e379724440bfb1f52a");
    static final Pin WORLDGUARD = new Pin("WorldGuard",1163769,
        "48b136938b3cd4816a95887847ff28e56a06fb110103344bb574739c35f9e86c");
    static final Pin COREPROTECT = new Pin("CoreProtect",1910077,
        "402075d0eca6c3748d67d5b580bc5faf78b1b5ba91446ac15ccc7c7225457a81");
    // All three variants are needed for future union of an existing repaired mask and a new plugin.
    // These are the exact old installer pins; a cache is not activation.
    static final List<Pin> LEGACY_PINS = List.of(
        new Pin("Shalebloom-OpenBukkit-0.1.37-CoreProtect.jar",2712472,"eaeb026c98c1c9ae2ee2280bca996cb51913d5b96cab3663fa3f91a3951308b1"),
        new Pin("Shalebloom-OpenBukkit-0.1.37-WorldGuard-CoreProtect.jar",2713022,"1a98bf5c71800f8a8c040aeee0ac3402e7560537883eb3d169441ed35b33fa88"),
        new Pin("Shalebloom-OpenBukkit-0.1.37-WorldGuard.jar",2712939,"8fa9bb0ab100e6ae4f51a9bf3a1b8f32be1069bdd15229b761f7e0e7fa117390"),
        new Pin("layer-repair137-apache-2.0-LICENSE",11358,"cfc7749b96f63bd31c3c42b5c471bf756814053e847c10f3eb003417bc523d30"),
        new Pin("layer-repair137-apache-2.0-OPENBUKKIT-NOTICE",2560,"5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db"),
        new Pin("layer-repair137-apache-2.0-SOULSHALE-NOTICE",4323,"33fee8cb51f38a14a4ded195bbb7e3d21b034f5b226f9b94ab1a7d9b425cd70f"),
        new Pin("layer-repair137-gpl-3.0-LICENSE",35149,"3972dc9744f6499f0f9b2dbf76696f2ae7ad8af9b23dde66d6af86c9dfb36986"),
        new Pin("layer-repair137-gpl-3.0-NOTICE",2560,"5341c60d409d9ef2c88814f3c7d7becf7e540b9f970df0b16efe95af7054b2db")
    );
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
    private static final String WE_PREFIX = "soulshale/worldedit-repair137/";
    private static final Pin WE38 = new Pin("WorldEdit-7.3.8",5926715,"b11e40546987c1c9c5f8af216bba89a265a5ffac8dccd92273f61ebb86040556");
    private static final Pin WE39 = new Pin("WorldEdit-7.3.9",6108176,"75df26f120ff424e62cba3a6e41b3b4e496251d5613b3c55c5f35b96bd8fd57c");
    private static final Pin WE_ADAPTER = new Pin("Shalebloom-WorldEdit-compat-7.3.8-7.3.9.jar",15508,"69a202c0fe682a7aed99cb2759ac4957560a2e33adf4154111543042b41ca249");
    private MetadataAssets767() {}
    private static boolean supportedPlatform(String platform) {
        return "linux-x86_64".equals(platform) || "windows-x86_64".equals(platform);
    }
    static void prepare(Path dir, String platform) throws IOException {
        if (!supportedPlatform(platform)) return;
        try {
            prepare(dir, platform, Path.of(MetadataAssets767.class.getProtectionDomain().getCodeSource().getLocation().toURI()));
        } catch (java.net.URISyntaxException | RuntimeException e) {
            throw new IOException("cannot locate bundled resource archive", e);
        }
    }
    static void prepare(Path dir, String platform, Path sourceJar) throws IOException {
        if (!supportedPlatform(platform)) return;
        Path plugins = dir.resolve("plugins");
        if (Files.notExists(plugins, LinkOption.NOFOLLOW_LINKS)) return;
        requireDir(plugins);
        // Stage only a separate optional asset. Native code reads it solely after its
        // existing auto-update/auto-setup, exact plugin, layer version and stock adapter gates.
        try { stageWorldEdit(plugins, sourceJar); }
        catch (IOException e) {
            System.err.println("[Shalebloom jar] WorldEdit offline asset not staged: " + e.getMessage());
        }
        // Preserve the managed/QuickShop three-file transaction as the first choice.
        // On standalone WorldGuard/CoreProtect the unchanged native legacy selector is authoritative.
        int need = needed(plugins);
        if (need == 0) return;
        boolean metadata = need == 1;
        String prefix = metadata ? PREFIX : LEGACY_PREFIX;
        String label = metadata ? "Metadata767" : "Open Bukkit 0.1.37 legacy repair";
        List<Pin> pins = metadata ? PINS : LEGACY_PINS;
        Path cache = plugins.resolve(CACHE);
        if (Files.notExists(cache, LinkOption.NOFOLLOW_LINKS)) {
            try { Files.createDirectory(cache); } catch (FileAlreadyExistsException ignored) {}
        }
        requireDir(cache);
        if (!Files.isRegularFile(sourceJar, LinkOption.NOFOLLOW_LINKS))
            throw new IOException("bundled resource archive is not a regular file");
        Map<String,Pin> expected = new HashMap<>();
        for (Pin pin : pins) expected.put(prefix + pin.name, pin);
        Map<Pin,Path> staged = new LinkedHashMap<>();
        try (JarFile jar = new JarFile(sourceJar.toFile(), false)) {
            Set<String> seen = new HashSet<>();
            for (var entries=jar.entries(); entries.hasMoreElements();) {
                JarEntry e=entries.nextElement();
                if (!e.getName().startsWith(prefix)) continue;
                if (e.getName().equals(prefix) && e.isDirectory()) continue;
                Pin p=expected.get(e.getName());
                if (p==null || e.isDirectory() || !seen.add(e.getName()) || e.getSize()!=p.size)
                    throw new IOException(("invalid bundled " + label + " entry: ") + e.getName());
            }
            if (seen.size()!=pins.size()) throw new IOException("incomplete bundled " + label + " entries");
            // Refuse unknown cache contents at every fixed destination before publishing anything.
            boolean complete = true;
            for (Pin p:pins) {
                Path target=cache.resolve(p.name);
                if (Files.notExists(target, LinkOption.NOFOLLOW_LINKS)) {
                    complete = false;
                } else if (!matches(target,p)) {
                    throw new IOException("unrecognized cache file: "+p.name);
                }
            }
            // Complete selected group has already passed source inventory and every length/SHA-256 check.
            // No publication is needed: do not reopen/hash the same 8 or 12 files a second time.
            // Partial installations still use every original validation and publication guard below.
            if (complete) return;
            // Validate every missing resource before publishing any file.
            for (Pin p:pins) {
                Path target=cache.resolve(p.name);
                if (matches(target,p)) continue;
                Path tmp=Files.createTempFile(cache,metadata ? ".metadata767-" : ".legacy-repair137-", ".tmp");
                staged.put(p,tmp);
                try (InputStream in=jar.getInputStream(jar.getJarEntry(prefix+p.name));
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
                System.out.println("[Shalebloom jar] Staged verified " + label + " compatibility assets locally ("+staged.size()+" files).");
        } finally {
            for (Path tmp:staged.values()) Files.deleteIfExists(tmp);
        }
    }
    private static void stageWorldEdit(Path plugins, Path sourceJar) throws IOException {
        boolean needed = false;
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(plugins)) {
            for (Path path : entries) {
                if (!path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")) continue;
                if (matches(path, WE38) || matches(path, WE39)) { needed = true; break; }
            }
        }
        if (!needed) return;
        // Never create a conventional installer cache entry here: that could alter
        // auto-setup=false semantics. Native may decide to consume this separate asset.
        Path cache = plugins.resolve(CACHE);
        Path dest = cache.resolve(WE_ADAPTER.name);
        if (!Files.isRegularFile(sourceJar, LinkOption.NOFOLLOW_LINKS))
            throw new IOException("bundled resource archive is not a regular file");
        try (JarFile jar = new JarFile(sourceJar.toFile(), false)) {
            JarEntry asset = null;
            for (var entries=jar.entries(); entries.hasMoreElements();) {
                JarEntry e=entries.nextElement();
                if (!e.getName().startsWith(WE_PREFIX)) continue;
                if (e.getName().equals(WE_PREFIX) && e.isDirectory()) continue;
                if (asset != null || !e.getName().equals(WE_PREFIX+WE_ADAPTER.name)
                        || e.isDirectory() || e.getSize()!=WE_ADAPTER.size)
                    throw new IOException("invalid WorldEdit asset inventory");
                asset = e;
            }
            if (asset == null) throw new IOException("missing WorldEdit resource");
            if (Files.notExists(cache, LinkOption.NOFOLLOW_LINKS)) {
                try { Files.createDirectory(cache); } catch (FileAlreadyExistsException ignored) {}
            }
            requireDir(cache);
            if (!Files.notExists(dest, LinkOption.NOFOLLOW_LINKS)) {
                if (!matches(dest, WE_ADAPTER)) throw new IOException("unrecognized WorldEdit asset cache entry");
                return;
            }
            Path tmp = Files.createTempFile(cache, ".worldedit-repair137-", ".tmp");
            try {
                try (InputStream in=jar.getInputStream(asset);
                     FileChannel out=FileChannel.open(tmp,StandardOpenOption.WRITE,LinkOption.NOFOLLOW_LINKS)) {
                    if (!checked(in,Channels.newOutputStream(out),WE_ADAPTER))
                        throw new IOException("WorldEdit resource hash/length mismatch");
                    out.force(true);
                }
                requireDir(plugins); requireDir(cache);
                try { Files.createLink(dest,tmp); }
                catch (FileAlreadyExistsException e) {
                    if (!matches(dest,WE_ADAPTER)) throw new IOException("concurrent unknown WorldEdit asset",e);
                } catch (UnsupportedOperationException e) {
                    throw new IOException("filesystem lacks safe no-overwrite publication",e);
                }
            } finally { Files.deleteIfExists(tmp); }
        }
    }

    // 0 = no known plugin, 1 = existing metadata route, 2 = standalone legacy route.
    // One listing, cheap exact-length checks before hashing pinned candidates.
    private static int needed(Path plugins) throws IOException {
        Path receipt=plugins.resolve(".shalebloom-metadata767-managed");
        if (Files.isRegularFile(receipt,LinkOption.NOFOLLOW_LINKS) && Files.size(receipt)==15) {
            try (InputStream in=read(receipt)) {
                if (Arrays.equals(in.readNBytes(16),"metadata767-v1\n".getBytes(java.nio.charset.StandardCharsets.US_ASCII))) return 1;
            }
        }
        boolean legacy = false;
        try (DirectoryStream<Path> entries=Files.newDirectoryStream(plugins)) {
            for (Path path:entries) {
                if (!path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")) continue;
                if (matches(path,QUICKSHOP)) return 1;
                if (!legacy && (matches(path,WORLDGUARD) || matches(path,COREPROTECT))) legacy=true;
            }
        }
        return legacy ? 2 : 0;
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
