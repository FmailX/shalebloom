# Minecraft 1.21.1 — copper and campfire maintenance

**Source-only maintenance for Shalebloom; public JAR unchanged.** Based on Soulshale 0.1.0-beta.33 (Hannes Thöne and contributors), https://github.com/hthoene/soulshale ; Apache-2.0 LICENSE and NOTICE from the project apply. Shalebloom maintainer: Noxar / FmailX.

## English

- Restores verified 1.21.1 top-face axe copper scraping and wax removal on eight measured block types, preserving block properties and applying tool wear, sound and original effects; all six axe tiers checked on exposed copper.
- Uses the original 1.21.1 shovels tag for campfire dousing, including soul campfires. Removes the extra direct honeycomb waxing sound for 1.21.1; modern paths remain separately gated.
- Private Linux build: 22/22 expanded and 7/7 narrow gameplay scenarios matched previously measured original 1.21.1 states, item counts, durability and observed events. Eight prior axe/shovel shield scenarios matched. All 63 prior axe/shovel gameplay observations also matched, including 63 state predicates after a fresh restart. Real loopback protocol 767 survival clients, clean stops and same-process rejoins. 342 isolated selector assertions passed.
- Limitations: other copper forms/side/down/covered interactions are not qualified by this patch, and Windows runtime, full plugin parity and performance are untested for this build. No new public binary.

## Русский

- Восстановлены проверенные операции очистки меди и снятия воска топором при нажатии на верхнюю грань восьми измеренных типов блоков с сохранением свойств, износом инструмента и оригинальными эффектами. На слабо окисленной меди проверены все шесть видов топоров.
- Для тушения обычных костров и костров душ используется исходный тег лопат 1.21.1. Убран лишний прямой звук нанесения воска; логика более новых версий отделена.
- Приватная Linux-сборка: 22/22 расширенных и 7/7 основных игровых сценариев совпали с ранее измеренным оригиналом 1.21.1 по состояниям, предметам, прочности и эффектам. Восемь прежних сценариев топоров/лопат со щитом также совпали. Все 63 прежних игровых сценария топоров и лопат совпали, включая 63 проверки состояний после перезапуска. Локальные клиенты 767, корректное сохранение и повторный вход. Пройдены 342 отдельные проверки логики.
- Ограничения: другие формы меди и взаимодействие сбоку/снизу/под блоком не подтверждены этим патчем. Windows, полная совместимость плагинов и производительность не проверялись. Публичный JAR не изменён.

## Українська

- Відновлено перевірене очищення міді та зняття воску сокирою на верхній грані восьми виміряних типів блоків зі збереженням властивостей, зносом інструмента й оригінальними ефектами. На слабо окисненій міді перевірено всі шість видів сокир.
- Для гасіння звичайних багать і багать душ використовується початковий тег лопат 1.21.1. Прибрано зайвий прямий звук нанесення воску; логіку новіших версій відокремлено.
- Приватна Linux-збірка: 22/22 розширених і 7/7 основних ігрових сценаріїв збіглися з раніше виміряним оригіналом 1.21.1 за станами, предметами, міцністю та ефектами. Вісім попередніх сценаріїв сокир/лопат зі щитом також збіглися. Усі 63 попередні ігрові сценарії сокир і лопат збіглися, зокрема 63 перевірки станів після перезапуску. Локальні клієнти 767, коректне збереження та повторний вхід. Пройдено 342 окремі перевірки логіки.
- Обмеження: інші форми міді та взаємодія збоку/знизу/під блоком не підтверджені цим патчем. Windows, повна сумісність плагінів і продуктивність не перевірялися. Публічний JAR не змінено.

## Provenance

- Previous exact source manifest SHA-256: `f6e7b9c98b91e158e98edbecf6e6e1d67c473f474591e542530466aeb63b3cc4`.
- Patch SHA-256: `55b0c4483a1a070050fcd4ac8859eb58dcb18bfce6aff32f5236cc46157aadd2`.
- Actual verified 4,549-file post-source manifest SHA-256: `48f210baa1fd6eb713459d5173a914af804d1217db1ddf4b479fce5d3aea2a39`.
- Private Linux native SHA-256: `c2ec1ad4d3cd34171e53d1e803da6f15cc14ed240e2c56deae65cdadc3cf30a1`; Rust 1.99, pinned locked offline build. No game files redistributed.
