<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-banner.uk.svg" width="100%" alt="Shalebloom — нативне серверне ядро на Rust"></a></p>

<p align="center"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition</strong></p>

<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft Java Edition" src="https://img.shields.io/badge/Minecraft-Java%20Edition-286B56?style=flat"> <img alt="Статус" src="https://img.shields.io/badge/%D0%9F%D1%80%D0%BE%D1%94%D0%BA%D1%82-%D0%90%D0%BA%D1%82%D0%B8%D0%B2%D0%BD%D0%B8%D0%B9-24685E?style=flat"></a></p>

<p align="center"><a href="https://github.com/FmailX/shalebloom">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/ru">Русский</a> · Українська</p>

## Оберіть версію Minecraft

| Версія Minecraft | Статус | Докладніше |
| :--- | :--- | :--- |
| **1.21.1** | 🟢 **Публічна Beta** | [Сторінка версії та документація](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-uk) · [Beta-реліз](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta) |
| **1.12.2** | 🟡 **У розробці** | [Розробка та готовність](https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-uk) |

> [!NOTE]
> Гілка 1.12.2 містить опис розробки й дорожню карту; публічної збірки ще немає. Результати продуктивності та сумісності стосуються конкретних версій.

## Про Shalebloom

Shalebloom — проєкт незалежних нативних серверних портів Minecraft: Java Edition на Rust, заснований на [Soulshale](https://github.com/hthoene/soulshale). Його мета — ефективний хостинг, відповідні версії механіки та протокол, відтворювані тести й зручний запуск сервера.

Серверне ядро написано на Rust. Опубліковані дистрибутиви можуть містити нативні виконувані файли, що запускаються через Java-завантажувач у JAR. Сумісність Java-плагінів, вимоги до Java, операційні системи та обмеження описано окремо для кожної версії.

## Як працює ядро

<p align="center"><a name="overview-architecture"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-architecture.uk.svg" width="100%" alt="Спрощена архітектура Shalebloom: завантажувач Java, ядро Rust, клієнт і плагіни"></a></p>

Rust відповідає за нативну роботу сервера. Завантажувач зберігає звичний спосіб запуску, а Java-плагіни використовують окремий шар сумісності там, де вона підтримується. Це дозволяє оптимізувати ядро без обіцянок повної підтримки всіх плагінів та ігрових механік.

## Особливості Shalebloom

| Напрям | Підхід |
| :--- | :--- |
| **Продуктивність** | Нативне керування пам’яттю, обробка чанків і тиків; реальні вимірювання CPU, ОЗП та часу запуску. |
| **Відповідність версії** | Кожен порт реалізує власний протокол і механіки, а не лише перекладає пакети старих клієнтів. |
| **Безпека світів** | Перевіряємо збереження, перезапуск і перенесення на окремих копіях світів. |
| **Екосистема плагінів** | Нативні плагіни через ABI та окремий Open Bukkit Layer для підтримуваних Java-плагінів. Сумісність перевіряємо окремо. |
| **Зручний запуск** | Опублікована Beta 1.21.1 постачається одним JAR для Linux x86-64 і Windows x64. Інші порти перевіряються окремо. |

## Продуктивність · реальні вимірювання

<p align="center"><a name="overview-performance"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/branding/overview-performance.uk.svg" width="100%" alt="Порівняння повторного запуску та використання ОЗП із 64 селянами: Shalebloom, Paper і Spigot (Linux)"></a></p>

Результати отримано на **Minecraft 1.21.1 під Linux**, збірка 0.2.0-beta QA4. Вони не стосуються ще не опублікованого порту 1.12.2.

| Показник | Shalebloom | Paper 133 | Spigot 4344 |
| :--- | ---: | ---: | ---: |
| Холодний запуск до першого доступного чанка | 105,32 с | 108,67 с | **81,58 с** |
| Повторний запуск до першого чанка | **2,06 с** | 41,42 с | 40,32 с |
| RSS під час повторного запуску | **203,80 МіБ** | 991,23 МіБ | 648,20 МіБ |
| RSS із 64 селянами | **150,9 МіБ** | 1319,5 МіБ | 780,9 МіБ |
| Спостережувані тики/с із 64 селянами | 20,007 | 20,306 | 18,108 |

**Тестова машина:** AMD EPYC 9V45, 4 логічні CPU, 9967 МіБ ОЗП, Linux x86-64, Java 21; без плагінів. 18 запусків і 3 навантажувальні тести з 64 селянами. Під час холодного запуску офіційні вхідні файли підготовлено заздалегідь, а генеровані кеші створюються заново. RSS враховує всі процеси сервера. Значення понад 20 тиків/с відображають наздоганяння тиків і похибку вимірювання, а не сталі TPS понад 20.

Повторний запуск і використання пам’яті показали хороші результати, проте в цьому тесті холодний запуск Spigot був швидшим. Вимірювання не гарантують більшої місткості, переваги в усіх сценаріях чи аналогічних результатів у Windows.

[Повний звіт, графіки та методика](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/BENCHMARKS.uk.md)

## Розробка на практиці

<p align="center"><a name="benchmark-logs"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.21.1/assets/benchmarks/current/benchmark-logs.uk.png" width="100%" alt="Реальні уривки з тестової консолі Shalebloom 1.21.1 під Linux і Windows"></a></p>

**Приклад:** реальні уривки з ізольованих тестів Linux і Windows збірки 0.2.0-beta, оформлені для зручного читання. Це журнали тестів, а не знімки екрана гри. Окремий звіт містить перевірки запуску, збереження та роботи плагінів.

[Розробка й перевірки](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/DEVELOPMENT.md) · [Патч нативного вихідного коду](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/README.uk.md)

## План розвитку

| Порт | Етап | Основний напрям |
| :--- | :--- | :--- |
| 1.21.1 | Публічна Beta для Linux і Windows | Виправлення помилок, сумісність, надійне збереження та відтворювані вимірювання |
| 1.12.2 | Нативний порт у розробці | Протокол, формат світу, інвентар, крафт, печі, фізика та перевірка інших ігрових механік |
| Інші версії Minecraft | У планах | Окремий вибір і перевірка кожної реалізації перед анонсом релізу |

Публічна Beta призначена для тестування й не гарантує повної відповідності Vanilla чи універсальної сумісності з Paper/Spigot.

## Швидкий старт

1. Оберіть опубліковану версію Minecraft вище й ознайомтеся з її обмеженнями.
2. Завантажте JAR, перевірте контрольну суму, створіть окрему тестову папку та резервну копію світів.
3. Для опублікованої Beta 1.21.1 встановіть Java 21+, перейменуйте завантажений JAR на `server.jar` і запустіть сервер:

```bash
java -jar server.jar nogui
```

Для Java-плагінів поточної Beta потрібні Java 25+ і Open Bukkit Layer. Обмеження Windows Smart App Control та особливості плагінів наведено в документації конкретної версії. Не вимикайте системний захист заради запуску ядра.

[Встановлення, рекомендації щодо пам’яті та завантаження](https://github.com/FmailX/shalebloom/tree/minecraft/1.21.1-uk)

## Цілі проєкту

- Зменшувати використання ресурсів без приховування компромісів.
- Порівнювати реальну продуктивність з іншими ядрами у відтворюваних умовах.
- Перевіряти механіки на оригінальній версії Minecraft і безпечно зберігати світи.
- Розширювати підтримку Minecraft окремими, незалежно перевіреними портами.

## Спільнота та зворотний зв'язок

[Повідомити про помилку](https://github.com/FmailX/shalebloom/issues/new/choose) · [Обговорення та помилки](https://github.com/FmailX/shalebloom/issues) · [Усі релізи](https://github.com/FmailX/shalebloom/releases)

[Підтримати проєкт](https://boosty.to/fmalix/donate) · [Зв'язатися з розробником](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J)

## Автори та ліцензії

**Розробник Shalebloom:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Вихідний рушій:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [учасники розробки](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/) · [Apache-2.0 LICENSE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/LICENSE) · [Upstream NOTICE](https://github.com/hthoene/soulshale/blob/f0914e99e1509e4eb594141b0d664f8052a58183/NOTICE)

Shalebloom — незалежний неофіційний проєкт, не пов'язаний з Mojang або Microsoft. Права за Apache-2.0 вихідного проєкту зберігаються. Див. [сферу дії ліцензій](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/LICENSE-SCOPE.md) · [Source terms](https://github.com/FmailX/shalebloom/blob/minecraft/1.21.1/source/SOURCE-TERMS.md).

<sub>У розробці Shalebloom використовувалися інструменти ШІ.</sub>
