<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверное ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовность выпуска Linux Beta</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg?status=published-beta-0.1.1-beta" width="520" alt="Готовность выпуска Linux Beta"></a></p>

<sub>Linux Beta 0.1.1-beta опубликована 24 декабря 2026 года. 100% означает завершённый этап выпуска Beta, а не полную совместимость с Vanilla и всеми плагинами.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Сообщить об ошибке" src="https://img.shields.io/badge/%D0%A1%D0%BE%D0%BE%D0%B1%D1%89%D0%B8%D1%82%D1%8C%20%D0%BE%D0%B1%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BA%D0%B5-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список ошибок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Релизы" src="https://img.shields.io/badge/%D0%A0%D0%B5%D0%BB%D0%B8%D0%B7%D1%8B-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Поддержать на Boosty" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B4%D0%B4%D0%B5%D1%80%D0%B6%D0%B0%D1%82%D1%8C%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Связаться в Discord" src="https://img.shields.io/badge/%D0%A1%D0%B2%D1%8F%D0%B7%D0%B0%D1%82%D1%8C%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Linux Beta: краткий обзор

Ядро на Rust для **Minecraft: Java Edition 1.21.1** на **Linux x86‑64**. Серверный JAR запускается через **Java 21**. Поддержка Java-плагинов частичная и требует дополнительного слоя совместимости.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/showcase.ru.svg" width="1000" alt="Shalebloom Beta performance"></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/current/performance-loop-smooth.ru.webp" width="960" alt="Анимированное сравнение производительности"></a></p>

На карточках — запуск и память; отдельный сценарий с 64 жителями измеряет ход тиков, ОЗУ и CPU.

[Подробное сравнение и методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.ru.md) · [Логи сборки и сохранения мира](https://github.com/FmailX/shalebloom/blob/main/DEVELOPMENT.md)

## Что такое Shalebloom?

Shalebloom — самостоятельный сервер для многопользовательских миров **Minecraft: Java Edition 1.21.1 на Linux (x86-64)**. Это перенос [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер поновее, который просто пускает игроков со старым клиентом. В этом репозитории можно следить за разработкой, сообщать об ошибках и скачать опубликованную Beta.

**Ядро сервера** принимает подключения, обновляет игровой мир каждый тик, генерирует чанки и сохраняет мир. У Shalebloom ядро написано на Rust и компилируется в исполняемый файл Linux. В `server.jar` упакованы ядро и Java-загрузчик, поэтому команда запуска остаётся привычной: `java -jar server.jar`. Java Edition — это издание игры, а не язык, на котором написано ядро.

### Зачем Rust?

- **Контроль над памятью.** Ядро управляет памятью через [систему владения Rust](https://doc.rust-lang.org/book/ch04-00-understanding-ownership.html), без сборщика мусора.
- **Возможности для оптимизации.** Нативный код и контроль над размещением данных помогают точечно оптимизировать расход памяти, загрузку чанков и время тика. Меньший расход ОЗУ подтверждён в приведённых сценариях; общая стабильность тиков и вместимость ещё не установлены.
- **Совместимость проверяем отдельно.** Формат JAR не делает Shalebloom готовой заменой Paper или Spigot. Перенос миров и работа Java-плагинов требуют отдельных проверок и пока не гарантированы.

> [!NOTE]
> **Публичная Beta.** Экспериментальная сборка для отдельных тестовых серверов и копий миров. Вход графического клиента с авторизацией Microsoft и подписанный чат отдельно не подтверждены. Не предназначена для рабочих серверов.

## Кратко о проекте

| Параметр | Цель |
| :--- | :--- |
| Версия игры | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативная реализация на **Rust** |
| Формат поставки | `server.jar` для запуска на Linux |
| Статус | [Публичная Beta 0.1.1-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · Pre-release |

## Загрузки

[Скачать Linux Beta (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/Shalebloom-0.1.1-beta-Linux.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.1.1-beta/SHA256SUMS) · [Описание релиза и установка](https://github.com/FmailX/shalebloom/releases/tag/v0.1.1-beta) · [Журнал изменений](https://github.com/FmailX/shalebloom/blob/main/CHANGELOG.ru.md)

[Исходники нативного порта (патч)](https://github.com/FmailX/shalebloom/blob/main/source/README.ru.md) · [Условия исходников](https://github.com/FmailX/shalebloom/blob/main/source/SOURCE-TERMS.md)

Патч нативного кода открыт для изучения. Не все отдельные исходники Java-загрузчика пока включены; полной воспроизводимой сборки JAR не заявляем.

**0.1.1-beta:** сокращает дублирование предупреждений о перегрузке без изменения планировщика тиков и формата мира. Перед заменой JAR остановите сервер и создайте резервную копию мира. В отчёте ниже приведены замеры предыдущей сборки 0.1.0-beta.2, а не этого обновления.

Linux x86-64, Java 21+. При первом запуске нужные официальные файлы Minecraft 1.21.1 загружаются напрямую с серверов Mojang, подготавливаются локальные отчёты. В новой папке запустите `java -jar Shalebloom-0.1.1-beta-Linux.jar nogui`. Прочитайте EULA Minecraft и примите её, если согласны. Используйте непривилегированного пользователя.

## Что проверяем

- Запуск сервера через `java -jar`.
- Подключение клиента 1.21.1 и игру в тестовом мире.
- Сохранение и повторное открытие мира после перезапуска без непреднамеренного обновления формата.
## Производительность

Проверенная сборка: Shalebloom 0.1.0-beta.2; 18 запусков в одной виртуальной сессии, 3 нагрузочных прогона вместе после восстановления на совпадающей конфигурации: **AMD EPYC 9V45 96-Core Processor**, четыре выделенных логических CPU (0,1,2,3), 9967 МиБ ОЗУ, Java 21. Без плагинов; один протокольный клиент. Подробности в методике.

| Ядро | Первый чанк (холодный) | Первый чанк (повторный) | RSS при повторном | RSS, 64 жителя | Тики/с |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Beta | 83,01 с | 1,03 с | 204 МиБ | 172 МиБ | 20,00 |
| Paper 1.21.1 (133) | 76,65 с | 35,57 с | 986 МиБ | 1047 МиБ | 18,98 |
| Spigot 1.21.1 (4344) | 65,07 с | 32,96 с | 647 МиБ | 991 МиБ | 20,02 |

Наблюдаемое продвижение игрового времени может слегка превышать 20 из-за компенсации отставания и дискретного измерения; это не устойчивые TPS выше 20.

Результаты относятся только к проверенным сценариям, а не гарантируют превосходство, максимальный онлайн или полную совместимость.

[Полное сравнение и методика](https://github.com/FmailX/shalebloom/blob/main/BENCHMARKS.ru.md)

## Возможности и плагины (бета)

Нативное ядро для Linux x86-64 рассчитано на Minecraft: Java Edition 1.21.1. Проверены вход клиента и загрузка чанков, сохранение мира, существ и сундуков, отдельные действия с блоками и сценарии переноса мира. Это не гарантия полного совпадения с Vanilla.

- **Нативные плагины:** библиотеки Linux под ABI Soulshale. Rust поддерживается, но не обязателен; бинарный плагин должен подходить по архитектуре и ABI. Плагины от других Rust-ядер сами по себе не совместимы.
- **Java-плагины Bukkit/Spigot/Paper:** запускаются через отдельный слой совместимости Open Bukkit Layer, а не напрямую в Rust-ядре. Для загрузчика Shalebloom нужна Java 21, для закреплённого слоя 0.1.37 — Java 25+. Слой не входит в JAR. Совместимость зависит от плагина, особенно если он обращается к внутренним классам Paper или Minecraft (NMS).
- **Что проверено:** LuckPerms 5.5.71 и WorldEdit 7.3.9 (set/undo, ориентация блоков) повторно проверены на точной Beta 0.1.0-beta.1 с отдельным исправленным адаптером Open Bukkit Layer на Java 27. Общая совместимость плагинов, Windows и Fabric/NeoForge не заявлены.

[Архитектура плагинов в документации Soulshale](https://docs.soulshale.org/how-soulshale-works/plugins)

## Обратная связь

Для воспроизводимых ошибок используйте форму. Идеи и вопросы тоже можно оставлять в Issues, а уточнения по существующему обращению лучше писать в его комментариях. Можно писать на английском, русском или украинском.

## Авторы и лицензия

**Порт на 1.21.1 и выпуск сборок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходное ядро:** [Soulshale](https://github.com/hthoene/soulshale), автор [Hannes Thöne (@hthoene)](https://github.com/hthoene) и [участники проекта](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom — независимый перенос на 1.21.1, а не официальный релиз Soulshale.

[Официальный сайт](https://soulshale.org/) · [Документация](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Исходная ревизия `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Лицензия Apache-2.0](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Оригинальный NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Условия распространения JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

[Область действия лицензий](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SCOPE.md) · [Условия исходников](https://github.com/FmailX/shalebloom/blob/main/source/SOURCE-TERMS.md) — только для собственных изменений, права на которые принадлежат Noxar; права по Apache-2.0 сохраняются.

Неофициальный проект. Не связан с Mojang или Microsoft и не одобрен ими.


<sub>При разработке Shalebloom использовались инструменты ИИ.</sub>
