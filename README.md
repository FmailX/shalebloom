<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/banner.svg" width="100%" alt="Shalebloom: серверне ядро на Rust для Java Edition 1.21.1"></a></p>

<p align="center"><strong>Готовність JAR</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/jar-progress.svg" width="520" alt="Готовність JAR"></a></p>

<sub>Рахуємо перевірені етапи, а не обсяг коду. Зараз триває фінальна перевірка збірки.</sub>

<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition 1.21.1</strong></p>
<p align="center"><code>RUST</code> · <code>JAVA EDITION 1.21.1</code> · <code>LINUX</code></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · Українська</p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><strong>Повідомити про помилку</strong></a> · <a href="https://github.com/FmailX/shalebloom/issues">Обговорення в Issues</a> · <a href="https://github.com/FmailX/shalebloom/releases">Випуски</a></p>
<p align="center"><a href="https://boosty.to/fmalix/donate">Підтримати розробку</a> · <a href="https://discord.com/users/571002723294773261">Зв’язатися в Discord</a></p>

Shalebloom переносить [Soulshale](https://github.com/hthoene/soulshale) на 1.21.1. Мета проєкту — самостійний сервер для Linux із запуском через `java -jar`, а не сервер новішої версії, що лише приймає старі клієнти.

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

Плануємо порівняння з Paper 1.21.1. Результатів вимірювань поки немає.

Тести проведемо на тому самому обладнанні, на копіях одного світу, з однаковою відстанню промальовування й симуляції та однаковими сценаріями навантаження від гравців. Кожен сценарій повторимо кілька разів і наведемо медіану та 95-й перцентиль тривалості тіку (MSPT), піковий обсяг оперативної пам’яті процесу (RSS) та завантаження процесора. Генерацію світу й гру в заздалегідь згенерованих чанках виміряємо окремо. Разом із результатами наведемо точні версії збірок і налаштування.

## Зворотний зв’язок

Для відтворюваних помилок скористайтеся формою. Ідеї та запитання також можна залишати в Issues, а уточнення до наявного звернення краще додавати в його коментарях. Можна писати англійською, російською або українською.

## Автори й ліцензія

**Порт на 1.21.1 і випуск збірок:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Початкове ядро:** [Soulshale](https://github.com/hthoene/soulshale), ліцензія [Apache-2.0](https://github.com/hthoene/soulshale/blob/main/LICENSE). У випуску буде збережено відповідні повідомлення початкового проєкту.

[Умови поширення JAR](https://github.com/FmailX/shalebloom/blob/main/LICENSE-SHALEBLOOM.md)

Неофіційний проєкт. Не пов’язаний із Mojang чи Microsoft і не схвалений ними.
