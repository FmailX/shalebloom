<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-banner.ru.svg" width="100%" alt="Shalebloom — нативное серверное ядро на Rust"></a></p>

<p align="center"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition</strong></p>

<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft Java Edition" src="https://img.shields.io/badge/Minecraft-Java%20Edition-286B56?style=flat"> <img alt="Статус" src="https://img.shields.io/badge/%D0%9F%D1%80%D0%BE%D0%B5%D0%BA%D1%82-%D0%90%D0%BA%D1%82%D0%B8%D0%B2%D0%B5%D0%BD-24685E?style=flat"></a></p>

<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>

## Выберите версию Minecraft

| Версия Minecraft | Статус | Подробнее |
| :--- | :--- | :--- |
| **1.21.1** | 🟢 **Публичная Beta** | [Страница версии и документация](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-ru) · [Beta-релиз](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta) |
| **1.12.2** | 🟡 **В разработке** | [Разработка и готовность](https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-ru) |

> [!NOTE]
> Ветка 1.12.2 содержит описание разработки и дорожную карту; публичной сборки ещё нет. Результаты производительности и совместимости относятся к конкретным версиям.

## О Shalebloom

Shalebloom — проект независимых нативных серверных портов Minecraft: Java Edition на Rust, основанный на [Soulshale](https://github.com/hthoene/soulshale). Его цель — эффективный хостинг, аккуратная реализация механик и протокола каждой версии, воспроизводимые тесты и удобный запуск сервера.

Серверное ядро написано на Rust. В опубликованных дистрибутивах нативные исполняемые файлы могут запускаться через Java-загрузчик в JAR. Совместимость Java-плагинов, требования к Java, операционные системы и ограничения описываются отдельно для каждой версии.

## Как работает ядро

<p align="center"><a name="overview-architecture"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-architecture.ru.svg" width="100%" alt="Упрощённая архитектура Shalebloom: загрузчик Java, ядро Rust, клиент и плагины"></a></p>

Rust отвечает за нативную работу сервера. Загрузчик сохраняет привычный способ запуска, а Java-плагины используют отдельный слой совместимости там, где он поддерживается. Это позволяет оптимизировать ядро, не обещая полную поддержку всех плагинов и игровых механик.

## Особенности Shalebloom

| Направление | Подход |
| :--- | :--- |
| **Производительность** | Нативное управление памятью, обработка чанков и тиков; реальные замеры процессора, ОЗУ и времени запуска. |
| **Соответствие версии** | Каждый порт реализует собственный протокол и механику, а не только переводит пакеты старых клиентов. |
| **Безопасность миров** | Проверяем сохранение, перезапуск и перенос на отдельных копиях миров. |
| **Экосистема плагинов** | Нативные плагины через ABI и отдельный Open Bukkit Layer для поддерживаемых Java-плагинов. Совместимость проверяется индивидуально. |
| **Удобный запуск** | Опубликованная Beta 1.21.1 поставляется одним JAR для Linux x86-64 и Windows x64. Остальные порты проверяются отдельно. |

## Производительность · реальные измерения

<p align="center"><a name="overview-performance"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-performance.ru.svg" width="100%" alt="Сравнение повторного запуска и расхода ОЗУ при 64 жителях: Shalebloom, Paper и Spigot (Linux)"></a></p>

Результаты получены на **Minecraft 1.21.1 под Linux**, сборка 0.2.0-beta QA4. Они не относятся к пока не опубликованному порту 1.12.2.

| Показатель | Shalebloom | Paper 133 | Spigot 4344 |
| :--- | ---: | ---: | ---: |
| Холодный запуск до первого доступного чанка | 105,32 с | 108,67 с | **81,58 с** |
| Повторный запуск до первого чанка | **2,06 с** | 41,42 с | 40,32 с |
| RSS при повторном запуске | **203,80 МиБ** | 991,23 МиБ | 648,20 МиБ |
| RSS при 64 жителях | **150,9 МиБ** | 1319,5 МиБ | 780,9 МиБ |
| Наблюдаемые тики/с при 64 жителях | 20,007 | 20,306 | 18,108 |

**Тестовая машина:** AMD EPYC 9V45, 4 логических CPU, 9967 МиБ ОЗУ, Linux x86-64, Java 21; без плагинов. 18 запусков и 3 нагрузочных теста с 64 жителями. При холодном запуске официальные исходные файлы подготовлены заранее, а генерируемые кеши создаются заново. RSS учитывает все процессы сервера. Значения выше 20 тиков/с отражают догоняющие тики и погрешность измерений, а не устойчивые TPS выше 20.

Повторный запуск и потребление памяти показали хорошие результаты, но в этом тесте холодный запуск Spigot оказался быстрее. Замеры не гарантируют большую вместимость сервера, превосходство во всех сценариях или аналогичные результаты на Windows.

[Полный отчёт, графики и методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.ru.md)

## Разработка на практике

<p align="center"><a name="benchmark-logs"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/benchmark-logs.ru.png" width="100%" alt="Реальные выдержки из тестовой консоли Shalebloom 1.21.1 под Linux и Windows"></a></p>

**Пример:** реальные выдержки из изолированных тестов Linux и Windows сборки 0.2.0-beta, оформленные для удобного чтения. Это журналы тестов, а не скриншоты игры. Отдельный отчёт содержит проверки запуска, сохранения и работы плагинов.

[Разработка и проверки](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md) · [Патч нативных исходников](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/README.ru.md)

## План развития

| Порт | Этап | Основное направление |
| :--- | :--- | :--- |
| 1.21.1 | Публичная Beta для Linux и Windows | Исправление ошибок, совместимость, надёжное сохранение и воспроизводимые замеры |
| 1.12.2 | Нативный порт в разработке | Протокол, формат мира, инвентарь, крафт, печи, физика и проверка остальных игровых механик |
| Другие версии Minecraft | В планах | Отдельный выбор и проверка каждой реализации до анонса релиза |

Публичная Beta предназначена для тестирования и не является гарантией полного соответствия Vanilla и универсальной совместимости с Paper/Spigot.

## Быстрый старт

1. Выберите опубликованную версию Minecraft выше и ознакомьтесь с её ограничениями.
2. Скачайте JAR, проверьте контрольную сумму, создайте отдельную тестовую папку и сделайте резервную копию миров.
3. Для опубликованной Beta 1.21.1 установите Java 21+, переименуйте скачанный JAR в `server.jar` и запустите сервер:

```bash
java -jar server.jar nogui
```

Для Java-плагинов текущей Beta нужны Java 25+ и Open Bukkit Layer. Ограничения Windows Smart App Control и особенности плагинов указаны в документации конкретной версии. Не отключайте системную защиту ради запуска ядра.

[Установка, рекомендации по памяти и загрузки](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-ru)

## Цели проекта

- Снижать использование ресурсов без сокрытия компромиссов.
- Сравнивать реальную производительность с другими ядрами в воспроизводимых условиях.
- Проверять механику на оригинальной версии Minecraft и сохранять миры безопасно.
- Расширять поддержку Minecraft отдельными, независимо проверяемыми портами.

## Сообщество и обратная связь

[Сообщить об ошибке](https://github.com/FmailX/shalebloom/issues/new/choose) · [Обсуждения и ошибки](https://github.com/FmailX/shalebloom/issues) · [Все релизы](https://github.com/FmailX/shalebloom/releases)

[Поддержать проект](https://boosty.to/fmalix/donate) · [Связаться с разработчиком](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J)

## Авторы и лицензии

**Разработчик Shalebloom:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходный движок:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [участники разработки](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/) · [Apache-2.0 LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Upstream NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

Shalebloom — независимый неофициальный проект, не связанный с Mojang или Microsoft. Права по Apache-2.0 исходного проекта сохраняются. См. [область действия лицензий](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Source terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md).

<sub>При разработке Shalebloom использовались инструменты ИИ.</sub>
