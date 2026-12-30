# Minecraft 1.21.1 — legacy game rule `doFireTick`

**Source-only maintenance update. The published JAR has not changed.**

## English

- Restores the Minecraft 1.21.1 Boolean `doFireTick` query and true/false setting, including repeated same-value commands.
- Saves the legacy value in `level.dat` and the native world rule store. Existing canonical values take precedence during migration. The newer player-radius setting remains an independent stored value.
- With `false`, the verified ordinary Minecraft scheduled fire behavior is disabled; `true` restores it. Direct in-game placement and immediate End-bed effects remain possible.
- Qualified on the private Linux native build: 32 clean launches, 55 ordinary protocol-767 logins, 451 independent assertions, six source unit tests. Additional nine clean launches compared ordinary lava and lightning behavior with official Vanilla 1.21.1 and Paper 133; the game rule and virtual block outcomes persisted. Random outcomes are not identical between cores; this is not a benchmark.
- Windows runtime qualification is pending. No public binary, broader gameplay or plugin-compatibility claim.

## Русский

**Это обновление исходников. Опубликованный JAR не изменён.**

- Восстановлены запрос и изменение логического правила `doFireTick` для Minecraft 1.21.1, включая повторную установку того же значения.
- Значения сохраняются в `level.dat` и внутреннем хранилище правил. При переносе мира существующее внутреннее значение имеет приоритет; более новое правило радиуса сохраняется отдельно.
- При `false` подтверждённое распространение и обновление игрового огня отключается, при `true` восстанавливается. Прямое игровое размещение огня и мгновенные эффекты кровати в Энде сохраняются.
- Приватная Linux-сборка: 32 чистых запуска, 55 обычных подключений протокола 767, 451 независимая проверка и шесть модульных тестов. Ещё девять запусков сравнили обычные игровые механики лавы и молнии с Vanilla 1.21.1 и Paper 133; правило и состояние виртуальных блоков сохранялись. Случайные результаты могут различаться, это не замер производительности.
- Запуск Windows ещё не квалифицирован. Публичный бинарный файл не изменён; полная совместимость всех механик или плагинов не заявляется.

## Українська

**Це оновлення вихідного коду. Опублікований JAR не змінено.**

- Відновлено запит і зміну логічного правила `doFireTick` для Minecraft 1.21.1, зокрема повторне встановлення того самого значення.
- Значення зберігаються у `level.dat` та внутрішньому сховищі правил. Під час перенесення світу наявне внутрішнє значення має пріоритет; новіше правило радіуса зберігається окремо.
- За `false` підтверджене поширення й оновлення ігрового вогню вимикається, за `true` відновлюється. Безпосереднє ігрове розміщення вогню та миттєві ефекти ліжка в Енді залишаються.
- Приватна Linux-збірка: 32 чисті запуски, 55 звичайних підключень протоколу 767, 451 незалежна перевірка та шість модульних тестів. Ще дев'ять запусків порівняли звичайні ігрові механіки лави та блискавки з Vanilla 1.21.1 і Paper 133; правило та стан віртуальних блоків зберігалися. Випадкові результати можуть відрізнятися, це не тест продуктивності.
- Запуск Windows ще потребує перевірки. Публічний бінарний файл не змінено; повну сумісність усіх механік чи плагінів не заявлено.

## Source and attribution

- [Exact source patch](legacy-fire-767-exact.patch) — SHA-256 `887e87a132dca1c209aa1f75510a89ffba4d4c6d11689edf476fecf7f8bdbccc`. Applies to the exact previously qualified 4547-path native source tree, with preceding 767 fixes in place. Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav. Based on [Soulshale](https://github.com/hthoene/soulshale) by Hans Thöne and contributors, under Apache-2.0; upstream attribution and licensing remain intact. Open Bukkit Layer is a separate project.
- No Mojang executable, mappings, game data, or test world is distributed with this patch.
