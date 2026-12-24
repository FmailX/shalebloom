# Shalebloom 0.1.0-beta.1 · third-party notices for the Linux Beta JAR

**0.2.0-beta cross-platform update:** the original Linux notice below is preserved as historical attribution; the universal JAR includes separate Linux and Windows native dependency inventories under `soulshale/linux-x86_64/THIRD-PARTY-LICENSES` and `soulshale/windows-x86_64/THIRD-PARTY-LICENSES`, launcher inventory, original LICENSE and NOTICE, and separate Shalebloom terms. The optional [Open Bukkit Layer GNU runtime](https://github.com/FmailX/shalebloom/releases/download/v0.2.0-beta/openbukkit-0.1.37-x86_64-pc-windows-gnu.tar.gz) retains its upstream notices and licenses; [corresponding source](https://github.com/FmailX/shalebloom/releases/download/v0.2.0-beta/openbukkit-0.1.37-x86_64-pc-windows-gnu-source.tar.gz). The adapter is not bundled into the Shalebloom engine JAR.

- **Soulshale**, by Hannes Thöne and contributors, is the upstream project:
  [GitHub](https://github.com/hthoene/soulshale) · [website](https://soulshale.org) ·
  [pinned source revision](https://github.com/hthoene/soulshale/tree/f0914e99e1509e4eb594141b0d664f8052a58183).
  The upstream Apache 2.0 text and original attribution notice are preserved verbatim
  in [LICENSE](LICENSE) and [NOTICE](NOTICE). NOTICE describes the upstream project;
  it is not a manifest of what this package ships.
- **Java launcher:** [THIRD-PARTY-LICENSES](THIRD-PARTY-LICENSES) includes the
  notice and 0BSD license for XZ for Java 1.12. This is separate from the Linux inventory.
- **Linux x86-64 native engine:** [native dependency inventory](soulshale/linux-x86_64/THIRD-PARTY-LICENSES).
  The inventory includes host/build-tool entries; that does not mean each entry
  ships in or is loaded by the native binary.
- **Shalebloom changes:** [change summary](SHARED-SOURCE-MODIFICATIONS.txt) and
  [Rust source comparison](SHALEBLOOM-RUST-SOURCE-CHANGES.tsv).
  [Separate Shalebloom terms](LICENSE-SHALEBLOOM.md) apply only to material the
  applicable Shalebloom rightsholders control and do not restrict third-party rights.

## English

The official Minecraft 1.21.1 server JAR and mappings are not bundled. The
launcher obtains the pinned files directly from Mojang when needed and
prepares local reports. Compiled compatibility metadata includes protocol
IDs, registry names, and identifiers used for world migration. The upstream
license applies only to its own scope; technical provenance review is not
legal advice. Shalebloom is not an official Minecraft product and is not
approved by or associated with Mojang or Microsoft.
[Minecraft EULA](https://www.minecraft.net/en-us/eula) ·
[Minecraft Usage Guidelines](https://www.minecraft.net/en-us/usage-guidelines).

## Русский

Официальные JAR и таблица имён Minecraft не вложены. При необходимости
загрузчик получает их напрямую от Mojang и готовит отчёты локально. Ядро
содержит данные для совместимости: ID протокола, имена реестров и
идентификаторы для переноса миров. Лицензия Soulshale действует в пределах
своей применимости. Shalebloom не является официальным продуктом Minecraft,
не одобрен и не связан с Mojang или Microsoft.

## Українська

Офіційні JAR і таблицю імен Minecraft не вкладено. За потреби завантажувач
отримує їх безпосередньо від Mojang і готує звіти локально. Ядро містить
дані для сумісності: ID протоколу, назви реєстрів та ідентифікатори для
перенесення світів. Ліцензія Soulshale діє в межах своєї застосовності.
Shalebloom не є офіційним продуктом Minecraft, не схвалений і не пов'язаний
з Mojang або Microsoft.
