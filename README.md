<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверне ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовність JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/893c010216654def4cb883698208cf9397a403b9/jar-progress.svg" width="520" alt="Готовність JAR"></a></p>

<sub>Рахуємо перевірені етапи, а не обсяг коду. Зараз триває фінальна перевірка збірки.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · Українська</p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Повідомити про помилку" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B2%D1%96%D0%B4%D0%BE%D0%BC%D0%B8%D1%82%D0%B8%20%D0%BF%D1%80%D0%BE%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BA%D1%83-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список помилок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Випуски" src="https://img.shields.io/badge/%D0%92%D0%B8%D0%BF%D1%83%D1%81%D0%BA%D0%B8-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Підтримати на Boosty" src="https://img.shields.io/badge/%D0%9F%D1%96%D0%B4%D1%82%D1%80%D0%B8%D0%BC%D0%B0%D1%82%D0%B8%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Зв’язатися в Discord" src="https://img.shields.io/badge/%D0%97%D0%B2%E2%80%99%D1%8F%D0%B7%D0%B0%D1%82%D0%B8%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Що таке Shalebloom?

Shalebloom — самостійний сервер для багатокористувацьких світів **Minecraft: Java Edition 1.21.1 на Linux (x86-64)**. Це перенесення [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер новішої версії, який лише приймає гравців зі старим клієнтом. У цьому репозиторії можна стежити за розробкою, повідомляти про помилки й завантажувати перевірені збірки, коли вони вийдуть.

**Ядро сервера** приймає підключення, оновлює ігровий світ кожного тіку, генерує чанки та зберігає світ. У Shalebloom ядро написане на Rust і компілюється у виконуваний файл Linux. У `server.jar` запаковано ядро й Java-завантажувач, тому команда запуску залишається звичною: `java -jar server.jar`. Java Edition — це видання гри, а не мова, якою написане ядро.

### Навіщо Rust?

- **Контроль над пам’яттю.** Ядро керує пам’яттю через [систему володіння Rust](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), без збирача сміття.
- **Можливості для оптимізації.** Нативний код і контроль над розміщенням даних дають змогу оптимізувати використання пам’яті, завантаження чанків і тривалість тіку. Менше використання оперативної пам’яті та рівніші тіки — цілі, а не виміряні переваги над Paper.
- **Сумісність перевіряємо окремо.** Формат JAR не робить Shalebloom готовою заміною Paper чи Spigot. Перенесення світів і робота Java-плагінів потребують окремих перевірок і поки не гарантовані.

> [!NOTE]
> **У розробці.** Збірки для завантаження ще не опубліковано. Не запускайте експериментальні збірки на робочому сервері чи на оригіналі світу.

## Коротко про проєкт

| Параметр | Мета |
| :--- | :--- |
| Версія гри | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативна реалізація на **Rust** |
| Формат постачання | `server.jar` для запуску на Linux |
| Стан | Перевірки перед випуском ще не завершено |

## Завантаження

Перевірені збірки та контрольні суми SHA-256 з’являться в розділі [Releases](https://github.com/FmailX/shalebloom/releases). Поки нічого не опубліковано.

## Що перевіряємо

- Запуск сервера через `java -jar`.
- Підключення клієнта 1.21.1 і гру в тестовому світі.
- Збереження й повторне відкриття світу після перезапуску без ненавмисного оновлення формату.
## Продуктивність

Linux x86-64, Minecraft 1.21.1, один клієнт, без серверних плагінів. Медіани трьох запусків на ядро.

| Ядро | До входу у світ | Пам’ять (PSS) |
| :--- | ---: | ---: |
| **Shalebloom Preview 6** | 3,75 с | 221,2 МіБ |
| Paper 1.21.1 (133) | 20,41 с | 943,8 МіБ |
| Spigot 1.21.1 (4344) | 19,92 с | 697,5 МіБ |

У цьому тесті Preview 6 швидше пускав у світ і використовував менше пам’яті. За рідкісними довгими тіками у спокійній сцені Shalebloom поступився обом: **21,1 мс** за P95 проти **7,8 мс** у Paper та **7,6 мс** у Spigot.

[Повний звіт, окремі вимірювання та методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.md)

## Зворотний зв’язок

Для відтворюваних помилок скористайтеся формою. Ідеї та запитання також можна залишати в Issues, а уточнення до наявного звернення краще додавати в його коментарях. Можна писати англійською, російською або українською.

## Автори й ліцензія

**Порт на 1.21.1 і випуск збірок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Початкове ядро:** [Soulshale](https://github.com/hthoene/soulshale) ([офіційний сайт](https://soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J)), ліцензія [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). У випуску буде збережено відповідні повідомлення початкового проєкту.

[Умови поширення JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

Неофіційний проєкт. Не пов’язаний із Mojang чи Microsoft і не схвалений ними.


<sub>Під час розробки Shalebloom використовувалися інструменти ШІ.</sub>
