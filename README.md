<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверне ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовність випуску Linux Beta</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg?status=published-beta-0.1.1-beta" width="520" alt="Готовність випуску Linux Beta"></a></p>

<sub>Linux Beta 0.1.1-beta опубліковано 24 грудня 2026 року. 100% означає завершений етап випуску Beta, а не повну сумісність із Vanilla та всіма плагінами.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · Українська</p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Повідомити про помилку" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B2%D1%96%D0%B4%D0%BE%D0%BC%D0%B8%D1%82%D0%B8%20%D0%BF%D1%80%D0%BE%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BA%D1%83-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список помилок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Випуски" src="https://img.shields.io/badge/%D0%92%D0%B8%D0%BF%D1%83%D1%81%D0%BA%D0%B8-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Підтримати на Boosty" src="https://img.shields.io/badge/%D0%9F%D1%96%D0%B4%D1%82%D1%80%D0%B8%D0%BC%D0%B0%D1%82%D0%B8%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Зв’язатися в Discord" src="https://img.shields.io/badge/%D0%97%D0%B2%E2%80%99%D1%8F%D0%B7%D0%B0%D1%82%D0%B8%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Linux Beta: короткий огляд

Ядро на Rust для **Minecraft: Java Edition 1.21.1** на **Linux x86‑64**. Серверний JAR запускається через **Java 21**. Підтримка Java-плагінів часткова й потребує додаткового шару сумісності.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/showcase.uk.svg" width="1000" alt="Shalebloom Beta performance"></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/performance-loop-smooth.uk.webp" width="960" alt="Анімоване порівняння продуктивності"></a></p>

На картках — запуск і пам’ять; окремий сценарій із 64 селянами вимірює перебіг тиків, ОЗУ та CPU.

[Повне порівняння та методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.uk.md) · [Журнали збірки та збереження світу](https://github.com/FmailX/shalebloom/blob/main/DEVELOPMENT.md)

## Що таке Shalebloom?

Shalebloom — самостійний сервер для багатокористувацьких світів **Minecraft: Java Edition 1.21.1 на Linux (x86-64)**. Це перенесення [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер новішої версії, який лише приймає гравців зі старим клієнтом. У цьому репозиторії можна стежити за розробкою, повідомляти про помилки й завантажити опубліковану Beta.

**Ядро сервера** приймає підключення, оновлює ігровий світ кожного тіку, генерує чанки та зберігає світ. У Shalebloom ядро написане на Rust і компілюється у виконуваний файл Linux. У `server.jar` запаковано ядро й Java-завантажувач, тому команда запуску залишається звичною: `java -jar server.jar`. Java Edition — це видання гри, а не мова, якою написане ядро.

### Навіщо Rust?

- **Контроль над пам’яттю.** Ядро керує пам’яттю через [систему володіння Rust](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), без збирача сміття.
- **Можливості для оптимізації.** Нативний код і контроль над розміщенням даних дають змогу оптимізувати використання пам’яті, завантаження чанків і тривалість тіку. Менше використання пам’яті підтверджено в наведених сценаріях; загальну стабільність тиків і місткість ще не встановлено.
- **Сумісність перевіряємо окремо.** Формат JAR не робить Shalebloom готовою заміною Paper чи Spigot. Перенесення світів і робота Java-плагінів потребують окремих перевірок і поки не гарантовані.

> [!NOTE]
> **Публічна Beta.** Експериментальна збірка для окремих тестових серверів і копій світів. Вхід графічного клієнта з авторизацією Microsoft і підписаний чат окремо не підтверджено. Не призначено для робочих серверів.

## Коротко про проєкт

| Параметр | Мета |
| :--- | :--- |
| Версія гри | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативна реалізація на **Rust** |
| Формат постачання | `server.jar` для запуску на Linux |
| Стан | [Публічна Beta 0.1.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · Pre-release |

## Завантаження

[Завантажити Linux Beta (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/Shalebloom-0.1.1-beta-Linux.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/SHA256SUMS) · [Опис релізу та встановлення](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · [Журнал змін](https://github.com/FmailX/shalebloom/blob/main/CHANGELOG.uk.md)

[Вихідний код нативного порту (патч)](https://github.com/FmailX/shalebloom/blob/main/source/README.uk.md) · [Умови вихідного коду](https://github.com/FmailX/shalebloom/blob/main/source/SOURCE-TERMS.md)

Патч нативного коду відкритий для вивчення. Не всі окремі вихідні файли Java-завантажувача поки включені; повної відтворюваної збірки JAR не заявляємо.

**0.1.1-beta:** зменшує повторювання попереджень про перевантаження без зміни планувальника тіків і формату світу. Перед заміною JAR зупиніть сервер і створіть резервну копію світу. У звіті нижче наведено вимірювання попередньої збірки 0.1.0-beta.2, а не цього оновлення.

Linux x86-64, Java 21+. Під час першого запуску потрібні офіційні файли Minecraft 1.21.1 завантажуються безпосередньо з Mojang, готуються локальні звіти. У новій папці запустіть `java -jar Shalebloom-0.1.1-beta-Linux.jar nogui`. Прочитайте EULA Minecraft та прийміть її, якщо згодні. Використовуйте непривілейованого користувача.

## Що перевіряємо

- Запуск сервера через `java -jar`.
- Підключення клієнта 1.21.1 і гру в тестовому світі.
- Збереження й повторне відкриття світу після перезапуску без ненавмисного оновлення формату.
## Продуктивність

Перевірена збірка: Shalebloom 0.1.0-beta.2; 18 запусків в одній віртуальній сесії, 3 навантажувальні прогони разом після відновлення на відповідній конфігурації: **AMD EPYC 9V45 96-Core Processor**, чотири виділені логічні CPU (0,1,2,3), 9967 МіБ ОЗП, Java 21. Без плагінів; один протокольний клієнт. Подробиці в методиці.

| Ядро | Перший чанк (холодний) | Перший чанк (повторний) | RSS при повторному | RSS, 64 селяни | Тики/с |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Beta | 83,01 с | 1,03 с | 204 МіБ | 172 МіБ | 20,00 |
| Paper 1.21.1 (133) | 76,65 с | 35,57 с | 986 МіБ | 1047 МіБ | 18,98 |
| Spigot 1.21.1 (4344) | 65,07 с | 32,96 с | 647 МіБ | 991 МіБ | 20,02 |

Спостережуваний перебіг ігрового часу може трохи перевищувати 20 через компенсацію відставання та дискретне вимірювання; це не сталі TPS понад 20.

Результати стосуються лише перевірених сценаріїв, а не гарантують перевагу, максимальний онлайн чи повну сумісність.

[Повне порівняння й методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.uk.md)

## Можливості та плагіни (бета)

Нативне ядро для Linux x86-64 розраховане на Minecraft: Java Edition 1.21.1. Перевірено вхід клієнта й завантаження чанків, збереження світу, істот і скринь, окремі дії з блоками та сценарії перенесення світу. Це не гарантія повної відповідності Vanilla.

- **Нативні плагіни:** бібліотеки Linux для ABI Soulshale. Rust підтримується, але не є обов’язковим; бінарний плагін має відповідати архітектурі та ABI. Плагіни інших Rust-ядер не є автоматично сумісними.
- **Java-плагіни Bukkit/Spigot/Paper:** запускаються через окремий шар сумісності Open Bukkit Layer, а не безпосередньо в Rust-ядрі. Завантажувач Shalebloom потребує Java 21, а закріплена версія шару 0.1.37 — Java 25+. Шар не входить до JAR. Сумісність залежить від плагіна, особливо якщо він звертається до внутрішніх класів Paper або Minecraft (NMS).
- **Що перевірено:** LuckPerms 5.5.71 і WorldEdit 7.3.9 (set/undo, орієнтація блоків) повторно перевірено на точній Beta 0.1.0-beta.1 з окремим виправленим адаптером Open Bukkit Layer на Java 27. Загальна сумісність плагінів, Windows і Fabric/NeoForge не заявлені.

[Архітектура плагінів у документації Soulshale](https://docs.soulshale.org/how-soulshale-works/plugins)

## Зворотний зв’язок

Для відтворюваних помилок скористайтеся формою. Ідеї та запитання також можна залишати в Issues, а уточнення до наявного звернення краще додавати в його коментарях. Можна писати англійською, російською або українською.

## Автори й ліцензія

**Порт на 1.21.1 і випуск збірок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Початкове ядро:** [Soulshale](https://github.com/hthoene/soulshale), автор [Hannes Thöne (@hthoene)](https://github.com/hthoene) та [учасники проєкту](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom — незалежне перенесення на 1.21.1, а не офіційний випуск Soulshale.

[Офіційний сайт](https://soulshale.org/) · [Документація](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Початкова ревізія `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Ліцензія Apache-2.0](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Оригінальний NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Умови поширення JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

[Сфера дії ліцензій](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SCOPE.md) · [Умови вихідного коду](https://github.com/FmailX/shalebloom/blob/main/source/SOURCE-TERMS.md) — лише для власних змін, права на які належать Noxar; права за Apache-2.0 зберігаються.

Неофіційний проєкт. Не пов’язаний із Mojang чи Microsoft і не схвалений ними.


<sub>Під час розробки Shalebloom використовувалися інструменти ШІ.</sub>
