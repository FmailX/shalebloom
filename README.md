<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/uk">← Усі версії Minecraft</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/banner.uk.svg" width="100%" alt="Shalebloom: серверне ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовність випуску Beta для Linux та Windows</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/jar-progress.svg?status=published-beta-0.2.3-beta" width="520" alt="Готовність випуску Beta для Linux та Windows"></a></p>

<sub>Shalebloom 0.2.3-beta опубліковано 27 грудня 2026 року для Linux та Windows. 100% означає завершений етап випуску Beta, а не повну сумісність із Vanilla та всіма плагінами.</sub>

> [!WARNING]
> **Межі безпеки WorldGuard:** 7.0.12 не забезпечував належного захисту регіонів на 0.2.1-beta та невиправленій 0.2.2-beta. У Shalebloom 0.2.3-beta вбудовано точне автоматичне виправлення; Linux пройшов усі сім перевірок до й після перезапуску (14/14), а відомий небезпечний набір без виправлення відхилено до підключення клієнтів. Окремі випробування регіонів на Windows і невідомі конфігурації не перевірені. Не використовуйте експериментальну Beta для захисту робочого доступу. Див. [відомості про сумісність](COMPATIBILITY.md).
> **Відома ігрова проблема:** пшениця може зникати на зволоженій ріллі; відтворено на 0.2.2-beta та 0.2.3-beta. Виправлення готується окремо.


<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/branding/shalebloom-icon.png" width="104" alt="Іконка Shalebloom"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64" src="https://img.shields.io/badge/Windows%20x64-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-ru">Русский</a> · Українська</p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Повідомити про помилку" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B2%D1%96%D0%B4%D0%BE%D0%BC%D0%B8%D1%82%D0%B8%20%D0%BF%D1%80%D0%BE%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BA%D1%83-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список помилок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Випуски" src="https://img.shields.io/badge/%D0%92%D0%B8%D0%BF%D1%83%D1%81%D0%BA%D0%B8-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Підтримати на Boosty" src="https://img.shields.io/badge/%D0%9F%D1%96%D0%B4%D1%82%D1%80%D0%B8%D0%BC%D0%B0%D1%82%D0%B8%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Зв’язатися в Discord" src="https://img.shields.io/badge/%D0%97%D0%B2%E2%80%99%D1%8F%D0%B7%D0%B0%D1%82%D0%B8%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Beta: короткий огляд

Ядро на Rust для **Minecraft: Java Edition 1.21.1** на **Linux x86-64 та Windows x64**. Єдиний JAR, Java 21+. Підтримка Java-плагінів часткова й потребує окремого шару сумісності.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/startup.uk.png" width="1000" alt="Shalebloom Beta Linux startup benchmark"></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/performance-loop-02.uk.webp" width="960" alt="Shalebloom Beta Linux benchmark animation"></a></p>

Графіки порівнюють Linux-виміри кросплатформного ядра. Сумісність Windows перевірено окремо, виміри продуктивності Windows не заявлено.

[Повне порівняння та методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.uk.md) · [Розробка та перевірки](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md)

## Що таке Shalebloom?

Shalebloom — самостійний сервер для багатокористувацьких світів **Minecraft: Java Edition 1.21.1 на Linux x86-64 та Windows x64**. Це перенесення [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер новішої версії, який лише приймає гравців зі старим клієнтом. У цьому репозиторії можна стежити за розробкою, повідомляти про помилки й завантажити опубліковану Beta.

**Ядро сервера** приймає підключення, оновлює ігровий світ кожного тіку, генерує чанки та зберігає світ. У Shalebloom ядро написане на Rust і компілюється в нативні виконувані файли Linux та Windows. У `server.jar` запаковано ядро й Java-завантажувач, тому команда запуску залишається звичною: `java -jar server.jar`. Java Edition — це видання гри, а не мова, якою написане ядро.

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
| Формат постачання | Єдиний `server.jar` для Linux та Windows |
| Стан | [Публічна Beta 0.2.3-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · Pre-release |

## Завантаження

[Завантажити Beta для Linux та Windows (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/SHA256SUMS) · [Опис релізу та встановлення](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · [Журнал змін](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/CHANGELOG.uk.md)

[Вихідний код нативного порту (патч)](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/README.uk.md) · [Умови вихідного коду](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md)

Патч нативного коду відкритий для вивчення. Не всі окремі вихідні файли Java-завантажувача поки включені; повної відтворюваної збірки JAR не заявляємо.

**0.2.3-beta:** Вбудовано точні автоматичні виправлення WorldGuard 7.0.12/CoreProtect CE 23.0 та відмову від запуску відомої небезпечної конфігурації WorldGuard. Linux: захист регіонів 14/14, CoreProtect 10/10, QuickShop 12/12 до й після перезапуску; Windows: запуск QuickShop та мережеві перевірки пройшли. Оптимізовано повторну перевірку кешу метаданих та обробку ознак випадкових тіків; листя, траву й лаву перевірено парно з попередньою версією. Див. [опис релізу](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) і [відповідний вихідний код](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta-source.tar.gz). Нових порівняльних вимірювань немає.

**0.2.1-beta:** Виправлено сумісність офіційних WorldEdit Bukkit 7.3.8 та 7.3.9 з Open Bukkit Layer 0.1.37. Перевірений окремий адаптер встановлюється автоматично за дозволеного автооновлення та автоінсталяції. Власні адаптери й дані світів зберігаються. Перевірено на Linux та справжній Windows 11.

**0.2.0-beta:** єдиний JAR для Linux та Windows x64. Перевірка цілісності нативного файла, виправлено шляхи Windows із пробілами й Unicode. За наявності плагінів Windows встановлює окремий перевірений GNU-адаптер Open Bukkit Layer. Перед оновленням зупиніть сервер і зробіть резервну копію.

> [!WARNING]
> **Smart App Control у Windows:** якщо він увімкнений, непідписаний нативний компонент може бути заблокований; під час нашого тесту ядро не запускалося. BAT-файл не обходить блокування. У разі блокування використовуйте Linux або дочекайтеся довіреного підпису. Не вимикайте системний захист заради ядра.

### Запуск через start.bat (Java 21+)
Перейменуйте завантажений JAR на `server.jar` і створіть поруч `start.bat`:
```bat
@echo off
cd /d "%~dp0"
java -jar server.jar nogui
pause
```

Linux: `java -jar server.jar nogui`. Під час першого запуску потрібні офіційні файли 1.21.1 завантажуються безпосередньо з Mojang, готується локальний кеш. Прочитайте EULA Minecraft та прийміть її лише за вашої згоди. Використовуйте непривілейованого користувача. Для Bukkit-плагінів потрібні Java 25+ та окремий Open Bukkit Layer.

**Експериментальна підготовка кешу під час першого запуску (Linux, необов’язково).** На машині з достатнім запасом вільної пам’яті можна спробувати `java -Dshalebloom.cache.parallel=true -jar server.jar nogui` для першого запуску. Завантажувач використовує не більше двох робочих потоків підготовки, лише якщо Java бачить щонайменше чотири процесори та 3 ГіБ загальної оперативної пам’яті; це не гарантія наявності вільної пам’яті. За замовчуванням режим вимкнений. Для вже готового кешу або машини з обмеженою пам’яттю залиште звичайну команду. Прискорення не гарантується, продуктивність у Windows не підтверджено.

### Рекомендації щодо оперативної пам’яті (Linux та Windows)

За замовчуванням Shalebloom автоматично адаптує використання пам’яті нативного ядра. Почніть зі звичайної команди запуску вище. Якщо сервер працює на спільному комп’ютері з іншими програмами, можна задати **бюджет пам’яті ядра** в МіБ замість параметрів Java, звичних для Paper.

**Windows — start.bat (приклад: бюджет 4 ГіБ):**
```bat
@echo off
cd /d "%~dp0"
set "SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096"
java -jar server.jar nogui
pause
```

**Linux — термінал (такий самий бюджет):**
```bash
SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096 java -jar server.jar nogui
```

Або змініть наявний розділ `[performance.budget]` у `soulshale.toml` (не дублюйте розділ) і перезапустіть сервер:
```toml
[performance.budget]
memory = 4096
```

| Рекомендований бюджет сервера | Початковий сценарій |
| :--- | :--- |
| 2048 МіБ (2 ГіБ) | Невеликий тестовий сервер або світ, бажано без Java-плагінів |
| 4096 МіБ (4 ГіБ) | Невеликий сервер із плагінами або більшою кількістю активних чанків |
| 8192 МіБ (8 ГіБ) і більше | Складніші світи, дослідження карти або декілька плагінів |

Це початкові орієнтири, а не виміряні мінімальні системні вимоги чи гарантії кількості гравців. Залишайте вільну ОЗП для ОС, інших програм, підготовки під час першого запуску та JVM. Наприклад, на комп’ютері з 8 ГіБ загальної ОЗП почніть із бюджету 4 ГіБ, якщо працюють інші сервіси. За браку пам’яті зменште дальність промальовування та симуляції.

> [!IMPORTANT]
> Бюджет визначає розмір нативних кешів, але **не є жорстким лімітом чи попередньо виділеною пам’яттю**. Параметри `-Xms` та `-Xmx` перед `-jar` впливають на JVM завантажувача, а не на ядро Rust чи окрему JVM Open Bukkit Layer. З Java-плагінами залишайте додатковий запас і за потреби налаштуйте JVM самого шару. Перевіряйте рядок `Hardware: ... budget ...` під час запуску та фактичне споживання пам’яті під навантаженням. Для суворого обмеження всієї групи процесів використовуйте панель хостингу або обмеження ОС/контейнера.

[Довідник конфігурації Soulshale (базова ревізія)](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/docs/configuration.md#performancebudget)

## Що перевіряємо

- Запуск сервера через `java -jar`.
- Підключення клієнта 1.21.1 і гру в тестовому світі.
- Збереження й повторне відкриття світу після перезапуску без ненавмисного оновлення формату.
## Продуктивність

**Linux-виміри кросплатформної збірки 0.2.0-beta QA4:** 18 запусків та 3 навантажувальні тести в одній сесії, AMD EPYC 9V45, 4 логічні CPU, 9967 МіБ ОЗП, Java 21, без плагінів. Виконувані компоненти JAR 0.2.0-beta були ідентичні; змінено лише документацію. Це не порівняння продуктивності Windows.

| Ядро | Перший чанк (холодний) | Перший чанк (повторний) | RSS при повторному | RSS, 64 селяни | Тики/с |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Beta | 105,32 с | 2,06 с | 204 МіБ | 151 МіБ | 20,01 |
| Paper 1.21.1 (133) | 108,67 с | 41,42 с | 991 МіБ | 1320 МіБ | 20,31 |
| Spigot 1.21.1 (4344) | 81,58 с | 40,32 с | 648 МіБ | 781 МіБ | 18,11 |

Значення понад 20 відображають наздоганяння тиків та похибку вимірювання, не сталі TPS понад 20. Результати стосуються лише перевіреного сценарію; перший запуск повільніший за Spigot.

[Повне порівняння й методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.uk.md)

## Можливості та плагіни (бета)

Нативне ядро для Linux x86-64 та Windows x64 розраховане на Minecraft: Java Edition 1.21.1. Перевірено вхід клієнта й завантаження чанків, збереження світу, істот і скринь, окремі дії з блоками та сценарії перенесення світу. Це не гарантія повної відповідності Vanilla.

**Версії клієнтів:** Рідне підключення Java розраховане на Minecraft 1.21.1 (протокол 767). Ізольовані TCP-тести опублікованого JAR 0.2.1-beta підтвердили вхід і отримання першого чанка для протоколів 47, 340, 766, 767 та 768 через окремий Velocity + ViaVersion/ViaBackwards/ViaRewind. Безпосередня ініціалізація Bukkit Via не пройшла. Вбудований переклад вимкнено; повну сумісність механік і захист від усіх способів дублювання не підтверджено. [Результати та обмеження](COMPATIBILITY.md).

**Необов'язковий експеримент (27 грудня, лише вихідний код):** [візуальна заміна 28 перевірених кубів каменем](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/stone-fallback/README.uk.md). Окремий закріплений проксі ViaBackwards відображає відсутні блоки каменем, не замінюючи предмети чи справжні блоки на сервері. 33 стани перевірено одночасно на реальних клієнтах протоколів 1.8, 1.12.2, 1.16.5, 1.19.3 та 1.21.1; доступні стани й нові чанки 1.8/1.12.2 коректні. Установлення у виживанні, повторні дії, викидання та підбір зберегли вихідні предмети в перевірених сценаріях. Універсальну сумісність не заявлено; нового JAR немає.


**Оновлення вихідного коду:** [Виправлення політики протоколу 767 та результати тестування](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1/source/native-767-maintenance#українська) (вихідний код; опублікований JAR не змінено).

- **Нативні плагіни:** бібліотеки Linux і DLL Windows для ABI Soulshale. Rust підтримується, але не є обов’язковим; бінарний плагін має відповідати архітектурі та ABI. Плагіни інших Rust-ядер не є автоматично сумісними.
- **Java-плагіни Bukkit/Spigot/Paper:** запускаються через окремий шар сумісності Open Bukkit Layer, а не безпосередньо в Rust-ядрі. Завантажувач Shalebloom потребує Java 21, а закріплена версія шару 0.1.37 — Java 25+. Шар не входить до JAR. Сумісність залежить від плагіна, особливо якщо він звертається до внутрішніх класів Paper або Minecraft (NMS).
- **Що перевірено:** LuckPerms 5.5.71 і WorldEdit 7.3.9 (set/undo, орієнтація блоків) повторно перевірено на точній Beta 0.1.0-beta.1 з окремим виправленим адаптером Open Bukkit Layer на Java 27. На QA4 додатково перевірено LuckPerms 5.5.71 на справжній Windows, автоінсталяцію локального GNU-архіву, відмову від пошкодженого архіву та збереження прав після перезапуску. Загальна сумісність плагінів і Fabric/NeoForge не заявлені.

[Архітектура плагінів у документації Soulshale](https://docs.soulshale.org/how-soulshale-works/plugins)

## Зворотний зв’язок

Для відтворюваних помилок скористайтеся формою. Ідеї та запитання також можна залишати в Issues, а уточнення до наявного звернення краще додавати в його коментарях. Можна писати англійською, російською або українською.

## Автори й ліцензія

**Порт на 1.21.1 і випуск збірок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Початкове ядро:** [Soulshale](https://github.com/hthoene/soulshale), автор [Hannes Thöne (@hthoene)](https://github.com/hthoene) та [учасники проєкту](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom — незалежне перенесення на 1.21.1, а не офіційний випуск Soulshale.

[Офіційний сайт](https://soulshale.org/) · [Документація](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Початкова ревізія `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Ліцензія Apache-2.0](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Оригінальний NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Умови поширення JAR](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SHALEBLOOM.md)

[Сфера дії ліцензій](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Умови вихідного коду](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md) — лише для власних змін, права на які належать Noxar; права за Apache-2.0 зберігаються.

Неофіційний проєкт. Не пов’язаний із Mojang чи Microsoft і не схвалений ними.


<sub>Під час розробки Shalebloom використовувалися інструменти ШІ.</sub>
