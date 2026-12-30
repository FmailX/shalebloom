# Minecraft 1.21.1 — optional resource-aware cache preparation

**Source-only experimental update. The published JAR remains 0.2.3-beta; the new mode is not included in that release.**

## English

- Added an optional `-Dshalebloom.cache.parallel=auto` mode to the experimental 0.2.4-beta launcher. It chooses the existing parallel cache preparer only when at least four processors, 8 GiB total memory and 4 GiB free memory are reported. Missing or inconsistent resource information and explicit JVM reporting overrides select serial preparation.
- Default/unset, false and unrecognized values remain serial. The existing explicit true mode keeps its previous checks. The native engine and all cache validation rules are unchanged.
- The existing parallel preparer (before this patch) was profiled in 12 local Linux launches without plugins or Internet downloads: median cold local preparation 21.59 s serial, 14.55 s parallel (32.6% shorter), with higher aggregate sampled RSS. This is a local startup measurement, not a new speedup from this patch or a public comparative benchmark.
- The private implementation passed nine clean Linux launches, 270 report-hash checks, 599 independent assertions and 784 focused unit cases. Auto selected parallel at four CPUs with sufficient reported free memory and serial at lower reported free memory; the latter was observed during a warm restart. No artificial memory pressure was imposed. Actual Windows execution is not yet qualified. A separate qualification of the same private JAR subsequently passed six clean Linux launches, 12 ordinary player connections and 705 independent checks. On a natural low-headroom cold launch (reported free memory 1,445 MiB), auto correctly selected serial preparation; all 30 report hashes and world/inventory state survived two clean restarts.

## Русский

**Это экспериментальное обновление исходников. Опубликованный JAR остаётся версии 0.2.3-beta; нового режима в нём нет.**

- В экспериментальной обёртке 0.2.4-beta добавлен необязательный режим `-Dshalebloom.cache.parallel=auto`. Он выбирает существующую параллельную подготовку при наличии не менее четырёх процессоров, 8 ГиБ общей и 4 ГиБ свободной памяти по показаниям системы. При недостоверных показаниях или явном переопределении отчётности JVM используется последовательный режим.
- Стандартное поведение, значение false и неизвестные значения остаются последовательными. Для явного true сохранена прежняя проверка ресурсов. Нативное ядро и проверка целостности кэша не изменены.
- Уже существующая параллельная подготовка была измерена до правки в 12 локальных запусках Linux без плагинов и интернет-загрузок: медиана холодной подготовки 21,59 с и 14,55 с соответственно (на 32,6% меньше), при повышенном потреблении памяти. Это локальные замеры, а не новый прирост от этой правки или публичное сравнение ядер.
- Приватная реализация прошла девять чистых запусков Linux, 270 проверок хешей, 599 независимых проверок и 784 модульных теста. Режим auto выбрал параллельную подготовку при достаточной памяти и последовательную при меньшем объёме свободной памяти во время повторного запуска. Искусственная нагрузка на память не создавалась. Реальный запуск на Windows пока не подтверждён. Дополнительная проверка того же приватного JAR прошла шесть запусков Linux, 12 обычных подключений игроков и 705 независимых проверок. При естественном недостатке свободной памяти (1 445 МиБ) на холодном запуске auto выбрал последовательную подготовку; хеши всех 30 файлов, мир и инвентари сохранились после двух чистых перезапусков.

## Українська

**Це експериментальне оновлення вихідного коду. Опублікований JAR залишається версії 0.2.3-beta; нового режиму в ньому немає.**

- До експериментальної оболонки 0.2.4-beta додано необов’язковий режим `-Dshalebloom.cache.parallel=auto`. Він обирає наявну паралельну підготовку, якщо система повідомляє про щонайменше чотири процесори, 8 ГіБ загальної та 4 ГіБ вільної пам’яті. За недостовірних показників або явного перевизначення звітності JVM використовується послідовний режим.
- Типова поведінка, значення false та невідомі значення залишаються послідовними. Для явного true збережено попередню перевірку ресурсів. Нативне ядро та перевірки цілісності кешу не змінено.
- Наявну паралельну підготовку виміряно до правки в 12 локальних запусках Linux без плагінів та інтернет-завантажень: медіана холодної підготовки 21,59 с та 14,55 с відповідно (на 32,6% менше), за більшого споживання пам’яті. Це локальні вимірювання, а не новий приріст від цієї правки чи публічне порівняння ядер.
- Приватна реалізація пройшла дев’ять чистих запусків Linux, 270 перевірок хешів, 599 незалежних перевірок та 784 модульні тести. Режим auto обрав паралельну підготовку за достатньої пам’яті та послідовну за меншого обсягу вільної пам’яті під час повторного запуску. Штучне навантаження на пам’ять не створювалося. Фактичний запуск Windows ще не підтверджено. Додаткова перевірка того самого приватного JAR пройшла шість запусків Linux, 12 звичайних підключень гравців і 705 незалежних перевірок. За природної нестачі вільної пам’яті (1 445 МіБ) під час холодного запуску auto обрав послідовну підготовку; хеші всіх 30 файлів, світ та інвентарі збереглися після двох коректних перезапусків.

## Source and attribution

- [Exact launcher patch](guarded-auto.patch), SHA-256 `6b8270e9409f96aeef011b55e88e57b610126ba878f08f1977423b11975bb451`.
- Apply only to the matching recovered private launcher source preimage `dev/soulshale/launcher/BootstrapDownload.java` SHA-256 `dd20f7e0e8939f441b381f6fed7bb021057bf5ed28096da692463dad8ef4b8ff`. Expected postimage SHA-256 `54451dcb50c917450b529df4878b2501a3ccd148d4705482d8d174920b33434b`. This is a patch, not a complete standalone build tree.
- The original launcher classes were independently compiled byte-identically using the pinned JDK 25 compiler with `--release 21`. The patched test package changes only `BootstrapDownload.class`; native payloads and remaining ZIP entries are unchanged.
- Shalebloom maintenance by FmailX / Vladyslav, based on [Soulshale](https://github.com/hthoene/soulshale) by Hannes Thöne and contributors. See the [upstream Apache-2.0 license](../../LICENSE-SOULSHALE.txt), [upstream notice](../../NOTICE-SOULSHALE.txt), and [source terms](../SOURCE-TERMS.md). No Mojang executable, mappings, game data, test world, native binary or private JAR is distributed with this patch.
