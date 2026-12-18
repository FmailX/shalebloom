<p align="center"><img src="./banner.svg" width="100%" alt="Shalebloom: серверное ядро на Rust для Java Edition 1.21.1"></p>

<p align="center"><strong>Готовность JAR</strong><br><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-<p align="center"><strong>Готовность JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="Готовность JAR"></a></p>

<sub>Считаем проверенные этапы, а не объём кода. Сейчас идёт финальная проверка сборки.</sub>

# Shalebloom

[English](https://github.com/FmailX/shalebloom) · **Русский** · [Українська](https://github.com/FmailX/shalebloom/tree/uk)

**Нативное серверное ядро на Rust для Minecraft: Java Edition 1.21.1.**

Shalebloom переносит [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1. Цель проекта — самостоятельный сервер для Linux с запуском через `java -jar`, а не сервер более новой версии, который лишь принимает старые клиенты.

> [!NOTE]
> **В разработке.** Сборки для загрузки пока нет. Не запускайте экспериментальные сборки на рабочем сервере или на оригинале мира.

## Кратко о проекте

| Параметр | Цель |
| :--- | :--- |
| Версия игры | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативная реализация на **Rust** |
| Формат поставки | `server.jar` для запуска на Linux |
| Статус | Проверки перед релизом ещё не завершены |

## Загрузки

Проверенные сборки и контрольные суммы появятся в разделе [Releases](https://github.com/FmailX/shalebloom/releases). Пока ничего не опубликовано.

## Что проверяем

- Запуск сервера через `java -jar`.
- Подключение клиента 1.21.1 и игру в тестовом мире.
- Сохранение и повторное открытие мира после перезапуска без непреднамеренного обновления формата.
- Производительность на сопоставимой нагрузке.

## Авторы и лицензия

**Порт на 1.21.1 и выпуск сборок:** Noxar. **Исходное ядро:** [Soulshale](https://github.com/hthoene/soulshale), лицензия [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). В релизе сохраняются применимые уведомления исходного проекта.

Неофициальный проект. Не связан с Mojang или Microsoft и не одобрен ими.
