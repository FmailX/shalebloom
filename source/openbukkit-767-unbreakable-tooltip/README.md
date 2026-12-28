# Open Bukkit Layer — Minecraft 1.21.1 unbreakable metadata correction

**Source-only compatibility patch, 28 December 2026. Not an installable release.**

This Shalebloom compatibility change (Noxar / FmailX project, 2026-12-28) modifies the GPL-3.0-only portion of [Open Bukkit Layer](https://github.com/hthoene/open-bukkit-layer) by Hannes Thöne and contributors. The original [LICENSE](LICENSE) and [NOTICE](NOTICE) are retained verbatim. This directory's patch is distributed under GPL-3.0-only; the separate Shalebloom source/distribution terms do not limit those GPL rights. No Mojang material, compiled plugin, or JAR is included.

- Upstream 0.1.37 pinned commit: [908eccc93a1038eac5b2c934c60fb86fbabc9eea](https://github.com/hthoene/open-bukkit-layer/tree/908eccc93a1038eac5b2c934c60fb86fbabc9eea)
- Original source: [`bukkit/src/org/openbukkit/VItemMeta.java`](https://github.com/hthoene/open-bukkit-layer/blob/908eccc93a1038eac5b2c934c60fb86fbabc9eea/bukkit/src/org/openbukkit/VItemMeta.java).
- Modification: [unbreakable767.patch](unbreakable767.patch). Apply to that exact upstream source checkout, not to an installed JAR. Preimage SHA-256 `1d555361d55c9530438c5f56c0b12b45648fd78bb6f0ea7b38d126399a2fbfbb`; postimage `22c80ec208c83eb917a3d3c5c1dd322091176e05b2edbcff13f2797b318e0049`; patch `3a3c41c16d02cf9609db55a8dd54ee10b65b8052ac469e9f001465d36d6d7b92`.

The Minecraft 1.21.1-specific unbreakable record is preserved through copy, cloning, metadata map serialization and ordinary inventory persistence. Explicitly clearing unbreakable still clears the retained record. Other versions keep their existing behavior.

**Verified scope:** eight isolated clean Linux processes using exact 0.2.3-beta and a private 0.2.4-beta build, stock vs temporary locally compiled one-class test overlay, fresh and restart joins. 112 item observations, four real slot update packets and eight independently decoded saved player inventories. The tested sword retained explicit `show_in_tooltip=0`, damage, model component, count and removed component marker. Not a complete layer rebuild, not a general item or ProtocolLib compatibility fix, not an AuthMe qualification, and not a Windows or modern-version qualification. The public Shalebloom JAR and Open Bukkit Layer release are unchanged.

## Русский

**Исправление только в исходном коде.** На Minecraft 1.21.1 сохраняется явно заданное свойство подсказки неразрушимого предмета при копировании, сериализации и сохранении инвентаря. Подтверждено восемью корректными Linux-запусками, 112 проверками свойств, четырьмя реальными пакетами обновления слота и восемью независимыми проверками сохранённых инвентарей. Проверка не охватывает все компоненты, AuthMe, Windows или современные версии. Публичный JAR не заменён. Патч относится к GPL-3.0-only части Open Bukkit Layer, авторство и исходная лицензия сохранены.

## Українська

**Виправлення лише у вихідному коді.** На Minecraft 1.21.1 зберігається явно задана властивість підказки незруйновного предмета під час копіювання, серіалізації та збереження інвентарю. Підтверджено вісьмома коректними Linux-запусками, 112 перевірками властивостей, чотирма реальними пакетами оновлення слота й вісьмома незалежними перевірками збережених інвентарів. Перевірка не охоплює всі компоненти, AuthMe, Windows чи сучасні версії. Публічний JAR не замінено. Патч належить до GPL-3.0-only частини Open Bukkit Layer, авторство й початкова ліцензія збережені.
