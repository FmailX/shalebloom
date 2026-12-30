# Minecraft 1.21.1 — legacy hoe compatibility

**Source-only maintenance update. No new public JAR has been released.**

## English

- Fixed ordinary hoe interactions on protocol 767. Minecraft 1.21.1 does not provide the newer block-transformer component and registry; the legacy interaction now uses its own version-specific dispatch for the six original hoe tiers.
- Restores tilling of dirt, grass and dirt paths, conversion of coarse dirt to dirt, and rooted dirt conversion with a hanging-roots drop. The implementation retains the existing wear, block-update, sound and item-drop helpers. The modern transformer path is unchanged.
- The private corrected Linux build and original server passed 14 clean processes, 32 ordinary player connections, 35 paired hoe controls, and 1,170 actual packet samples verified with the original public codec (1,138 byte-identical). Three integrated targeted unit tests passed. Hydrated farmland, successful tool wear, rooted-dirt drops and pickups, wheat planting, harvest, replanting and restart persistence were verified in the measured scenarios. One candidate rooted-dirt pickup occurred later than its initial observation window but was confirmed by the captured pickup and saved inventory.
- This is a scoped Linux qualification, not a universal plugin, creative-mode, modern-version or gameplay guarantee. A dry-farmland persistence fixture was excluded because it can naturally revert. Same-source Windows build and actual Windows testing are pending. The published JAR remains unchanged.

## Русский

**Это обновление исходников. Новый публичный JAR не выпущен.**

- Исправлено обычное использование мотыг в протоколе 767. Minecraft 1.21.1 не содержит нового компонента и реестра преобразования блоков, поэтому для шести оригинальных видов мотыг добавлена отдельная совместимая обработка.
- Восстановлены вспашка земли, травяных блоков и дорожек, превращение каменистой земли в обычную и обработка корнистой земли с выпадением свисающих корней. Используются существующие механизмы износа, обновления блоков, звука и выпадения предметов. Обработка новых версий не изменена.
- Исправленная приватная Linux-сборка и оригинальный сервер прошли 14 чистых запусков, 32 обычных подключения, 35 парных игровых проверок мотыги и 1 170 реальных пакетов оригинальным публичным кодеком (1 138 байт-в-байт). Пройдены три встроенных целевых теста. Проверены увлажнённая пашня, износ инструмента, выпадение и подбор корней, посадка, сбор, повторная посадка пшеницы и сохранение после перезапуска. Один подбор корней на исправленной сборке произошёл позже начального окна наблюдения, но был подтверждён пакетом подбора и сохранённым инвентарём.
- Проверка относится к измеренным сценариям Linux, а не ко всем плагинам, творческому режиму, новым версиям или механикам. Проверка сохранения сухой пашни исключена, поскольку она может естественно превращаться обратно. Пересборка из тех же исходников и фактическая проверка Windows ещё предстоят. Публичный JAR не изменён.

## Українська

**Це оновлення вихідного коду. Новий публічний JAR не випущено.**

- Виправлено звичайне використання мотик у протоколі 767. Minecraft 1.21.1 не містить нового компонента та реєстру перетворення блоків, тому для шести оригінальних видів мотик додано окрему сумісну обробку.
- Відновлено обробку землі, трав'яних блоків і стежок, перетворення кам'янистої землі на звичайну та обробку коренистої землі з випадінням звисаючих коренів. Використано наявні механізми зносу, оновлення блоків, звуку та випадіння предметів. Обробку нових версій не змінено.
- Виправлена приватна Linux-збірка й оригінальний сервер пройшли 14 чистих запусків, 32 звичайні підключення, 35 парних ігрових перевірок мотики та 1 170 реальних пакетів оригінальним публічним кодеком (1 138 байт-у-байт). Пройдено три вбудовані цільові тести. Перевірено зволожену ріллю, знос інструмента, випадіння й підбирання коренів, посадку, збирання, повторну посадку пшениці та збереження після перезапуску. Одне підбирання коренів на виправленій збірці відбулося пізніше початкового вікна спостереження, але підтверджено пакетом підбирання та збереженим інвентарем.
- Перевірка стосується виміряних сценаріїв Linux, а не всіх плагінів, творчого режиму, нових версій чи механік. Перевірку збереження сухої ріллі виключено, оскільки вона може природно перетворитися назад. Перезбирання з тих самих вихідних кодів і фактична перевірка Windows ще попереду. Публічний JAR не змінено.

## Source and attribution

- [Exact native source patch](legacy-hoe-767.patch), SHA-256 `8ea93517077f6a3da964425a0609d4094c295b1126f37b2633603be8fd9300d2`. Apply at the engine root to the verified 4,547-path native source tree after [brewing maintenance](brewing-wire-767.md), whose tree-manifest SHA-256 is `0b1775582369b0f046462be3cea122a612cb00dc77bbfdefac23697f3f7e4135`. Expected 4,548-path post-tree-manifest SHA-256 `6193f031b49805453528fceecb35ed6046aa80df79020744098555dd63a96f90`. One existing file modified and one new file added; Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors. See [upstream Apache-2.0 license](../../LICENSE-SOULSHALE.txt), [notice](../../NOTICE-SOULSHALE.txt), [source terms](../SOURCE-TERMS.md). No Mojang executable, mappings, game data, test world, native binary or private JAR is distributed with this patch.
