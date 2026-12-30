# Minecraft 1.21.1 — legacy axe and shovel compatibility

**Source-only maintenance update. No new public JAR has been released.**

## English

- Restored ordinary axe stripping and shovel path creation in protocol 767 through a dedicated 1.21.1 dispatch. All six original tool tiers are covered in the measured scenarios. It preserves the named axis on supported log, wood, stem and hyphae states and handles the measured bamboo forms. The shovel converts the six measured soil types to dirt paths in the supported open-face cases.
- Existing use-on checks, durability and sound helpers, the legacy hoe path, and the modern transformer remain unchanged. The patch addresses the measured ordinary interactions; copper scraping/wax removal, extinguishing campfires, covered-top axe use, and other unmeasured behaviors are not qualified here.
- The corrected private Linux build passed locked offline Cargo check and release-fast compilation, seven supplemental integrated tests and three existing hoe tests. Four clean candidate processes and ten TCP767 player connections reproduced 63/63 previously measured official Vanilla 1.21.1 controls (51 positive, 12 negative), including target states, tool wear, sounds and restart persistence. The original public codec accepted 699/699 actual samples, 689 byte-identical; ten differing re-encodings were login packets. Both sets of 30 local reports were verified.
- The reference comparison used the earlier recorded actual original-server observations, not a fresh stock run. Full project tests, plugin interactions, creative/offhand/shield ordering and Windows runtime are not qualified. The public JAR is unchanged.

## Русский

**Это обновление исходников. Новый публичный JAR не выпущен.**

- Восстановлены обычное снятие коры топорами и создание тропинок лопатами в протоколе 767 через отдельную обработку для 1.21.1. В измеренных сценариях охвачены все шесть видов инструментов. Сохраняется ось поддерживаемых брёвен, древесины, стеблей и гифов; обработаны измеренные варианты бамбука. Лопата превращает шесть проверенных типов земли в тропинки при подтверждённых условиях.
- Сохранены обычные проверки взаимодействия, механизмы износа и звука, исправление мотыги и преобразование блоков новых версий. Снятие окисления или воска с меди, тушение костров, использование топора при закрытом верхе и другие неизмеренные сценарии не подтверждены этим исправлением.
- Исправленная приватная Linux-сборка прошла проверку Cargo и сборку release-fast в автономном режиме с закреплёнными зависимостями, семь дополнительных встроенных тестов и три существующих теста мотыги. Четыре чистых запуска и десять подключений TCP767 воспроизвели 63/63 ранее измеренных сценария оригинального Vanilla 1.21.1 (51 положительный, 12 отрицательных), включая состояние блоков, износ, звук и сохранение после перезапуска. Оригинальный публичный кодек принял 699/699 реальных образцов, 689 совпали побайтно; десять отличающихся повторных кодирований относятся к пакетам входа. Проверены оба набора из 30 локальных отчётов.
- Эталон сравнения — ранее записанные реальные измерения оригинального сервера, а не новый запуск Vanilla. Полный набор тестов проекта, взаимодействие с плагинами, творческий режим, вторая рука, щиты и фактический запуск Windows не подтверждены. Публичный JAR не изменён.

## Українська

**Це оновлення вихідного коду. Новий публічний JAR не випущено.**

- Відновлено звичайне зняття кори сокирами та створення стежок лопатами у протоколі 767 через окрему обробку для 1.21.1. У виміряних сценаріях охоплено всі шість видів інструментів. Зберігається вісь підтримуваних колод, деревини, стебел і гіфів; оброблено виміряні варіанти бамбука. Лопата перетворює шість перевірених типів землі на стежки за підтверджених умов.
- Збережено звичайні перевірки взаємодії, механізми зносу та звуку, виправлення мотики й перетворення блоків нових версій. Зняття окиснення або воску з міді, гасіння багать, використання сокири за закритого верху та інші невиміряні сценарії не підтверджено цим виправленням.
- Виправлена приватна Linux-збірка пройшла перевірку Cargo та збірку release-fast в автономному режимі із закріпленими залежностями, сім додаткових вбудованих тестів і три наявні тести мотики. Чотири чисті запуски й десять підключень TCP767 відтворили 63/63 раніше виміряних сценарії оригінального Vanilla 1.21.1 (51 позитивний, 12 негативних), зокрема стан блоків, знос, звук та збереження після перезапуску. Оригінальний публічний кодек прийняв 699/699 реальних зразків, 689 збіглися побайтово; десять відмінних повторних кодувань належать до пакетів входу. Перевірено обидва набори з 30 локальних звітів.
- Еталоном порівняння є раніше записані реальні вимірювання оригінального сервера, а не новий запуск Vanilla. Повний набір тестів проєкту, взаємодія з плагінами, творчий режим, друга рука, щити й фактичний запуск Windows не підтверджені. Публічний JAR не змінено.

## Source and attribution

- [Exact native source patch](legacy-tool-forms-767.patch), SHA-256 `96eecfeddf1d7a312a4e063ee1b5a3f448eba8ad04084a05db66226edacb8d62`. Apply at the engine root after [legacy hoe maintenance](legacy-hoe-767.md) to the verified 4,548-path tree, manifest SHA-256 `6193f031b49805453528fceecb35ed6046aa80df79020744098555dd63a96f90`. Expected 4,549-path post-tree-manifest SHA-256 `9d4c13622d9b5bb6a4c25c51f84c223d9d37b9275c208b9217f3b4c2b8951133`. One existing file modified and one new file added; Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors. See [upstream Apache-2.0 license](../../LICENSE-SOULSHALE.txt), [notice](../../NOTICE-SOULSHALE.txt), [source terms](../SOURCE-TERMS.md). No Mojang executable, mappings, game data, test world, native binary or private JAR is distributed with this patch.
