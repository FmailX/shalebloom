<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверное ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовность JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg?status=beta73" width="520" alt="Готовность JAR"></a></p>

<sub>Linux Beta .73: кандидат собран и проверен. Нагрузочные тесты и разрешение на публикацию ещё впереди. Процент — оценка технического прогресса.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Сообщить об ошибке" src="https://img.shields.io/badge/%D0%A1%D0%BE%D0%BE%D0%B1%D1%89%D0%B8%D1%82%D1%8C%20%D0%BE%D0%B1%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BA%D0%B5-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список ошибок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Релизы" src="https://img.shields.io/badge/%D0%A0%D0%B5%D0%BB%D0%B8%D0%B7%D1%8B-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Поддержать на Boosty" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B4%D0%B4%D0%B5%D1%80%D0%B6%D0%B0%D1%82%D1%8C%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Связаться в Discord" src="https://img.shields.io/badge/%D0%A1%D0%B2%D1%8F%D0%B7%D0%B0%D1%82%D1%8C%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Linux Beta в двух словах

Серверное ядро на Rust для **Minecraft: Java Edition 1.21.1** на **Linux x86‑64**. Для запуска `java -jar server.jar` нужна **Java 21**. Java-плагины работают частично через дополнительный слой совместимости.

### Запуск и память

<p align="center"><img src="https://raw.githubusercontent.com/FmailX/shalebloom/main/benchmark-comparison.ru.png" width="900" alt="Сравнение Shalebloom .73, Paper и Spigot: первый чанк при первом запуске и перезапуске, память после перезапуска"></p>

Три прогона на ядро и режим, один клиент, без серверных плагинов. TPS под многопользовательской нагрузкой здесь не измерялся. [Полное сравнение и методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.ru.md).

### Сборка и сохранение мира

<p align="center"><img src="https://raw.githubusercontent.com/FmailX/shalebloom/main/development-test-beta73.png" width="900" alt="Первый запуск и проверка сундука в реальных логах .73"></p>

Реальные логи Linux Beta .73: первый запуск, вход клиента и проверка содержимого сундука после перезапуска. Это фрагменты логов, а не скриншоты игры. [Подробности проверки и обе карточки разработки](https://github.com/FmailX/shalebloom/blob/main/DEVELOPMENT.md).

## Что такое Shalebloom?

Shalebloom — самостоятельный сервер для многопользовательских миров **Minecraft: Java Edition 1.21.1 на Linux (x86-64)**. Это перенос [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер поновее, который просто пускает игроков со старым клиентом. В этом репозитории можно следить за разработкой, сообщать об ошибках и скачивать проверенные сборки, когда они выйдут.

**Ядро сервера** принимает подключения, обновляет игровой мир каждый тик, генерирует чанки и сохраняет мир. У Shalebloom ядро написано на Rust и компилируется в исполняемый файл Linux. В `server.jar` упакованы ядро и Java-загрузчик, поэтому команда запуска остаётся привычной: `java -jar server.jar`. Java Edition — это издание игры, а не язык, на котором написано ядро.

### Зачем Rust?

- **Контроль над памятью.** Ядро управляет памятью через [систему владения Rust](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), без сборщика мусора.
- **Возможности для оптимизации.** Нативный код и контроль над размещением данных помогают точечно оптимизировать расход памяти, загрузку чанков и время тика. Меньший расход ОЗУ и более ровные тики — цели, а не измеренные преимущества перед Paper.
- **Совместимость проверяем отдельно.** Формат JAR не делает Shalebloom готовой заменой Paper или Spigot. Перенос миров и работа Java-плагинов требуют отдельных проверок и пока не гарантированы.

> [!NOTE]
> **В разработке.** Сборки пока не опубликованы для скачивания. Не запускайте экспериментальные сборки на рабочем сервере или на оригинале мира.

## Кратко о проекте

| Параметр | Цель |
| :--- | :--- |
| Версия игры | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативная реализация на **Rust** |
| Формат поставки | `server.jar` для запуска на Linux |
| Статус | Проверки перед релизом ещё не завершены |

## Загрузки

Проверенные сборки и контрольные суммы SHA-256 появятся в разделе [Releases](https://github.com/FmailX/shalebloom/releases). Пока ничего не опубликовано.

## Что проверяем

- Запуск сервера через `java -jar`.
- Подключение клиента 1.21.1 и игру в тестовом мире.
- Сохранение и повторное открытие мира после перезапуска без непреднамеренного обновления формата.
## Производительность

Linux x86-64, Java Edition 1.21.1, один клиент, без серверных плагинов. Медианы трёх прогонов для каждого ядра и режима.

| Ядро | Первый чанк, холодный | Первый чанк, повторный | RSS после перезапуска |
| :--- | ---: | ---: | ---: |
| **Shalebloom .73 (кандидат Linux Beta)** | 36,38 с | 1,20 с | 205 МиБ |
| Paper 1.21.1 (133) | 51,35 с | 21,90 с | 1 037 МиБ |
| Spigot 1.21.1 (4344) | 35,28 с | 22,43 с | 699 МиБ |

Shalebloom .73 потреблял меньше памяти и быстрее перезапускался в этом сценарии. При холодном запуске Spigot был немного быстрее. Это не тест TPS или многопользовательской нагрузки.

[Полное сравнение, карточки и методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.ru.md)

## Возможности и плагины (бета)

Нативное ядро для Linux x86-64 рассчитано на Minecraft: Java Edition 1.21.1. Проверены вход клиента и загрузка чанков, сохранение мира, существ и сундуков, отдельные действия с блоками и сценарии переноса мира. Это не гарантия полного совпадения с Vanilla.

- **Нативные плагины:** библиотеки Linux под ABI Soulshale. Rust поддерживается, но не обязателен; бинарный плагин должен подходить по архитектуре и ABI. Плагины от других Rust-ядер сами по себе не совместимы.
- **Java-плагины Bukkit/Spigot/Paper:** запускаются через отдельный слой совместимости Open Bukkit Layer, а не напрямую в Rust-ядре. Для загрузчика Shalebloom нужна Java 21, для закреплённого слоя 0.1.37 — Java 25. Слой не входит в JAR. Совместимость зависит от плагина, особенно если он обращается к внутренним классам Paper или Minecraft (NMS).
- **Что проверено:** LuckPerms и базовые операции WorldEdit с адаптером тестировались на более ранней сборке, но не перепроверены на этой. Сравнение производительности проведено без плагинов. Windows и моды Fabric/NeoForge в эту бету не входят.

[Архитектура плагинов в документации Soulshale](https://docs.soulshale.org/how-soulshale-works/plugins)

## Обратная связь

Для воспроизводимых ошибок используйте форму. Идеи и вопросы тоже можно оставлять в Issues, а уточнения по существующему обращению лучше писать в его комментариях. Можно писать на английском, русском или украинском.

## Авторы и лицензия

**Порт на 1.21.1 и выпуск сборок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходное ядро:** [Soulshale](https://github.com/hthoene/soulshale) ([официальный сайт](https://soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J)), лицензия [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). В релизе сохраняются применимые уведомления исходного проекта.

[Условия распространения JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

Неофициальный проект. Не связан с Mojang или Microsoft и не одобрен ими.


<sub>При разработке Shalebloom использовались инструменты ИИ.</sub>
