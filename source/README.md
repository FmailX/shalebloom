# Shalebloom native port source

**0.2.3-beta corresponding source:** [Download the verified source archive](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta-source.tar.gz) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/SHA256SUMS). Includes the exact 520-file native overlay against pinned Soulshale, build controls and target SHA-256 values, corresponding source and deterministic builders for the bundled GPL WorldGuard/CoreProtect repair and metadata components, and verified combined launcher delivery/warm-cache changes. Original notices and third-party rights preserved; historical launcher portions are not all source-byte verified. Official Minecraft assets are obtained locally, not distributed in this source archive.

**0.2.3-beta reconstruction note:** The archive contains all exact overlay files, but nine final changed files are stored in `native/native-overlay/` in addition to the prior `native/overlay/` tree. Before running `native/apply-native-overlay.py`, merge the former onto the latter in your extracted copy. This does not change the original release archive or its checksum. From the extracted source directory, run:

```sh
python3 -c "import shutil; shutil.copytree('native/native-overlay', 'native/overlay', dirs_exist_ok=True)"
```

Then use the reconstruction command in the archive README. The ledger verifies each exact postimage SHA-256; only the nine postimages need merging. The archive's target binary and corresponding component source hashes are unchanged.

**0.2.2-beta corresponding source:** [Download the verified source archive](https://github.com/FmailX/shalebloom/releases/download/v0.2.2-beta/Shalebloom-0.2.2-beta-source.tar.gz) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.2.2-beta/SHA256SUMS). Includes the exact 519-file native overlay against the pinned Soulshale source, reproducible overlay reconstruction, build controls, the complete corresponding bundled GPL compatibility source, and verified launcher modifications. Original upstream notices and third-party rights are preserved. Historical unchanged launcher portions are not all source-byte verified; no claim of fully reproducible entire JAR. The official Minecraft files are obtained directly from Mojang rather than included.

**Maintenance source update (26 Dec):** [Native protocol 767 policy and regression tests](native-767-maintenance/README.md). Verified source patch for a future build; 0.2.1-beta binary unchanged.

**Browsable Rust source (0.2.1-beta):** [28 selected native Rust files and checksum manifest](rust-0.2.1/README.md), reconstructed solely from the public patches and pinned upstream. This does not constitute a complete buildable workspace.

**0.2.1-beta:** [WorldEdit repair code and source provenance](worldedit-0.2.1/README.md). The separate GPL adapter and its corresponding source are linked from the release.

**0.2.0-beta update:** The original review patch below describes the 0.1.1-beta baseline. [Additional cross-platform source and provenance](windows-0.2.0/README.md) records the version, separate GNU Open Bukkit pin and launcher changes. The full separate Java bootstrap source has not yet been recovered; this is not a verified end-to-end reproducible JAR build.

Source terms: [SOURCE-TERMS.md](SOURCE-TERMS.md) applies only to original Shalebloom modifications for which Noxar holds rights. Upstream Apache-2.0 rights are unaffected. This is source-available for review, not a blanket open-source grant for all changes.

**Shalebloom 0.1.1-beta · Minecraft Java Edition 1.21.1 · Linux x86-64**

Shalebloom is an independent, AI-assisted port by Noxar (@FmailX), based on Soulshale 0.1.0-beta.33 by Hannes Thöne and contributors. [Upstream](https://github.com/hthoene/soulshale) · [Website](https://soulshale.org) · [Release](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta)

## Review the changes

The patch contains the native server port's changes to upstream, rather than a second unmodified copy of the upstream repository. There are 507 affected source/build files: 466 modified and 41 added. Each changed file includes a prominent modification notice. The upstream and release-source hashes are in source-manifest.tsv. The extra notice-only comment in each distributed file is independently recorded; removing that exact line at the documented offset restores the release's source ledger hash. The source patch was applied and every resulting file hash verified.

```sh
git clone https://github.com/hthoene/soulshale.git
cd soulshale
git checkout --detach f0914e99e1509e4eb594141b0d664f8052a58183
git apply --check /path/to/native-port.patch
git apply /path/to/native-port.patch
```

The released Linux native engine used a locked Rust dependency build with the release-fast profile and the 1.21.1 runtime compatibility path enabled. The JAR requires Java 21 or newer; optional Open Bukkit support requires Java 25 or newer. Minecraft's official files and generated local reports must be obtained and generated separately by the operator. They are not included here.

**Scope:** This is the native port source patch, including tracked changes to the upstream launcher source tree. Separate custom Java bootstrap source recovery is ongoing; this is not yet a complete source distribution or a proven end-to-end reproducible build of the released JAR. The release-specific binary SHA-256 is `7cdec418aac416a9356e4cef34f4ffc3c3eaeac72eb56b1c78582ed2adb6d919`.

No Mojang server JAR, mappings, game resource packs, generated cache, private credentials, test worlds, or compiled binaries are distributed in this source directory. The patch still contains technical compatibility code, identifiers and factual metadata; this origin review does not constitute a legal clearance or approval by Mojang/Microsoft.

## Credits and notices

Upstream is [Apache-2.0](LICENSE); [NOTICE](NOTICE) and [third-party notices](THIRD-PARTY-NOTICES.md) are preserved. The changes do not replace or restrict upstream license rights. Shalebloom is unofficial, not affiliated with Mojang or Microsoft.
