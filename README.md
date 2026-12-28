<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/ru">← Все версии Minecraft</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/banner.ru.svg" width="100%" alt="Shalebloom Minecraft 1.12.2"></a></p>

<p align="center"><strong>Готовность к выпуску Beta</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/jar-progress.svg?status=qa81" width="520" alt="33% — 4/12 milestones"></a></p>

<p align="center"><sub>33% = 4 из 12 определённых этапов разработки пройдены на проверенном базовом уровне (25 декабря 2026 г.). Этапы равновесны; это не процент полной игровой совместимости и не дата релиза.</sub></p>

<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition 1.12.2</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft 1.12.2" src="https://img.shields.io/badge/Minecraft%201.12.2-286B56?style=flat"> <img alt="В разработке" src="https://img.shields.io/badge/%D0%A1%D1%82%D0%B0%D1%82%D1%83%D1%81-%D0%92%20%D1%80%D0%B0%D0%B7%D1%80%D0%B0%D0%B1%D0%BE%D1%82%D0%BA%D0%B5-D5A126?style=flat">&nbsp; <img alt="Linux x86-64 (план)" src="https://img.shields.io/badge/Linux%20x86--64%20(%D0%BF%D0%BB%D0%B0%D0%BD)-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64 (план)" src="https://img.shields.io/badge/Windows%20x64%20(%D0%BF%D0%BB%D0%B0%D0%BD)-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Сообщить об ошибке" src="https://img.shields.io/badge/%D0%A1%D0%BE%D0%BE%D0%B1%D1%89%D0%B8%D1%82%D1%8C%20%D0%BE%D0%B1%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BA%D0%B5-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список ошибок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BE%D1%88%D0%B8%D0%B1%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Релизы проекта" src="https://img.shields.io/badge/%D0%A0%D0%B5%D0%BB%D0%B8%D0%B7%D1%8B%20%D0%BF%D1%80%D0%BE%D0%B5%D0%BA%D1%82%D0%B0-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Поддержать на Boosty" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B4%D0%B4%D0%B5%D1%80%D0%B6%D0%B0%D1%82%D1%8C%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Связаться в Discord" src="https://img.shields.io/badge/%D0%A1%D0%B2%D1%8F%D0%B7%D0%B0%D1%82%D1%8C%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

> [!IMPORTANT]
> **В разработке.** Публичного JAR и исходников версии 1.12.2 пока нет. Приватный тестовый сервер не предназначен для эксплуатации.

## О порте

Shalebloom разрабатывает независимый нативный порт на Rust для Minecraft: Java Edition 1.12.2 на основе Soulshale. Цель — собственный протокол, механики и формат миров старой версии, а не прокси, который только разрешает вход старых клиентов. Опубликованная Beta 1.21.1 остаётся отдельной веткой.

## Технические характеристики

| Параметр | Цель / состояние |
| :--- | :--- |
| Версия игры | Minecraft: Java Edition 1.12.2 |
| Сетевой протокол | 340 |
| Версия данных мира | 1343 / Anvil |
| Ядро | Нативный Rust |
| Планируемая поставка | JAR-загрузчик для Linux и Windows x64 (ещё не проверен) |
| Статус | Приватная разработка и тестирование |

## Что уже проверено

- Приватные TCP-клиенты протокола 340 подключаются, получают чанки и сохраняют состояние игроков в ограниченных тестовых сценариях.
- Нативный рельеф обычного мира, биомы, пещеры и генерация без структур сопоставлены с оригинальной игрой на выбранных тестовых мирах.
- Проверено сохранение миров и игроков, отдельные действия с блоками, крафт, печи, физика предметов и опыта.
- Текущая приватная реализация отклоняет неподдерживаемые операции, а не изменяет неизвестные данные молча.

## План развития

<p align="center"><a name="roadmap"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/roadmap.ru.svg" width="100%" alt="Нативный порт · Путь к Beta"></a></p>

Пройденный этап означает, что проверена указанная базовая функциональность; расширенное покрытие учитывается отдельно. Процент обновляется после успешной проверки этапа, а не только написания кода.

- [x] Эталонные данные и воспроизводимый тестовый стенд
- [x] Приватное подключение по протоколу и передача чанков
- [x] Базовый рельеф обычного мира и генерация без структур
- [x] Локальное сохранение мира, игроков и восстановление
- [ ] Полный инвентарь выживания и взаимодействия с блоками
- [ ] Структуры и оставшаяся генерация мира
- [ ] Поведение сущностей, бой и тики окружения
- [ ] Нижний мир, Энд и переходы между измерениями
- [ ] Интеграция протокола и рабочая авторизация
- [ ] Проверка совместимости плагинов
- [ ] Дистрибутивы Linux и Windows
- [ ] Сквозные тесты Beta и проверка распространения

**27 декабря 2026 — проверенный внутренний этап:** два клиента протокола 340 прошли ограниченный сценарий выживания: установка камня, добыча под контролем сервера, появление и движение предмета, перезапуск и однократный подбор. Пройдены 234 независимые проверки записей чанков, включая прерванные добычу и подбор. Это локальный закрытый тест, а не полноценный инвентарь, бой, рабочая авторизация или доступная Beta. Готовность остаётся **33% (4/12)** до завершения следующего критерия дорожной карты.

**Дополнительная проверка:** ограниченные сценарии выбрасывания целого стака и восстановления прошли 624 независимые проверки записей чанков. Исправлен ложный сетевой тайм-аут при длительном сохранении мира без увеличения предельных сроков; оба ранее проблемных сценария подключения и подбора прошли, дополнительно проверены 312 записей чанков. Это закрытые сценарии, а не новый завершённый этап дорожной карты.

**Следующая внутренняя проверка:** отдельный тестовый режим теперь поддерживает обычные клики основного инвентаря/хотбара, ограниченный крафт 2×2, сохранение курсора и сетки при перемещении и прерванном сохранении, а также ограниченное взаимодействие с предметами в мире. Зафиксированы 65 подключений, 31 запуск, шесть принудительных остановок и 702 независимо проверенные записи чанков. Контейнеры и полноценная интеграция выживания ещё не завершены; готовность не изменена.

**28 декабря 2026 — основа работы с контейнерами:** закрытые контролируемые тесты проверили содержимое обычных сундуков и печей, движение, объединение, подбор и исчезновение предметов, восстановление после прерванных записей. Новый общий автономный процесс объединяет разрушение контейнера, сохранение движения и подбор под единой блокировкой мира. В трёх отдельных тестовых мирах выполнены 122 вызова, 288 тиков движения, подбор ровно 150 единиц предметов и 81 независимая проверка записей чанков. Отдельные проверки подбора и исчезновения совпали с оригинальной Minecraft 1.12.2. Этот общий механизм ещё не является полноценным сетевым выживанием; следующий этап — подключение двух реальных клиентов. Публичный JAR 1.12.2 и новый завершённый критерий дорожной карты отсутствуют; готовность остаётся **33% (4/12)**.

## Что ещё предстоит проверить

Полноценные игровые механики, оставшиеся структуры и измерения, рабочая авторизация, плагины и сборки на обе ОС. Сравнения производительности появятся только после проверки подходящей сборки 1.12.2.

## Сообщество и обратная связь

[Issues](https://github.com/FmailX/shalebloom/issues) · [Discord](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Boosty](https://boosty.to/fmalix/donate)

## Авторы и лицензии

**Разработчик Shalebloom:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходный движок:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [Contributors](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/)

[Лицензия Apache-2.0 исходного проекта](LICENSE) · [Оригинальный NOTICE Soulshale](NOTICE) · [Область действия лицензий](LICENSE-SCOPE.md) · [Условия распространения JAR Shalebloom](LICENSE-SHALEBLOOM.md) (JAR 1.12.2 пока не опубликован).

<sub>Неофициальный независимый проект, не связанный с Mojang или Microsoft. При разработке использовались инструменты ИИ.</sub>
