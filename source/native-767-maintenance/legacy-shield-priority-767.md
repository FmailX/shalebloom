# Minecraft 1.21.1 — shield priority during axe stripping

**Source-only maintenance update. No new public JAR has been released.**

## English

- Fixed a measured regression in the private 1.21.1 candidate: when an axe is in the main hand and a shield is in the offhand, ordinary use without sneaking now leaves the log and axe durability unchanged. Sneaking still allows stripping. The guard applies only to the legacy axe-strip action; the modern transformer and shovel behavior are unchanged.
- The private Linux release-fast build reproduced all four previously measured official Vanilla cases, including empty main hand with an offhand axe, reconnect, and normal save. All 63 prior axe/shovel controls also matched, including wear, sound, and restart persistence. The original codec accepted 699/699 samples (689 byte-identical; ten login re-encodings differed). Seven supplemental and three existing hoe tests passed.
- These are comparisons against recorded actual original-server observations. Full combat and shield blocking, other offhand interactions, plugins, and Windows runtime are not qualified by this test. The public JAR is unchanged.

## Русский

**Это обновление исходников. Новый публичный JAR не выпущен.**

- Исправлена воспроизведённая ошибка приватной сборки 1.21.1: если топор в основной руке, а щит во второй, обычное использование без приседания теперь сохраняет бревно и прочность топора. При приседании снятие коры работает. Изменение касается только снятия коры в ветке 1.21.1; преобразования новых версий и обработка лопат не изменены.
- Приватная Linux-сборка release-fast воспроизвела все четыре ранее измеренных сценария оригинального Vanilla, включая топор во второй руке при пустой основной, переподключение и штатное сохранение. Все 63 предыдущих сценария топоров и лопат совпали, включая износ, звук и сохранение после перезапуска. Оригинальный кодек принял 699/699 образцов (689 побайтно; десять отличий относятся к пакетам входа). Семь дополнительных и три существующих теста мотыги прошли.
- Сравнение основано на ранее записанных реальных измерениях оригинального сервера. Полная механика боя и блокирования щитом, другие взаимодействия второй руки, плагины и запуск Windows не подтверждены этим тестом. Публичный JAR не изменён.

## Українська

**Це оновлення вихідного коду. Новий публічний JAR не випущено.**

- Виправлено відтворену помилку приватної збірки 1.21.1: якщо сокира в основній руці, а щит у другій, звичайне використання без присідання тепер зберігає колоду та міцність сокири. Під час присідання зняття кори працює. Зміна стосується лише зняття кори у гілці 1.21.1; перетворення нових версій та обробка лопат не змінені.
- Приватна Linux-збірка release-fast відтворила всі чотири раніше виміряні сценарії оригінального Vanilla, зокрема сокиру в другій руці за порожньої основної, повторне підключення та штатне збереження. Усі 63 попередні сценарії сокир і лопат збіглися, зокрема знос, звук та збереження після перезапуску. Оригінальний кодек прийняв 699/699 зразків (689 побайтово; десять відмінностей стосуються пакетів входу). Сім додаткових і три наявні тести мотики пройшли.
- Порівняння ґрунтується на раніше записаних реальних вимірюваннях оригінального сервера. Повна механіка бою та блокування щитом, інші взаємодії другої руки, плагіни й запуск Windows не підтверджені цим тестом. Публічний JAR не змінено.

## Source and attribution

- [Exact native source patch](legacy-shield-priority-767.patch), SHA-256 `461d82f6d75a5bdf1b1b1ead8de5b00f5369a87ac00875b8b86e38208d91346c`. Apply at the engine root after [legacy axe and shovel maintenance](legacy-tool-forms-767.md). Verified 4,549-path pre-tree manifest SHA-256 `9d4c13622d9b5bb6a4c25c51f84c223d9d37b9275c208b9217f3b4c2b8951133`; expected post-tree manifest SHA-256 `f6e7b9c98b91e158e98edbecf6e6e1d67c473f474591e542530466aeb63b3cc4`. One file modified. Cargo.lock unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors. See [upstream Apache-2.0 license](../../LICENSE-SOULSHALE.txt), [notice](../../NOTICE-SOULSHALE.txt), [source terms](../SOURCE-TERMS.md). No Mojang executable, mappings, game data, test world, native binary or private JAR is distributed with this patch.
