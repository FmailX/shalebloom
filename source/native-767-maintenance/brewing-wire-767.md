# Minecraft 1.21.1 — brewing stand menu property compatibility

**Source-only maintenance update. No new public JAR has been released.**

## English

- Fixed the protocol-767 brewing stand menu synchronization. Minecraft 1.21.1 accepts properties 0 (remaining brew time) and 1 (fuel). The private previous candidate sent additional properties 2 and 3. In the actual original two-data-slot menu application test, those 26 additional updates raised `IndexOutOfBoundsException`; no graphical-client crash was observed.
- The fix separates client-visible data from internal menu data for 1.21.1 brewing stands only. Both initial/full resynchronization and incremental updates now use two wire properties. All four internal and plugin-facing slots remain available; furnace and anvil wire counts are unchanged.
- The corrected private Linux build passed 12 clean processes (six stock and six corrected), 30 ordinary player connections, 4,968 independent assertions, 2,014 actual packets verified by the original codec, and two focused unit tests. All 838 actual decoded brewing property updates applied successfully to the original two-slot menu, with zero rejections. Anvil and furnace gameplay and restart persistence also passed in the tested scenarios.
- Actual Windows execution and a same-source Windows rebuild are pending. The private Linux-only package is not a universal release. No broader plugin or client compatibility guarantee is made.

## Русский

**Это обновление исходников. Новый публичный JAR не выпущен.**

- Исправлена синхронизация интерфейса зельеварки протокола 767. Minecraft 1.21.1 принимает параметры 0 (оставшееся время) и 1 (топливо). Прежняя приватная сборка отправляла ещё 2 и 3. В проверке оригинальной логикой меню с двумя параметрами все 26 лишних обновлений вызвали `IndexOutOfBoundsException`; фактический вылет графического клиента не наблюдался.
- Для зельеварки 1.21.1 сетевые параметры отделены от внутренних. При полной и частичной синхронизации отправляются только два параметра. Все четыре внутренних параметра, доступные плагинам, сохранены; количество сетевых параметров печи и наковальни не изменено.
- Исправленная приватная Linux-сборка прошла 12 чистых запусков (шесть оригинальных и шесть исправленных), 30 обычных подключений игроков, 4 968 независимых проверок, 2 014 реальных пакетов, проверенных оригинальным кодеком, и два целевых модульных теста. Все 838 декодированных обновлений параметров зельеварки были приняты оригинальным двухслотовым меню без ошибок. Проверены также печь, наковальня и сохранение после перезапуска в измеренных сценариях.
- Пересборка из тех же исходников и фактический запуск на Windows ещё предстоят. Приватный пакет для Linux не является универсальным релизом. Полная совместимость всех плагинов и клиентов не заявляется.

## Українська

**Це оновлення вихідного коду. Новий публічний JAR не випущено.**

- Виправлено синхронізацію інтерфейсу зіллєварки протоколу 767. Minecraft 1.21.1 приймає параметри 0 (залишок часу) та 1 (паливо). Попередня приватна збірка надсилала також 2 і 3. Під час перевірки оригінальною логікою меню з двома параметрами всі 26 зайвих оновлень спричинили `IndexOutOfBoundsException`; фактичного аварійного завершення графічного клієнта не спостерігалося.
- Для зіллєварки 1.21.1 мережеві параметри відокремлено від внутрішніх. Під час повної та часткової синхронізації надсилаються лише два параметри. Усі чотири внутрішні параметри, доступні плагінам, збережено; кількість мережевих параметрів печі та ковадла не змінено.
- Виправлена приватна Linux-збірка пройшла 12 чистих запусків (шість оригінальних і шість виправлених), 30 звичайних підключень гравців, 4 968 незалежних перевірок, 2 014 реальних пакетів, перевірених оригінальним кодеком, і два цільові модульні тести. Усі 838 декодованих оновлень параметрів зіллєварки прийнято оригінальним меню з двома параметрами без помилок. У виміряних сценаріях також перевірено піч, ковадло та збереження після перезапуску.
- Перезбирання з тих самих вихідних кодів і фактичний запуск Windows ще попереду. Приватний пакет Linux не є універсальним релізом. Повна сумісність усіх плагінів і клієнтів не заявляється.

## Source and attribution

- [Exact native source patch](brewing-wire-767.patch), SHA-256 `2fd044fb58bb59c28bb0400291c3d9332db8dc532913fdacbf4e96d373fec20a`. Apply to the verified 4,547-path native source tree after the [legacy entity-type fix](entity-type-767.md), whose tree-manifest SHA-256 is `6580edc5c37aa08f0e0f24de0a53f0086402156f840852af1e8c6ac292e5143a`. Expected post-tree-manifest SHA-256 `0b1775582369b0f046462be3cea122a612cb00dc77bbfdefac23697f3f7e4135`. Three files changed (two production files and focused tests); Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors. See [upstream Apache-2.0 license](../../LICENSE-SOULSHALE.txt), [notice](../../NOTICE-SOULSHALE.txt), [source terms](../SOURCE-TERMS.md). No Mojang executable, mappings, game data, test world, native binary or private JAR is distributed with this patch.
