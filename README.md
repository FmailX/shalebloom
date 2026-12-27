<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/ru">← Все версии Minecraft</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/banner.ru.svg" width="100%" alt="Shalebloom: серверное ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовность выпуска Beta для Linux и Windows</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/jar-progress.svg?status=published-beta-0.2.3-beta" width="520" alt="Готовность выпуска Beta для Linux и Windows"></a></p>

<sub>Shalebloom 0.2.3-beta опубликована 27 декабря 2026 года для Linux и Windows. 100% означает завершённый этап выпуска Beta, а не полную совместимость с Vanilla и всеми плагинами.</sub>

> [!WARNING]
> **Область безопасности WorldGuard:** 7.0.12 не обеспечивал корректную защиту регионов на 0.2.1-beta и неисправленной 0.2.2-beta. В Shalebloom 0.2.3-beta встроено точное автоматическое исправление; Linux прошёл все семь проверок до и после перезапуска (14/14), а известный небезопасный набор без исправления отклонён до подключения клиентов. Отдельные испытания регионов на Windows и неизвестные конфигурации не проверены. Не используйте экспериментальную Beta для рабочей защиты доступа. См. [сведения о совместимости](COMPATIBILITY.md).
> **Известная игровая проблема:** пшеница может исчезать на увлажнённой пашне; воспроизведено на 0.2.2-beta и 0.2.3-beta. Исправление готовится отдельно.


<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/branding/shalebloom-icon.png" width="104" alt="Иконка Shalebloom"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white">&nbsp; <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft%201.21.1-286B56?style=flat">&nbsp; <img alt="Linux x86-64" src="https://img.shields.io/badge/Linux%20x86--64-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64" src="https://img.shields.io/badge/Windows%20x64-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Сообщить об ошибке" src="https://img.shields.io/badge/%D0%A1%D0%BE%D0%BE%D0%B1%D1%89%D0%B8%D1%82%D1%8C%20%D0%BE%D0%B1%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BA%D0%B5-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список ошибок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Релизы" src="https://img.shields.io/badge/%D0%A0%D0%B5%D0%BB%D0%B8%D0%B7%D1%8B-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Поддержать на Boosty" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B4%D0%B4%D0%B5%D1%80%D0%B6%D0%B0%D1%82%D1%8C%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Связаться в Discord" src="https://img.shields.io/badge/%D0%A1%D0%B2%D1%8F%D0%B7%D0%B0%D1%82%D1%8C%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

## Beta: краткий обзор

Ядро на Rust для **Minecraft: Java Edition 1.21.1** на **Linux x86-64 и Windows x64**. Единый JAR, Java 21+. Поддержка Java-плагинов частичная и требует отдельного слоя совместимости.

<p align="center"><a name="performance-showcase"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/startup.ru.png" width="1000" alt="Shalebloom Beta Linux startup benchmark"></a></p>

<p align="center"><a name="performance-animation"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/performance-loop-02.ru.webp" width="960" alt="Shalebloom Beta Linux benchmark animation"></a></p>

Графики сравнивают Linux-замеры кроссплатформенного ядра. Совместимость Windows проверена отдельно, измерения производительности Windows не заявлены.

[Полное сравнение и методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.ru.md) · [Разработка и проверки](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md)

## Что такое Shalebloom?

Shalebloom — самостоятельный сервер для многопользовательских миров **Minecraft: Java Edition 1.21.1 на Linux x86-64 и Windows x64**. Это перенос [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1, а не сервер поновее, который просто пускает игроков со старым клиентом. В этом репозитории можно следить за разработкой, сообщать об ошибках и скачать опубликованную Beta.

**Ядро сервера** принимает подключения, обновляет игровой мир каждый тик, генерирует чанки и сохраняет мир. У Shalebloom ядро написано на Rust и компилируется в нативные исполняемые файлы Linux и Windows. В `server.jar` упакованы ядро и Java-загрузчик, поэтому команда запуска остаётся привычной: `java -jar server.jar`. Java Edition — это издание игры, а не язык, на котором написано ядро.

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
| Формат поставки | Единый `server.jar` для Linux и Windows |
| Статус | [Публичная Beta 0.2.3-beta](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · Pre-release |

## Загрузки

[Скачать Beta для Linux и Windows (JAR)](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta.jar) · [SHA256SUMS](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/SHA256SUMS) · [Описание релиза и установка](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) · [Журнал изменений](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/CHANGELOG.ru.md)

[Исходники нативного порта (патч)](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/README.ru.md) · [Условия исходников](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md)

Патч нативного кода открыт для изучения. Не все отдельные исходники Java-загрузчика пока включены; полной воспроизводимой сборки JAR не заявляем.

**0.2.3-beta:** Встроены точные автоматические исправления WorldGuard 7.0.12/CoreProtect CE 23.0 и отказ от запуска известной небезопасной конфигурации WorldGuard. Linux: защита регионов 14/14, CoreProtect 10/10, QuickShop 12/12 до и после перезапуска; Windows: запуск QuickShop и сетевые проверки прошли. Оптимизированы повторная проверка кеша метаданных и обработка признаков случайных тиков; листву, траву и лаву проверили парно с предыдущей версией. См. [описание релиза](https://github.com/FmailX/shalebloom/releases/tag/v0.2.3-beta) и [соответствующие исходники](https://github.com/FmailX/shalebloom/releases/download/v0.2.3-beta/Shalebloom-0.2.3-beta-source.tar.gz). Новых сравнительных замеров нет.

**0.2.1-beta:** Исправлена совместимость официальных WorldEdit Bukkit 7.3.8 и 7.3.9 с Open Bukkit Layer 0.1.37. Проверенный отдельный адаптер устанавливается автоматически при разрешённом автообновлении и автоустановке. Пользовательские адаптеры и данные миров сохраняются. Проверено на Linux и настоящей Windows 11.

**0.2.0-beta:** один JAR для Linux и Windows x64. Проверка целостности нативного файла, исправлены пути Windows с пробелами и Unicode. При наличии плагинов Windows устанавливает отдельный проверенный GNU-адаптер Open Bukkit Layer. Перед обновлением остановите сервер и создайте резервную копию.

> [!WARNING]
> **Smart App Control в Windows:** если он включён, неподписанный нативный компонент может быть заблокирован; в нашем тесте ядро не запускалось. BAT-файл не обходит эту блокировку. При блокировке используйте Linux или дождитесь доверенной подписи. Не отключайте системную защиту ради ядра.

### Запуск через start.bat (Java 21+)
Переименуйте скачанный JAR в `server.jar` и создайте рядом файл `start.bat`:
```bat
@echo off
cd /d "%~dp0"
java -jar server.jar nogui
pause
```

Linux: `java -jar server.jar nogui`. При первом запуске нужные официальные файлы 1.21.1 загружаются напрямую с серверов Mojang и подготавливается локальный кэш. Прочитайте EULA Minecraft и примите её, только если согласны. Используйте непривилегированного пользователя. Для Bukkit-плагинов требуется Java 25+ и отдельный Open Bukkit Layer.

**Экспериментальная подготовка кэша при первом запуске (Linux, необязательно).** На машине с достаточным запасом свободной памяти можно попробовать `java -Dshalebloom.cache.parallel=true -jar server.jar nogui` для первого запуска. Загрузчик использует не более двух рабочих потоков подготовки, только если Java видит не менее четырёх процессоров и 3 ГиБ общей оперативной памяти; это не гарантия наличия свободной памяти. По умолчанию режим выключен. Для уже готового кэша или машины с ограниченной памятью оставьте обычную команду. Ускорение не гарантируется, производительность на Windows не подтверждена.

### Рекомендации по оперативной памяти (Linux и Windows)

По умолчанию Shalebloom автоматически подстраивает использование памяти нативного ядра. Начните с обычной команды запуска выше. Если сервер делит компьютер с другими программами, можно задать **бюджет памяти ядра** в МиБ вместо привычных для Paper параметров Java.

**Windows — start.bat (пример: бюджет 4 ГиБ):**
```bat
@echo off
cd /d "%~dp0"
set "SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096"
java -jar server.jar nogui
pause
```

**Linux — терминал (такой же бюджет):**
```bash
SOULSHALE_PERFORMANCE__BUDGET__MEMORY=4096 java -jar server.jar nogui
```

Либо измените существующий раздел `[performance.budget]` в `soulshale.toml` (не создавайте второй такой раздел) и перезапустите сервер:
```toml
[performance.budget]
memory = 4096
```

| Рекомендуемый бюджет сервера | Сценарий для начала |
| :--- | :--- |
| 2048 МиБ (2 ГиБ) | Небольшой тестовый сервер или мир, желательно без Java-плагинов |
| 4096 МиБ (4 ГиБ) | Небольшой сервер с плагинами или большим числом активных чанков |
| 8192 МиБ (8 ГиБ) и больше | Более тяжёлые миры, исследование карты или несколько плагинов |

Это ориентиры для настройки, а не измеренные минимальные требования или гарантии количества игроков. Оставляйте свободную ОЗУ для ОС, других программ, подготовки при первом запуске и JVM. Например, на компьютере с 8 ГиБ общей ОЗУ начните с бюджета 4 ГиБ, если запущены другие сервисы. При нехватке памяти уменьшите дальность прорисовки и симуляции.

> [!IMPORTANT]
> Бюджет определяет размер нативных кешей, но **не является жёстким лимитом или заранее выделенной памятью**. Параметры `-Xms` и `-Xmx` перед `-jar` влияют на JVM загрузчика, а не на ядро Rust или отдельную JVM Open Bukkit Layer. При использовании Java-плагинов оставляйте дополнительный запас и при необходимости настройте JVM самого слоя. Проверяйте строку `Hardware: ... budget ...` при запуске и реальное потребление памяти под нагрузкой. Для строгого ограничения всей группы процессов используйте настройки хостинга или ограничения ОС/контейнера.

[Справочник конфигурации Soulshale (базовая ревизия)](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/docs/configuration.md#performancebudget)

## Что проверяем

- Запуск сервера через `java -jar`.
- Подключение клиента 1.21.1 и игру в тестовом мире.
- Сохранение и повторное открытие мира после перезапуска без непреднамеренного обновления формата.
## Производительность

**Linux-замеры кроссплатформенной сборки 0.2.0-beta QA4:** 18 запусков и 3 нагрузочных теста за одну сессию, AMD EPYC 9V45, 4 логических CPU, 9967 МиБ ОЗУ, Java 21, без плагинов. Исполняемые компоненты JAR 0.2.0-beta совпадали; обновлена только документация. Это не сравнение производительности Windows.

| Ядро | Первый чанк (холодный) | Первый чанк (повторный) | RSS при повторном | RSS, 64 жителя | Тики/с |
| :--- | ---: | ---: | ---: | ---: | ---: |
| Shalebloom Beta | 105,32 с | 2,06 с | 204 МиБ | 151 МиБ | 20,01 |
| Paper 1.21.1 (133) | 108,67 с | 41,42 с | 991 МиБ | 1320 МиБ | 20,31 |
| Spigot 1.21.1 (4344) | 81,58 с | 40,32 с | 648 МиБ | 781 МиБ | 18,11 |

Значения выше 20 отражают догоняющие тики и погрешность замера, не устойчивый TPS выше 20. Результаты относятся только к проверенному сценарию; первый запуск медленнее Spigot.

[Полное сравнение и методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.ru.md)

## Возможности и плагины (бета)

Нативное ядро для Linux x86-64 и Windows x64 рассчитано на Minecraft: Java Edition 1.21.1. Проверены вход клиента и загрузка чанков, сохранение мира, существ и сундуков, отдельные действия с блоками и сценарии переноса мира. Это не гарантия полного совпадения с Vanilla.

**Версии клиентов:** Родное подключение Java рассчитано на Minecraft 1.21.1 (протокол 767). Изолированные TCP-тесты опубликованного JAR 0.2.1-beta подтвердили вход и получение первого чанка для протоколов 47, 340, 766, 767 и 768 через отдельный Velocity + ViaVersion/ViaBackwards/ViaRewind. Прямая инициализация Bukkit Via не прошла. Встроенный перевод отключён; полная совместимость механик и защита от всех видов дюпа не подтверждены. [Результаты и ограничения](COMPATIBILITY.md).

**Необязательный эксперимент (27 декабря, только исходники):** [визуальная замена 28 проверенных кубов камнем](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/stone-fallback/README.ru.md). Отдельный закреплённый ViaBackwards прокси отображает отсутствующие блоки камнем, не заменяя предметы или реальные блоки на сервере. 33 состояния проверены одновременно на реальных клиентах протоколов 1.8, 1.12.2, 1.16.5, 1.19.3 и 1.21.1; доступные состояния и новые чанки 1.8/1.12.2 корректны. Установка в выживании, повторные действия, выбрасывание и подбор сохранили исходные предметы в проверенных сценариях. Универсальная совместимость не заявлена; нового JAR нет.


**Обновление исходников:** [Исправление политики протокола 767 и результаты тестирования](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1/source/native-767-maintenance#русский) (исходники; опубликованный JAR не изменён).

- **Нативные плагины:** библиотеки Linux и DLL Windows под ABI Soulshale. Rust поддерживается, но не обязателен; бинарный плагин должен подходить по архитектуре и ABI. Плагины от других Rust-ядер сами по себе не совместимы.
- **Java-плагины Bukkit/Spigot/Paper:** запускаются через отдельный слой совместимости Open Bukkit Layer, а не напрямую в Rust-ядре. Для загрузчика Shalebloom нужна Java 21, для закреплённого слоя 0.1.37 — Java 25+. Слой не входит в JAR. Совместимость зависит от плагина, особенно если он обращается к внутренним классам Paper или Minecraft (NMS).
- **Что проверено:** LuckPerms 5.5.71 и WorldEdit 7.3.9 (set/undo, ориентация блоков) повторно проверены на точной Beta 0.1.0-beta.1 с отдельным исправленным адаптером Open Bukkit Layer на Java 27. На QA4 дополнительно проверены LuckPerms 5.5.71 на реальной Windows, автоустановка локального GNU-архива, отказ от повреждённого архива и сохранение прав после перезапуска. Общая совместимость плагинов и Fabric/NeoForge не заявлены.

[Архитектура плагинов в документации Soulshale](https://docs.soulshale.org/how-soulshale-works/plugins)

## Обратная связь

Для воспроизводимых ошибок используйте форму. Идеи и вопросы тоже можно оставлять в Issues, а уточнения по существующему обращению лучше писать в его комментариях. Можно писать на английском, русском или украинском.

## Авторы и лицензия

**Порт на 1.21.1 и выпуск сборок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходное ядро:** [Soulshale](https://github.com/hthoene/soulshale), автор [Hannes Thöne (@hthoene)](https://github.com/hthoene) и [участники проекта](https://github.com/hthoene/soulshale/graphs/contributors). Shalebloom — независимый перенос на 1.21.1, а не официальный релиз Soulshale.

[Официальный сайт](https://soulshale.org/) · [Документация](https://docs.soulshale.org/) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Исходная ревизия `f0914e9`](https://github.com/hthoene/soulshale/commit/f0914e99e1509e4eb594141b0d664f8052a58183) · [Лицензия Apache-2.0](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Оригинальный NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

[Условия распространения JAR](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SHALEBLOOM.md)

[Область действия лицензий](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Условия исходников](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md) — только для собственных изменений, права на которые принадлежат Noxar; права по Apache-2.0 сохраняются.

Неофициальный проект. Не связан с Mojang или Microsoft и не одобрен ими.


<sub>При разработке Shalebloom использовались инструменты ИИ.</sub>
