// Modified for Shalebloom's Minecraft Java Edition 1.21.1 port.
// SPDX-License-Identifier: Apache-2.0
package dev.soulshale.launcher;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.lang.management.ManagementFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutionException;
import java.util.List;
import java.util.HexFormat;
import javax.net.ssl.HttpsURLConnection;

/** Fetches the pinned upstream inputs only when the corresponding local cache needs them. */
public final class BootstrapDownload {
    private static final String VERSION = "1.21.1";
    private static final Path KIND_REPORT = Path.of("cache/reports-767-v1/block-kinds.tsv");
    private record Pinned(String path, String object, String endpoint,
                          String sha256, long bytes, String label) {
        URI source() {
            return URI.create("https://piston-data.mojang.com/v1/objects/" + object + "/" + endpoint);
        }
    }

    private static final Pinned VANILLA = new Pinned(
            "server-59353fb40c36d304f2035d51e7d6e6baa98dc05c.jar",
            "59353fb40c36d304f2035d51e7d6e6baa98dc05c", "server.jar",
            "e3bc55693e93cda0188f2e60aea28113fc647c5e85a15fa3d1b347349231b4bb",
            51627615L, "official Minecraft " + VERSION + " server");
    private static final Pinned MAPPING = new Pinned(
            "server-03f8985492bda0afc0898465341eb0acef35f570.txt",
            "03f8985492bda0afc0898465341eb0acef35f570", "server.txt",
            "9d0b04bead421c8229aff14b534432bbc927bea642e7c8593d1276b8df8ba53f",
            7456063L, "official Minecraft " + VERSION + " server mappings");
    private BootstrapDownload() {}

    public static void main(String[] args) {
        try {
            if (Launcher.serverArguments(args).isEmpty()) {
                String platform = Platform.current(Contents.read());
                Path dir = Path.of("").toAbsolutePath();
                try { MetadataAssets767.prepare(dir, platform); }
                catch (IOException e) {
                    System.err.println("[Shalebloom jar] Metadata767 assets not staged: " + e.getMessage()
                            + "; existing files were not overwritten. Native startup will validate the required set.");
                }
                // Always let the existing launcher validate a pre-existing game JAR.
                ensureFromMojang(dir, VANILLA, false);
                if (Brewing767.cacheMissing(dir) || ItemFallback767.cacheMissing(dir)) {
                    // Verify the exact official input prior to running its local data extractor.
                    ensureFromMojang(dir, VANILLA, true);
                }
                SharedReportPrep767.prepare(dir);
                // An existing (including malformed) report is validated by FluidLaunch,
                // never silently redownloaded over or used without verification.
                if (Files.notExists(dir.resolve(KIND_REPORT), LinkOption.NOFOLLOW_LINKS)) {
                    ensureFromMojang(dir, MAPPING, true);
                }
                if (parallelCacheEnabled()) {
                    prepareInParallel(dir);
                    // Reuse the original launch chain after all original verifiers succeeded.
                    // It skips generation for a complete cache and still performs its checks.
                }
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            System.err.println("[Shalebloom jar] Minecraft " + VERSION + " setup stopped: " + e.getMessage());
            System.err.println("[Shalebloom jar] Check access to piston-data.mojang.com. Offline inputs are " +
                    "cache/vanilla/" + VANILLA.path() + " and, when needed, cache/vanilla/" + MAPPING.path() + ".");
            System.exit(1);
            return;
        }
        FluidLaunch.main(args);
    }

    private static boolean parallelCacheEnabled() {
        String mode = System.getProperty("shalebloom.cache.parallel");
        // Preserve the established opt-in, explicit off, malformed and unset modes.
        if (!"auto".equalsIgnoreCase(mode)) {
            if (!Boolean.parseBoolean(mode)
                    || Runtime.getRuntime().availableProcessors() < 4) {
                return false;
            }
            var os = ManagementFactory.getOperatingSystemMXBean();
            return os instanceof com.sun.management.OperatingSystemMXBean resources
                    && resources.getTotalMemorySize() >= 3L * 1024 * 1024 * 1024;
        }
        // Explicit new auto mode is conservative, not the default. Do not infer
        // real resource headroom if the OS counters or CPU reporting are uncertain.
        try {
            int processors = Runtime.getRuntime().availableProcessors();
            if (processors < 4) {
                System.out.println("[Shalebloom jar] Auto cache preparation: serial (fewer than four reported processors).");
                return false;
            }
            var os = ManagementFactory.getOperatingSystemMXBean();
            if (!(os instanceof com.sun.management.OperatingSystemMXBean resources)) {
                System.out.println("[Shalebloom jar] Auto cache preparation: serial (resource counters unavailable).");
                return false;
            }
            boolean reportingOverride = ManagementFactory.getRuntimeMXBean().getInputArguments().stream()
                    .anyMatch(arg -> arg.startsWith("-XX:ActiveProcessorCount=")
                            || arg.equals("-XX:-UseContainerSupport"));
            long totalBytes = resources.getTotalMemorySize();
            long freeBytes = resources.getFreeMemorySize();
            boolean enabled = autoResourceGate(processors, totalBytes, freeBytes, reportingOverride);
            System.out.printf(java.util.Locale.ROOT,
                    "[Shalebloom jar] Auto cache preparation: %s (%d reported processors, total %d MiB, free %d MiB%s).%n",
                    enabled ? "parallel" : "serial", processors, totalBytes / (1024 * 1024),
                    freeBytes / (1024 * 1024), reportingOverride ? ", reporting override" : "");
            return enabled;
        } catch (RuntimeException unavailable) {
            System.out.println("[Shalebloom jar] Auto cache preparation: serial (resource counters unavailable).");
            return false;
        }
    }

    // Package-private pure boundary for the private decision tests; no game/cache access.
    static boolean autoResourceGate(int processors, long totalBytes, long freeBytes,
                                    boolean reportingOverride) {
        long gib = 1024L * 1024 * 1024;
        return !reportingOverride && processors >= 4 && totalBytes >= 8 * gib
                && freeBytes >= 4 * gib && freeBytes <= totalBytes;
    }

    private static void prepareInParallel(Path dir) throws Exception {
        System.out.println("[Shalebloom jar] Preparing the verified cache (up to two local workers)...");
        // The three original preparers use distinct staging directories and published
        // report names, and each reads the same pinned upstream archive independently.
        List<Callable<Void>> jobs = List.of(
                () -> { Light767.prepare(dir); return null; },
                () -> { GeometryLaunch.prepare(dir); return null; },
                () -> { FluidLaunch.prepare(dir); return null; });
        try (var workers = Executors.newFixedThreadPool(2)) {
            for (var job : workers.invokeAll(jobs)) {
                try {
                    job.get();
                } catch (ExecutionException e) {
                    if (e.getCause() instanceof Exception cause) throw cause;
                    throw e;
                }
            }
        }
    }

    private static void ensureFromMojang(Path dir, Pinned input, boolean validateExisting) throws Exception {
        Path cache = dir.resolve("cache/vanilla");
        Path target = cache.resolve(input.path());
        if (!Files.notExists(target, LinkOption.NOFOLLOW_LINKS)) {
            if (validateExisting && !verified(target,input)) {
                throw new IOException("invalid local " + input.label() + "; move it aside before retrying: " + target);
            }
            return;
        }
        Files.createDirectories(cache);
        System.out.println("[Shalebloom jar] Downloading " + input.label() + " directly from Mojang...");
        Path staged = Files.createTempFile(cache, ".vanilla-", ".tmp");
        try {
            fetch(staged,input);
            try {
                Files.createLink(target, staged);
            } catch (FileAlreadyExistsException e) {
                if (!verified(target,input))
                    throw new IOException("another process placed an invalid cache file: " + target, e);
            }
            System.out.println("[Shalebloom jar] Verified " + input.label() + "; using the local cache.");
        } finally {
            Files.deleteIfExists(staged);
        }
    }

    private static void fetch(Path staged, Pinned input) throws Exception {
        HttpsURLConnection c = (HttpsURLConnection) input.source().toURL().openConnection();
        c.setInstanceFollowRedirects(false);
        c.setConnectTimeout(15_000);
        c.setReadTimeout(15_000);
        c.setRequestProperty("Accept-Encoding", "identity");
        c.setRequestProperty("User-Agent", "Shalebloom/1.21.1");
        long deadline = System.nanoTime() + Duration.ofMinutes(3).toNanos();
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        try {
            int code = c.getResponseCode();
            if (code != 200) throw new IOException("Mojang returned HTTP " + code);
            long contentLength = c.getContentLengthLong();
            if (contentLength >= 0 && contentLength != input.bytes()) throw new IOException("unexpected Mojang file size: " + contentLength);
            long total = 0;
            byte[] buf = new byte[65536];
            try (InputStream in = c.getInputStream(); OutputStream out = Files.newOutputStream(staged, StandardOpenOption.TRUNCATE_EXISTING)) {
                for (int n; (n = in.read(buf)) != -1;) {
                    if (System.nanoTime() - deadline >= 0) throw new IOException("download timed out");
                    total += n;
                    if (total > input.bytes()) throw new IOException("download exceeds the expected file size");
                    sha.update(buf, 0, n);
                    out.write(buf, 0, n);
                }
            }
            if (total != input.bytes() || !HexFormat.of().formatHex(sha.digest()).equals(input.sha256()))
                throw new IOException("download is incomplete or its SHA-256 does not match");
        } finally {
            c.disconnect();
        }
    }

    private static boolean verified(Path file, Pinned input) throws Exception {
        if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS) || Files.size(file) != input.bytes()) return false;
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] buf = new byte[65536];
            long total = 0;
            for (int n; (n = in.read(buf)) != -1;) {
                total += n;
                if (total > input.bytes()) return false;
                sha.update(buf, 0, n);
            }
            return total == input.bytes() && HexFormat.of().formatHex(sha.digest()).equals(input.sha256());
        }
    }
}
