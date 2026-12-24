# Changelog

[English](CHANGELOG.md) · [Русский](CHANGELOG.ru.md) · [Українська](CHANGELOG.uk.md)

Verified changes by public version. Beta releases are experimental; see the [release notes](https://github.com/FmailX/shalebloom/releases) for limitations and downloads.

## [0.1.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) — 24 December 2026

- **Fixed:** repetitive entity-tracking overload messages now appear as a first warning and minute-level summaries, with a recovery notice after sustained normal tracking.
- **Improved:** repeated server catch-up warnings are grouped while preserving real delay counts and peak values.
- **Changed:** semantic beta versioning in the JAR, console and version commands.
- **Known limitations:** reduced logging does not eliminate overload itself. Linux x86-64 only; partial Java plugin compatibility.

## [0.1.0-beta.2](https://github.com/FmailX/shalebloom/releases/tag/v0.1.0-beta.2) — 24 December 2026

- **Fixed:** client disconnect triggered by the `/enchant` command when encoding legacy enchantment item data.
- **Changed:** valid hidden enchantment tooltips are preserved; world format is unchanged.

## [0.1.0-beta.1](https://github.com/FmailX/shalebloom/releases/tag/v0.1.0-beta.1) — 24 December 2026

- **Added:** first public Linux beta for Minecraft Java Edition 1.21.1, packaged as a Java JAR launcher for the native Rust engine.
- **Added:** verified local download/cache preparation, selected gameplay and world-save checks, optional partial Bukkit compatibility.
