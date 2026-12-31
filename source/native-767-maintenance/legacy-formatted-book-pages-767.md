# Minecraft 1.21.1 — formatted written-book pages

**Source-only maintenance; public JAR unchanged.** Apply after `legacy-written-book-pages-767.patch`. Based on [Soulshale](https://github.com/hthoene/soulshale) 0.1.0-beta.33 (Hannes Thöne and contributors). Apache-2.0 LICENSE and NOTICE apply. Shalebloom maintainer: Noxar / FmailX.

## English

- Converts command-supplied JSON written-book pages to structured text components exactly once on protocol 767, including raw/filtered fields. Existing structured NBT, writable books, title/author, persistent item codec and newer-version logic remain unchanged.
- Seven locked offline tests passed, including the actual item component network codec. Six new unoptimized Linux server launches with 12 local survival client joins matched six official Vanilla reference launches across formatted, plain signed and writable pages, lectern signals, retrieval and clean restart.
- Formatted wire components matched exactly. Saved JSON text components matched semantically; literal key ordering can differ. This is not a repair of previously saved books, GUI signing, Windows, performance or general plugin parity. No new public binary.

## Русский

- Текстовые компоненты JSON страниц подписанной книги, выданной командой на протоколе 767, преобразуются ровно один раз, включая поля raw/filtered. Структурированный NBT, редактируемые книги, название/автор, формат сохранения предметов и логика новых версий не изменены.
- Семь автономных тестов со строго закреплёнными зависимостями прошли, включая настоящий сетевой кодек компонентов. Шесть запусков не оптимизированной тестовой Linux-сборки с 12 локальными подключениями совпали с шестью эталонными запусками Vanilla по форматированным, обычным подписанным и редактируемым страницам, сигналам кафедры, извлечению книги и перезапуску.
- Структурированные сетевые данные совпали точно; сохранённые JSON-компоненты совпали по смыслу, порядок ключей может различаться. Восстановление ранее сохранённых книг, интерфейс подписания, Windows, производительность и общая совместимость плагинов не подтверждены. Публичный JAR не изменён.

## Українська

- Текстові компоненти JSON сторінок підписаної книги, виданої командою на протоколі 767, перетворюються рівно один раз, включно з полями raw/filtered. Структурований NBT, книги для редагування, назва/автор, формат збереження предметів і логіка нових версій не змінені.
- Сім автономних тестів із зафіксованими залежностями пройшли, включно зі справжнім мережевим кодеком компонентів. Шість запусків неоптимізованої тестової Linux-збірки з 12 локальними підключеннями збіглися із шістьма еталонними запусками Vanilla за форматованими, звичайними підписаними та редагованими сторінками, сигналами кафедри, вилученням книги й перезапуском.
- Структуровані мережеві дані збіглися точно; збережені JSON-компоненти збіглися за змістом, порядок ключів може різнитися. Відновлення раніше збережених книг, інтерфейс підписання, Windows, продуктивність і загальна сумісність плагінів не підтверджені. Публічний JAR не змінено.
