# Порівняння Shalebloom Linux Beta

[English](BENCHMARKS.md) · [Русский](BENCHMARKS.ru.md) · Українська

<p align="center"><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.uk.mp4?v=motion2"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/motion-preview.uk.gif" width="800" alt="Дивитися відеопорівняння"></a><br><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.uk.mp4?v=motion2"><strong>▶ Дивитися відеопорівняння · MP4 · 34 s</strong></a></p>

<sub>Анімація запуску ядер, фактичні виміри пам’яті за 60 секунд і журнали тестів. Не запис ігрового процесу.</sub>



Вихідні виміри RSS за 60 секунд: [Shalebloom](assets/benchmarks/beta-0.1.0-beta.1/load-trace.shale.csv) · [Paper](assets/benchmarks/beta-0.1.0-beta.1/load-trace.paper.csv) · [Spigot](assets/benchmarks/beta-0.1.0-beta.1/load-trace.spigot.csv)
Один хост · 3 виміри на етап · Java 21 · огляд 5 / симуляція 4 · без плагінів.
Перший: новий світ і порожній згенерований кеш, офіційні файли підготовлено. Без мережі.
Медіана та діапазон. Не є тестом TPS або місткості сервера.

| Ядро | Перший (сек) | Повторний (сек) | Перший (МіБ) | Повторний (МіБ) |
|---|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 78.78 (74.08–85.79) | 1.20 (1.16–1.28) | 273 (269–274) | 205 (204–206) |
| Paper 133 | 84.11 (83.74–92.28) | 37.76 (35.61–44.78) | 1295 (1216–1484) | 1074 (999–1165) |
| Spigot 4344 | 58.92 (55.39–73.90) | 33.22 (31.86–37.98) | 858 (668–1012) | 758 (730–821) |

SHA-256:

- Shalebloom Beta 0.1.0-beta.1: 34b3b5315041379f7af83fd8eb1125eddc6974075347557e565379a980c24f95
- Paper 133: 39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9
- Spigot 4344: e2828227ed7ee5c8766043ae6f707e3c432563b7e9a33aaae507cbb8fdbfb452


![Comparison](assets/benchmarks/beta-0.1.0-beta.1/comparison.uk.png)

Методика: AMD EPYC 9V45 96-Core Processor, чотири логічні CPU (0,1,2,3), Temurin Java 21.0.13.1. Усі JVM: -Xms256M -Xmx2G -XX:ActiveProcessorCount=2; ліміт Java-кучі не обмежує нативну пам’ять Rust. Час від запуску процесу до першого чанка локального клієнта. RSS — сума процесів за 5 секунд після першого чанка; спільні сторінки можуть враховуватися кілька разів. Три пари запусків на ядро, чергування порядку, сід 42. Усі 18 запусків і збережень успішні. Це результати одного хоста, не гарантія місткості.

Окремий навантажувальний сценарій: 64 живих селяни, один підключений клієнт, однаковий огороджений майданчик; кількість перевірено до та після. Ігровий час виміряно за 60 секунд після 25 секунд стабілізації. Значення понад 20 відображають наздоганяння тиків і похибку вимірювання, не сталий TPS понад 20. Не тест MSPT чи великого навантаження гравців і плагінів.


CPU: середнє навантаження дерева процесів в еквівалентах логічних ядер за той самий інтервал після першого чанка (1,0 = одне повністю зайняте логічне ядро); медіана трьох запусків на етап, не пікове навантаження.

| Ядро | CPU перший запуск | CPU повторний запуск |
|---|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1.498 | 0.092 |
| Paper 133 | 2.800 | 3.466 |
| Spigot 4344 | 3.356 | 2.726 |

На точній Beta окремо перевірено LuckPerms 5.5.71 і WorldEdit 7.3.9 (set/undo, орієнтація блоків) через Open Bukkit Layer 0.1.37 з виправленим окремим адаптером на Java 27. Порівняння ядер проведено без плагінів; універсальна сумісність не заявлена.

![Фактичні рядки журналу сервера й клієнта](assets/benchmarks/beta-0.1.0-beta.1/benchmark-logs.uk.png)

## Розширений сценарій на 60 секунд

Значення понад 20 відображають виміряний перебіг ігрового часу, зокрема наздоганяння тиків і похибку заміру, а не сталий TPS понад номінальні 20. Основний навантажувальний результат нижче. Ті самі 64 селяни й один протокольний клієнт; 25 секунд стабілізації, потім 60 секунд вимірювань. Кількість селян перевірено до й після, усі світи збережено. RSS і CPU виміряно в ту саму хвилину. Це не вимірювання MSPT, максимальної кількості гравців чи повної рівності механік.

| Ядро | Тики | Час (с) | Спостережувані тики/с | RSS (МіБ) | Ядра CPU |
|---|---:|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1201 | 60.054 | 19.999 | 150.2 | 0.076 |
| Paper 133 | 1211 | 60.052 | 20.166 | 1108.3 | 0.938 |
| Spigot 4344 | 1156 | 60.026 | 19.258 | 1118.2 | 1.583 |

![Load comparison](assets/benchmarks/beta-0.1.0-beta.1/load-comparison.uk.png)

## Пристрій і вихідні результати

Точна збірка Beta; один віртуальний Linux-хост: **AMD EPYC 9V45 96-Core Processor**, чотири виділені логічні CPU (0,1,2,3), 9967 МіБ доступної системі ОЗУ, Java 21. Три прогони для кожного ядра й режиму; окремо 60 секунд із 64 селянами. Без плагінів, один протокольний клієнт.

```text
x86_64
model name	: AMD EPYC 9V45 96-Core Processor
Affinity: 0,1,2,3
Host available logical CPUs: 9
MemTotal:       10206448 kB
MemAvailable:    9336660 kB
Kernel: Linux 6.18.64
OS: PRETTY_NAME="Debian GNU/Linux 13 (trixie)"
CPU cgroup quota: not exposed
Memory cgroup limit: not exposed
Java: openjdk version "21.0.13.1" 2026-11-17 LTS
```

[CSV — startup](assets/benchmarks/beta-0.1.0-beta.1/trials.csv) · [CSV — 60s load](assets/benchmarks/beta-0.1.0-beta.1/load-60s.csv) · [Hashes](assets/benchmarks/beta-0.1.0-beta.1/artifact-hashes.txt) · [Visual report MP4](assets/benchmarks/beta-0.1.0-beta.1/summary.uk.mp4?v=motion2)


## Перший запуск із чотирма видимими CPU

Необов’язковий прапорець `-Dshalebloom.cache.parallel=true`: рекомендовано 4 видимі CPU та щонайменше 3 ГіБ ОЗУ. Офіційні вхідні файли підготовлено, згенерований кеш порожній; мережеве завантаження не вимірювали. Це порівняння запуску, а не роботи ядра. У цих вимірах паралельний режим був повільнішим і потребував більше пікової пам’яті; на цій конфігурації залишаємо його вимкненим.

![Перший запуск із чотирма видимими CPU](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.uk.png)

[CSV](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.csv)

![Випробувальне середовище](assets/benchmarks/beta-0.1.0-beta.1/hardware.uk.png)
Відео — візуальний звіт за реальними вимірами й рядками журналів, не запис гри.
