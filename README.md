<p align="center"><img src="./banner.svg" width="100%" alt="Shalebloom: серверне ядро на Rust для Java Edition 1.21.1"></p>

<p align="center"><strong>Готовність JAR</strong><br><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-<p align="center"><strong>Готовність JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="Готовність JAR"></a></p>

<sub>Рахуємо перевірені етапи, а не обсяг коду. Зараз триває фінальна перевірка збірки.</sub>

# Shalebloom

[English](https://github.com/FmailX/shalebloom) · [Русский](https://github.com/FmailX/shalebloom/tree/ru) · **Українська**

**Нативне серверне ядро на Rust для Minecraft: Java Edition 1.21.1.**

Shalebloom переносить [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1. Мета проєкту — самостійний сервер для Linux із запуском через `java -jar`, а не сервер новішої версії, що лише приймає старі клієнти.

> [!NOTE]
> **У розробці.** Збірки для завантаження ще немає. Не запускайте експериментальні збірки на робочому сервері чи на оригіналі світу.

## Коротко про проєкт

| Параметр | Мета |
| :--- | :--- |
| Версія гри | Minecraft: Java Edition **1.21.1** |
| Ядро | Нативна реалізація на **Rust** |
| Формат постачання | `server.jar` для запуску на Linux |
| Стан | Перевірки перед випуском ще не завершено |

## Завантаження

Перевірені збірки та контрольні суми з’являться в розділі [Releases](https://github.com/FmailX/shalebloom/releases). Поки нічого не опубліковано.

## Що перевіряємо

- Запуск сервера через `java -jar`.
- Підключення клієнта 1.21.1 і гру в тестовому світі.
- Збереження й повторне відкриття світу після перезапуску без ненавмисного оновлення формату.
- Продуктивність за зіставного навантаження.

## Автори й ліцензія

**Порт на 1.21.1 і випуск збірок:** Noxar. **Початкове ядро:** [Soulshale](https://github.com/hthoene/soulshale), ліцензія [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). У випуску буде збережено відповідні повідомлення початкового проєкту.

Неофіційний проєкт. Не пов’язаний із Mojang чи Microsoft і не схвалений ними.
