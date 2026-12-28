<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/uk">← Усі версії Minecraft</a></p>

<p align="center"><a name="shalebloom-banner"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/banner.uk.svg" width="100%" alt="Shalebloom Minecraft 1.12.2"></a></p>

<p align="center"><strong>Готовність до випуску Beta</strong><br><a name="jar-progress"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/jar-progress.svg?status=qa81" width="520" alt="33% — 4/12 milestones"></a></p>

<p align="center"><sub>33% = 4 із 12 визначених етапів розробки пройдено на перевіреному базовому рівні (25 грудня 2026 р.). Етапи мають однакову вагу; це не відсоток повної ігрової сумісності й не дата релізу.</sub></p>

<p align="center"><a name="shalebloom-icon"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/shalebloom-icon.png" width="104" alt="Shalebloom"></a></p>
<h1 align="center">Shalebloom</h1>
<p align="center"><strong>Нативне серверне ядро на Rust для Minecraft: Java Edition 1.12.2</strong></p>
<p align="center"><a name="shalebloom-project-tech"><img alt="Rust" src="https://img.shields.io/badge/Rust-46566B?style=flat&amp;logo=rust&amp;logoColor=white"> <img alt="Minecraft 1.12.2" src="https://img.shields.io/badge/Minecraft%201.12.2-286B56?style=flat"> <img alt="У розробці" src="https://img.shields.io/badge/%D0%A1%D1%82%D0%B0%D1%82%D1%83%D1%81-%D0%A3%20%D1%80%D0%BE%D0%B7%D1%80%D0%BE%D0%B1%D1%86%D1%96-D5A126?style=flat">&nbsp; <img alt="Linux x86-64 (план)" src="https://img.shields.io/badge/Linux%20x86--64%20(%D0%BF%D0%BB%D0%B0%D0%BD)-46566B?style=flat&amp;logo=linux&amp;logoColor=white">&nbsp; <img alt="Windows x64 (план)" src="https://img.shields.io/badge/Windows%20x64%20(%D0%BF%D0%BB%D0%B0%D0%BD)-3168AC?style=flat&amp;logo=windows&amp;logoColor=white"></a></p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2">English</a> · <a href="https://github.com/FmailX/shalebloom/tree/minecraft/1.12.2-ru">Русский</a> · Українська</p>
<p align="center"><a href="https://github.com/FmailX/shalebloom/issues/new/choose"><img alt="Повідомити про помилку" src="https://img.shields.io/badge/%D0%9F%D0%BE%D0%B2%D1%96%D0%B4%D0%BE%D0%BC%D0%B8%D1%82%D0%B8%20%D0%BF%D1%80%D0%BE%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BA%D1%83-8E4B66?style=flat"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/issues"><img alt="Список помилок" src="https://img.shields.io/badge/%D0%A1%D0%BF%D0%B8%D1%81%D0%BE%D0%BA%20%D0%BF%D0%BE%D0%BC%D0%B8%D0%BB%D0%BE%D0%BA-344B61?style=flat&amp;logo=github&amp;logoColor=white"></a>&nbsp; <a href="https://github.com/FmailX/shalebloom/releases"><img alt="Релізи проєкту" src="https://img.shields.io/badge/%D0%A0%D0%B5%D0%BB%D1%96%D0%B7%D0%B8%20%D0%BF%D1%80%D0%BE%D1%94%D0%BA%D1%82%D1%83-24685E?style=flat"></a>&nbsp; <a href="https://boosty.to/fmalix/donate"><img alt="Підтримати на Boosty" src="https://img.shields.io/badge/%D0%9F%D1%96%D0%B4%D1%82%D1%80%D0%B8%D0%BC%D0%B0%D1%82%D0%B8%20%D0%BD%D0%B0%20Boosty-A9572B?style=flat&amp;logo=boosty&amp;logoColor=white"></a>&nbsp; <a href="https://discord.com/users/571002723294773261"><img alt="Зв’язатися в Discord" src="https://img.shields.io/badge/%D0%97%D0%B2%E2%80%99%D1%8F%D0%B7%D0%B0%D1%82%D0%B8%D1%81%D1%8F%20%D0%B2%20Discord-505DC1?style=flat&amp;logo=discord&amp;logoColor=white"></a>&nbsp; <a href="https://discord.gg/UMjK2jKj2J"><img alt="Soulshale Discord" src="https://img.shields.io/badge/Soulshale%20Discord-3E4BA6?style=flat&amp;logo=discord&amp;logoColor=white"></a></p>

> [!IMPORTANT]
> **У розробці.** Публічного JAR і вихідного коду версії 1.12.2 ще немає. Приватний тестовий сервер не призначено для експлуатації.

## Про порт

Shalebloom розробляє незалежний нативний порт на Rust для Minecraft: Java Edition 1.12.2 на основі Soulshale. Мета — власний протокол, механіки та формат світів старої версії, а не проксі, що лише дозволяє підключення старих клієнтів. Опублікована Beta 1.21.1 залишається окремою гілкою.

## Технічні характеристики

| Параметр | Мета / стан |
| :--- | :--- |
| Версія гри | Minecraft: Java Edition 1.12.2 |
| Мережевий протокол | 340 |
| Версія даних світу | 1343 / Anvil |
| Ядро | Нативний Rust |
| Заплановане постачання | JAR-завантажувач для Linux і Windows x64 (ще не перевірений) |
| Статус | Приватна розробка й тестування |

## Що вже перевірено

- Приватні TCP-клієнти протоколу 340 підключаються, отримують чанки й зберігають стан гравців в обмежених тестових сценаріях.
- Нативний рельєф звичайного світу, біоми, печери й генерацію без структур зіставлено з оригінальною грою на обраних тестових світах.
- Перевірено збереження світів та гравців, окремі дії з блоками, крафт, печі, фізику предметів і досвіду.
- Поточна приватна реалізація відхиляє непідтримувані операції, а не змінює невідомі дані без повідомлення.

## План розвитку

<p align="center"><a name="roadmap"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/minecraft/1.12.2/assets/branding/roadmap.uk.svg" width="100%" alt="Нативний порт · Шлях до Beta"></a></p>

Пройдений етап означає, що перевірено зазначену базову функціональність; розширене покриття враховується окремо. Відсоток оновлюється після перевірки етапу, а не лише написання коду.

- [x] Еталонні дані та відтворюваний тестовий стенд
- [x] Приватне підключення за протоколом і передавання чанків
- [x] Базовий рельєф звичайного світу й генерація без структур
- [x] Локальне збереження світу, гравців і відновлення
- [ ] Повний інвентар виживання та взаємодія з блоками
- [ ] Структури та решта генерації світу
- [ ] Поведінка сутностей, бій і тики оточення
- [ ] Нижній світ, Енд і переходи між вимірами
- [ ] Інтеграція протоколу й робоча авторизація
- [ ] Перевірка сумісності плагінів
- [ ] Дистрибутиви Linux і Windows
- [ ] Наскрізні тести Beta та перевірка поширення

**27 грудня 2026 — перевірений внутрішній етап:** два клієнти протоколу 340 пройшли обмежений сценарій виживання: встановлення каменю, добування під контролем сервера, появу й рух предмета, перезапуск та одноразовий підбір. Пройдено 234 незалежні перевірки записів чанків, зокрема перерване добування й підбір. Це локальний закритий тест, а не повноцінний інвентар, бій, робоча авторизація або доступна Beta. Готовність залишається **33% (4/12)** до завершення наступного критерію дорожньої карти.

**Додаткова перевірка:** обмежені сценарії викидання цілого стека й відновлення пройшли 624 незалежні перевірки записів чанків. Виправлено хибний мережевий тайм-аут під час тривалого збереження світу без збільшення граничних строків; обидва раніше проблемні сценарії підключення та підбирання пройшли, додатково перевірено 312 записів чанків. Це закриті сценарії, а не новий завершений етап дорожньої карти.

**Наступна внутрішня перевірка:** окремий тестовий режим тепер підтримує звичайні кліки основного інвентарю/хотбару, обмежений крафт 2×2, збереження курсора й сітки під час переміщення та перерваного збереження, а також обмежену взаємодію з предметами у світі. Зафіксовано 65 підключень, 31 запуск, шість примусових зупинок і 702 незалежно перевірені записи чанків. Контейнери та повноцінна інтеграція виживання ще не завершені; готовність не змінено.

**28 грудня 2026 — основа роботи з контейнерами:** закриті контрольовані тести перевірили вміст звичайних скринь та печей, рух, об'єднання, підбирання й зникнення предметів, відновлення після перерваних записів. Новий спільний автономний процес об'єднує руйнування контейнера, збереження руху та підбирання під єдиним блокуванням світу. У трьох окремих тестових світах виконано 122 виклики, 288 тиків руху, підбір рівно 150 одиниць предметів і 81 незалежну перевірку записів чанків. Окремі перевірки підбирання та зникнення збіглися з оригінальною Minecraft 1.12.2. Цей спільний механізм ще не є повноцінним мережевим виживанням; наступний етап — підключення двох реальних клієнтів. Публічний JAR 1.12.2 і новий завершений критерій дорожньої карти відсутні; готовність залишається **33% (4/12)**.

## Що ще потрібно перевірити

Повноцінні ігрові механіки, решта структур і вимірів, робоча авторизація, плагіни та збірки для обох ОС. Порівняння продуктивності з’являться лише після тестування відповідної збірки 1.12.2.

## Спільнота та зворотний зв’язок

[Issues](https://github.com/FmailX/shalebloom/issues) · [Discord](https://discord.com/users/571002723294773261) · [Soulshale Discord](https://discord.gg/UMjK2jKj2J) · [Boosty](https://boosty.to/fmalix/donate)

## Автори та ліцензії

**Розробник Shalebloom:** [Noxar (@FmailX)](https://github.com/FmailX).  
**Вихідний рушій:** [Soulshale](https://github.com/hthoene/soulshale), [Hannes Thöne (@hthoene)](https://github.com/hthoene) · [Contributors](https://github.com/hthoene/soulshale/graphs/contributors).

[Soulshale](https://soulshale.org/) · [Documentation](https://docs.soulshale.org/)

[Ліцензія Apache-2.0 вихідного проєкту](LICENSE) · [Оригінальний NOTICE Soulshale](NOTICE) · [Сфера дії ліцензій](LICENSE-SCOPE.md) · [Умови поширення JAR Shalebloom](LICENSE-SHALEBLOOM.md) (JAR 1.12.2 ще не опубліковано).

<sub>Неофіційний незалежний проєкт, не пов’язаний із Mojang чи Microsoft. У розробці використовувалися інструменти ШІ.</sub>
