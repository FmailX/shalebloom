<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверное ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовность JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="Готовность JAR"></a></p>

<sub>Считаем проверенные этапы, а не объём кода. Сейчас идёт финальная проверка сборки.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативное серверное ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><code>RUST</code> · <code>JAVA EDITION 1.21.1</code> · <code>LINUX</code></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · Русский · <a href="https://github.com/FmailX/shalebloom/tree/uk">Українська</a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><strong>Сообщить об ошибке</strong></a> · <a href="https://github.com/FmailX/shalebloom/issues">Обсуждения в Issues</a> · <a href="https://github.com/FmailX/shalebloom/releases">Релизы</a></p>
<p align="center"><a href="https://boosty.to/fmalix/donate">Поддержать разработку</a> · <a href="https://discord.com/users/571002723294773261">Связаться в Discord</a></p>

Shalebloom переносит [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1. Цель проекта — самостоятельный сервер для Linux с запуском через `java -jar`, а не сервер более новой версии, который лишь принимает старые клиенты.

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

Планируем сравнение с Paper 1.21.1. Результатов замеров пока нет.

Проверки пройдут на одном и том же оборудовании, на копиях одного мира, с одинаковой дальностью прорисовки и симуляции и одинаковыми сценариями нагрузки от игроков. Каждый сценарий повторим несколько раз и укажем медиану и 95-й перцентиль времени тика (MSPT), пиковое потребление оперативной памяти процессом (RSS) и загрузку процессора. Генерацию мира и игру в заранее сгенерированных чанках измерим отдельно. Вместе с результатами укажем точные версии сборок и настройки.

## Обратная связь

Для воспроизводимых ошибок используйте форму. Идеи и вопросы тоже можно оставлять в Issues, а уточнения по существующему обращению лучше писать в его комментариях. Можно писать на английском, русском или украинском.

## Авторы и лицензия

**Порт на 1.21.1 и выпуск сборок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Исходное ядро:** [Soulshale](https://github.com/hthoene/soulshale), лицензия [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). В релизе сохраняются применимые уведомления исходного проекта.

[Условия распространения JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

Неофициальный проект. Не связан с Mojang или Microsoft и не одобрен ими.
