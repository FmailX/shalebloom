# Сравнение Shalebloom Linux Beta

[English](BENCHMARKS.md) · Русский · [Українська](BENCHMARKS.uk.md)

<p align="center"><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.ru.mp4?v=motion2"><img src="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/motion-preview.ru.gif" width="800" alt="Смотреть видеосравнение"></a><br><a href="https://github.com/FmailX/shalebloom/raw/refs/heads/main/assets/benchmarks/beta-0.1.0-beta.1/summary.ru.mp4?v=motion2"><strong>▶ Смотреть видеосравнение · MP4 · 34 s</strong></a></p>

<sub>Анимация запуска ядер, реальные замеры памяти за 60 секунд и журналы тестов. Не запись игрового процесса.</sub>



Исходные замеры RSS за 60 секунд: [Shalebloom](assets/benchmarks/beta-0.1.0-beta.1/load-trace.shale.csv) · [Paper](assets/benchmarks/beta-0.1.0-beta.1/load-trace.paper.csv) · [Spigot](assets/benchmarks/beta-0.1.0-beta.1/load-trace.spigot.csv)
Один хост · 3 замера на этап · Java 21 · обзор 5 / симуляция 4 · без плагинов.
Первый: новый мир и пустой сгенерированный кэш, официальные файлы подготовлены. Без сети.
Медиана и диапазон. Не является тестом TPS или вместимости сервера.

| Ядро | Первый (сек) | Повторный (сек) | Первый (МиБ) | Повторный (МиБ) |
|---|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 78.78 (74.08–85.79) | 1.20 (1.16–1.28) | 273 (269–274) | 205 (204–206) |
| Paper 133 | 84.11 (83.74–92.28) | 37.76 (35.61–44.78) | 1295 (1216–1484) | 1074 (999–1165) |
| Spigot 4344 | 58.92 (55.39–73.90) | 33.22 (31.86–37.98) | 858 (668–1012) | 758 (730–821) |

SHA-256:

- Shalebloom Beta 0.1.0-beta.1: 34b3b5315041379f7af83fd8eb1125eddc6974075347557e565379a980c24f95
- Paper 133: 39bd8c00b9e18de91dcabd3cc3dcfa5328685a53b7187a2f63280c22e2d287b9
- Spigot 4344: e2828227ed7ee5c8766043ae6f707e3c432563b7e9a33aaae507cbb8fdbfb452


![Comparison](assets/benchmarks/beta-0.1.0-beta.1/comparison.ru.png)

Методика: AMD EPYC 9V45 96-Core Processor, четыре логических CPU (0,1,2,3), Temurin Java 21.0.13.1. Все JVM: -Xms256M -Xmx2G -XX:ActiveProcessorCount=2; лимит Java-кучи не ограничивает нативную память Rust. Время от запуска процесса до первого чанка у локального клиента. RSS — сумма процессов за 5 секунд после первого чанка; общие страницы могут учитываться несколько раз. Три пары запусков на ядро, чередование порядка, сид 42. Все 18 запусков и сохранений успешны. Это результаты одного хоста, не гарантия вместимости.

Отдельный нагрузочный сценарий: 64 живых жителя, один подключённый клиент, одинаковая огороженная площадка; число проверено до и после. Игровое время измерено за 60 секунд после 25 секунд стабилизации. Значения выше 20 отражают догоняющие тики и погрешность замера, не устойчивый TPS выше 20. Не тест MSPT или большой нагрузки игроков и плагинов.


CPU: средняя загрузка дерева процессов в эквивалентах логических ядер за тот же интервал после первого чанка (1,0 = одно полностью занятое логическое ядро); медиана трёх запусков на этап, не пиковая нагрузка.

| Ядро | CPU первый запуск | CPU повторный запуск |
|---|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1.498 | 0.092 |
| Paper 133 | 2.800 | 3.466 |
| Spigot 4344 | 3.356 | 2.726 |

На точной Beta отдельно проверены LuckPerms 5.5.71 и WorldEdit 7.3.9 (set/undo, ориентация блоков) через Open Bukkit Layer 0.1.37 с исправленным отдельным адаптером на Java 27. Сравнение ядер проведено без плагинов; универсальная совместимость не заявлена.

![Фактические строки журнала сервера и клиента](assets/benchmarks/beta-0.1.0-beta.1/benchmark-logs.ru.png)

## Расширенный сценарий на 60 секунд

Значения выше 20 отражают измеренный ход игрового времени, включая догоняющие тики и погрешность замера, а не устойчивый TPS выше номинальных 20. Основной нагрузочный результат ниже. Те же 64 жителя и один протокольный клиент; 25 секунд стабилизации, затем 60 секунд измерений. Число жителей проверено до и после, все миры сохранены. RSS и CPU измерены на той же минуте. Это не замер MSPT, максимального числа игроков или полного равенства механик.

| Ядро | Тики | Время (с) | Наблюдаемые тики/с | RSS (МиБ) | Ядра CPU |
|---|---:|---:|---:|---:|---:|
| Shalebloom Beta 0.1.0-beta.1 | 1201 | 60.054 | 19.999 | 150.2 | 0.076 |
| Paper 133 | 1211 | 60.052 | 20.166 | 1108.3 | 0.938 |
| Spigot 4344 | 1156 | 60.026 | 19.258 | 1118.2 | 1.583 |

![Load comparison](assets/benchmarks/beta-0.1.0-beta.1/load-comparison.ru.png)

## Устройство и исходные результаты

Точная сборка Beta; один виртуальный Linux-хост: **AMD EPYC 9V45 96-Core Processor**, четыре выделенных логических CPU (0,1,2,3), 9967 МиБ доступной системе ОЗУ, Java 21. Три прогона для каждого ядра и режима; отдельно 60 секунд с 64 жителями. Без плагинов, один протокольный клиент.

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

[CSV — startup](assets/benchmarks/beta-0.1.0-beta.1/trials.csv) · [CSV — 60s load](assets/benchmarks/beta-0.1.0-beta.1/load-60s.csv) · [Hashes](assets/benchmarks/beta-0.1.0-beta.1/artifact-hashes.txt) · [Visual report MP4](assets/benchmarks/beta-0.1.0-beta.1/summary.ru.mp4?v=motion2)


## Первый запуск с четырьмя видимыми CPU

Необязательный флаг `-Dshalebloom.cache.parallel=true`: рекомендуются 4 видимых CPU и минимум 3 ГиБ ОЗУ. Официальные входные файлы подготовлены, сгенерированный кэш пуст; загрузка по сети не измерялась. Это сравнение запуска, а не работы ядра. В этих замерах параллельный режим оказался медленнее и потребовал больше пиковой памяти; на этой конфигурации оставляем его выключенным.

![Первый запуск с четырьмя видимыми CPU](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.ru.png)

[CSV](assets/benchmarks/beta-0.1.0-beta.1/optional-cache.csv)

![Испытательная среда](assets/benchmarks/beta-0.1.0-beta.1/hardware.ru.png)
Видео — визуальный отчёт по реальным замерам и строкам журналов, не запись игры.
