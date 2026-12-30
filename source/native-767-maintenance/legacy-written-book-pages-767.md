# Minecraft 1.21.1 — signed book page text

**Source-only maintenance; public JAR unchanged.** Based on [Soulshale](https://github.com/hthoene/soulshale) 0.1.0-beta.33 (Hannes Thöne and contributors). Apache-2.0 LICENSE and NOTICE apply. Shalebloom maintainer: Noxar / FmailX.

## English

- Corrects one JSON-string layer in ordinary signed book pages supplied by commands on protocol 767. Handles direct page strings and raw/filtered fields without changing the persistent item codec, writable books, title/author, structured tags, or newer-version code.
- Four isolated Rust tests passed. The private locked Linux build matched official 1.21.1 in eight clean launches with two local survival clients per launch. Page text, menu frames, lectern signals, restarts and retrieved inventories matched the original.
- This is not a general repair of previously saved books, formatted JSON components, the client signing interface, Windows runtime or plugin parity. Public JAR unchanged.

## Русский

- Исправлен один уровень JSON-кавычек в обычных подписанных страницах, выданных командой на протоколе 767. Обрабатываются строки страниц и поля raw/filtered без изменения формата сохранения, редактируемых книг, названия/автора, структурированных тегов и логики новых версий.
- Пройдены четыре изолированных Rust-теста. Приватная Linux-сборка в восьми чистых запусках с двумя локальными клиентами выживания в каждом совпала с официальной 1.21.1 по строкам, пакетам меню, сигналам кафедры, перезапускам и полученным инвентарям.
- Общее исправление ранее сохранённых книг, форматированных JSON-компонентов, интерфейс подписания, Windows и совместимость плагинов не подтверждены. Публичный JAR не изменён.

## Українська

- Виправлено один рівень JSON-лапок у звичайних підписаних сторінках, виданих командою на протоколі 767. Обробляються рядки сторінок і поля raw/filtered без зміни формату збереження, редагованих книг, назви/автора, структурованих тегів та логіки нових версій.
- Пройдено чотири ізольовані Rust-тести. Приватна Linux-збірка у восьми чистих запусках із двома локальними клієнтами виживання в кожному збіглася з офіційною 1.21.1 за рядками, пакетами меню, сигналами кафедри, перезапусками та отриманими інвентарями.
- Загальне виправлення раніше збережених книг, форматованих JSON-компонентів, інтерфейс підписання, Windows і сумісність плагінів не підтверджено. Публічний JAR не змінено.
