// Modified for the Shalebloom Minecraft Java Edition 1.21.1 port by Noxar (@FmailX), with AI assistance.
// Modified for Shalebloom's Minecraft Java Edition 1.21.1 port.
//! The licence files of the release archives, embedded: the server is also downloaded as a bare
//! binary, so `soulshale --license` prints them (`--third-party` the third-party licences) and
//! the start writes the missing ones into the server folder.

use std::path::Path;

const LICENSE: &str = include_str!("../../../LICENSE");
const NOTICE: &str = include_str!("../../../NOTICE");
/// The template `scripts/release/package.sh` fills for the archives.
const README: &str = include_str!("../../../scripts/release/README.txt");
/// The licences of the third-party code in the binary (see `build.rs`).
const THIRD_PARTY: &str = include_str!(concat!(env!("OUT_DIR"), "/THIRD-PARTY-LICENSES"));
/// Whether `THIRD_PARTY` is the list (release builds) or only a note.
const HAS_THIRD_PARTY: bool = !env!("SOULSHALE_THIRD_PARTY").is_empty();

/// `soulshale license`: LICENSE, then NOTICE; with `third_party` the third-party licences.
pub fn print(third_party: bool) {
    if third_party {
        print!("{THIRD_PARTY}");
    } else {
        println!(
            "{LICENSE}\n{NOTICE}\nThe licences of the third-party software in this program: soulshale license --third-party"
        );
    }
}

/// Writes LICENSE, NOTICE, THIRD-PARTY-LICENSES and README.txt into `dir` where they are missing; costs a few
/// `stat` calls once they exist. Failures only warn: the server runs without them.
pub fn write_missing(dir: &Path) {
    if !dir.is_dir() {
        return;
    }
    for (name, text) in [
        ("LICENSE", LICENSE.to_owned()),
        ("NOTICE", NOTICE.to_owned()),
        ("THIRD-PARTY-LICENSES", THIRD_PARTY.to_owned()),
        ("README.txt", readme()),
    ] {
        if name == "THIRD-PARTY-LICENSES" && !HAS_THIRD_PARTY {
            continue;
        }
        let path = dir.join(name);
        if path.exists() {
            continue;
        }
        let text = if cfg!(windows) {
            text.replace('\n', "\r\n")
        } else {
            text
        };
        if let Err(e) = std::fs::write(&path, text) {
            log::warn!("Cannot write {}: {e}", path.display());
        }
    }
}

/// The README.txt of this build's archive, as `scripts/release/package.sh` writes it: the
/// placeholders filled and only the notes of this operating system kept.
fn readme() -> String {
    if soulshale_data::version::PROTOCOL_VERSION == 767 {
        return "Shalebloom 0.2.1-beta | Minecraft Java Edition 1.21.1 | Linux / Windows x86-64\n\nDeveloped/ported by Noxar (@FmailX): https://github.com/FmailX/shalebloom\nBased on Soulshale 0.1.0-beta.33 by Hannes Thöne and contributors: https://soulshale.org\nUpstream: https://github.com/hthoene/soulshale\n\nJava 21+ launcher: java -jar server.jar nogui\nAccept the Minecraft EULA in eula.txt if you agree. First start downloads verified official inputs. Use an isolated copy of your world, not the only original. Type stop to shut down.\nCommands: /shalebloom help, /shalebloom version, /tps, /mspt, /plugins, /version. Legacy /soulshale commands, soulshale.toml, SOULSHALE_* variables and permission keys are retained for compatibility.\nOptional Bukkit/Paper plugins require Open Bukkit Layer and Java 25+; compatibility is partial. Cross-platform beta, not production-ready or a universal Paper replacement. Bedrock unsupported. No Fabric/NeoForge mod loader.\nLICENSE and NOTICE preserve upstream attribution. See ABOUT-SHALEBLOOM.md, RELEASE-SCOPE.txt and THIRD-PARTY-NOTICES.md inside the JAR. Unofficial, not approved by Mojang or Microsoft.\n".to_owned();
    }
    let (start, os) = if cfg!(windows) {
        ("soulshale.exe", "Windows:")
    } else if cfg!(target_os = "macos") {
        ("./soulshale", "macOS:")
    } else {
        ("./soulshale", "")
    };
    let text = README
        .replace("@VERSION@", env!("CARGO_PKG_VERSION"))
        .replace("@MC@", soulshale_data::version::VERSION_ID)
        .replace("@START@", start);
    let mut out = String::with_capacity(text.len());
    let mut skip = false;
    for line in text.lines() {
        if matches!(line, "Windows:" | "macOS:") && line != os {
            skip = true;
        }
        if !skip {
            out.push_str(line);
            out.push('\n');
        }
        if line.is_empty() {
            skip = false;
        }
    }
    out
}
