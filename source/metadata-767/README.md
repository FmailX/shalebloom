# Shalebloom: 1.21.1 item metadata and QuickShop compatibility (source update)

 [English](README.md) | [Русский](README.ru.md) | [Українська](README.uk.md)

**Scope:** Minecraft Java Edition 1.21.1, protocol 767, Open Bukkit Layer 0.1.37. Verified private Linux candidate; this is source only, not a server release. See [attribution and licenses](GPL-APACHE-ATTRIBUTION.md).

- Native `soulshale.items` ABI 1.2 → 1.3 adds a checked native item wire encoder and prefix decoder, preserving prior ABI offsets. Native 767 metadata uses serializer 7; untouched wire bytes remain intact, including explicit trailing empty container slots. Unsupported new metadata serializers fail closed; opaque existing metadata is read-only.
- Exact QuickShop-Hikari 6.3.0.6 SHA-pinned in-memory compatibility transform for one display call and actual ProtocolLib facade packet codecs. Original plugin JAR is unchanged; no generic fake NMS reflection.
- Actual Linux tests: 7/7 exact metadata round-trips, six direct exact item vectors plus one documented empty-slot canonicalization, 10/10 malformed inputs rejected; two TCP viewers, virtual spawn and named display, chunk unload/destroy and return/reconnect, no phantom pickup; two purchases and two sales across clean restarts, final chest 10, buyer inventory 0, balances 100/100. All 36 common unedited remote chunk packet bodies matched the prior public stock capture byte-for-byte; no MAP_CHUNK, UNLOAD_CHUNK or display serialization errors in completed runs.

**Limitations:** narrow tested plugin version/configuration only (virtual item via ProtocolLib facade, named item on/off); no claim of general ProtocolLib/NMS or PacketEvents compatibility, other QuickShop versions, text-display mode, or arbitrary Paper/Spigot plugins. Existing EssentialsX fallback/provider warnings and one undelivered plugin event remain. Windows and transactional deployment of all three Java layer artifacts are not validated; no replacement public JAR is included. This source update is not a recommendation to manually change a live server.

## Source and build

- [Apache-2.0 native/ABI sources, generated binding and adapter](apache-2.0/)
- [GPL-3.0-only Java compatibility sources, local reproducible builder and tested artifact hashes](gpl-3.0/java/)
- [Build instructions](BUILD.md)

The exact private Linux candidate and artifact hashes are recorded in `TESTED-SCOPE.json`; no binaries are distributed here.
