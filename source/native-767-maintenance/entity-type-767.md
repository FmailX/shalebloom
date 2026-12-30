# Minecraft 1.21.1 — legacy entity-type advancement predicates

**Source-only maintenance update. The published JAR has not changed.**

## English

- Restores the 1.21.1 legacy entity predicate `type` alongside the existing `entity_type` key, using the same strict registry-aware parser. Other versions' behavior and rejection of unknown predicates are unchanged.
- On the private Linux native build, a staged ordinary player final hit on the Ender Dragon now awards Free the End and Monster Hunter correctly. Both persist after reconnect and restart. An ordinary zombie kill awards the correct criterion, and a cow kill or uninvolved witness receives no incorrect hostile-mob advancement.
- Tested against verified official Vanilla 1.21.1: eight clean starts, 20 ordinary protocol-767 connections, 44 independent semantic checks, four new focused Rust tests and 1,160 selected actual packets decoded and re-encoded byte-identically by the original public codec. End portal, credits and inventory persistence also passed in the tested scenarios.
- The previous and patched broad unit suites both have the same 12 inherited failures (registry setup and a legacy/location fixture); the patched suite adds four passing tests. This is not a full advancement-suite pass or comprehensive compatibility claim.
- A private Windows x64 cross-build now matches the tested Linux source tree; static PE checks passed. The updated private dual JAR passed additional Linux startup, restart and cow/zombie advancement checks. Actual Windows execution is still untested; public binary unchanged.

## Русский

**Это обновление исходников. Опубликованный JAR не изменён.**

- Восстановлена поддержка предиката сущности `type` в Minecraft 1.21.1 наряду с существующим `entity_type`. Используется тот же строгий разбор идентификаторов и тегов. Обработка неизвестных предикатов и других версий не менялась.
- На приватном Linux-ядре обычный финальный удар игрока по подготовленному дракону Энда теперь выдаёт достижения «Освободите Энд» и «Охотник на монстров». Достижения сохраняются после переподключения и перезапуска. Убийство зомби выдаёт соответствующий критерий, а убийство коровы и присутствие наблюдателя не дают ошибочного достижения за враждебного моба.
- В сравнении с проверенной оригинальной Minecraft 1.21.1: восемь чистых запусков, 20 обычных подключений протокола 767, 44 независимые проверки, четыре новых модульных теста Rust и 1 160 выбранных реальных пакетов, успешно декодированных и побайтно воспроизведённых оригинальным публичным кодеком. Портал Энда, титры и сохранение инвентаря также проверены в этих сценариях.
- В расширенном наборе модульных тестов и до, и после исправления остаются те же 12 прежних ошибок (инициализация реестров и тест схемы местоположения); после исправления добавились четыре успешных теста. Это не полная проверка всех достижений и совместимости.
- Приватная Windows x64 сборка из тех же исходников прошла статическую проверку. Обновлённый приватный универсальный JAR дополнительно прошёл запуск, перезапуск и проверки достижений на корове/зомби в Linux. Фактический запуск Windows ещё не проверен; публичный бинарный файл не изменён.

## Українська

**Це оновлення вихідного коду. Опублікований JAR не змінено.**

- Відновлено підтримку предиката сутності `type` у Minecraft 1.21.1 поряд із наявним `entity_type`. Використовується той самий строгий розбір ідентифікаторів та тегів. Обробка невідомих предикатів та інших версій не змінилась.
- На приватному Linux-ядрі звичайний завершальний удар гравця по підготовленому дракону Енду тепер надає досягнення Free the End та Monster Hunter. Досягнення зберігаються після повторного підключення й перезапуску. Знищення зомбі надає відповідний критерій, а знищення корови та присутність спостерігача не надають помилкового досягнення за ворожого моба.
- У порівнянні з перевіреною оригінальною Minecraft 1.21.1: вісім чистих запусків, 20 звичайних підключень протоколу 767, 44 незалежні перевірки, чотири нові модульні тести Rust та 1 160 вибраних реальних пакетів, декодованих і побайтово відтворених оригінальним публічним кодеком. Портал Енду, титри та збереження інвентарю також перевірено в цих сценаріях.
- У розширеному наборі модульних тестів до й після виправлення залишаються ті самі 12 попередніх помилок (ініціалізація реєстрів і тест схеми розташування); після виправлення додано чотири успішні тести. Це не повна перевірка всіх досягнень і сумісності.
- Приватна Windows x64 збірка з тих самих вихідних кодів пройшла статичну перевірку. Оновлений приватний універсальний JAR додатково пройшов запуск, перезапуск і перевірки досягнень на корові/зомбі в Linux. Фактичний запуск Windows ще не перевірено; публічний бінарний файл не змінено.

## Source and attribution

- [Exact source patch](entity-type-767-exact.patch), SHA-256 `ffd0b0e41209ac13976437db0f859d37ba3db7f2221f8875eb32ec08fe4db480`. Apply after the previously qualified native fixes, including [legacy-fire-767-exact.patch](legacy-fire-767-exact.patch). Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors under Apache-2.0. Upstream attribution and licensing remain intact.
- No Mojang executable, mappings, game data or test world is distributed with this patch.
