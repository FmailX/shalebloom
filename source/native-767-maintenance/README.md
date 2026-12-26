# Native 1.21.1 protocol policy — maintenance source update

**Source-only update.** Applies to the native Rust source of Shalebloom 0.2.1-beta. The [published 0.2.1-beta JAR](https://github.com/FmailX/shalebloom/releases/tag/v0.2.1-beta) is unchanged; this patch is for a future build, not a new binary release.

## English

**Fixed**
- Newly generated configuration defaults to `multiversion.versions = "none"`, accurately describing native Minecraft Java 1.21.1 (protocol 767). Existing `"all"` settings remain valid and accept only the native protocol.
- Explicit unsupported version selections now explain the native limit; mismatched clients cannot accidentally be advertised as supported by status rewriting.
- Login and debug diagnostics no longer imply a built-in translator where none exists. The debug test no longer indexes an empty list.

**Verified:** actual Linux network source, 47 unit tests reported passing (the upstream translated-client-only test returns early when no translator is present); 37 configuration tests, 3 native policy tests; 20 real configuration/profile combinations. An isolated TCP test of the changed network source checked both `none` and `all`: 8 status requests advertised only 767, 6 mismatched logins (340/766/768) were rejected before the game admission queue, and 2 native logins reached the admission queue and received login success. The offline Linux native CLI cargo check also passed (5m 49s). This is network-layer QA and a compile check, not a complete server or Windows regression.

**Known limitations:** no built-in cross-version translator is enabled. ViaVersion/ViaBackwards/ViaRewind, external proxies, translated world blocks and inventory interactions still require their own validation. A future block fallback must be visual only, preserving authoritative server block and item identities. No new performance claims.

## Русский

**Изменено**
- В новой конфигурации `multiversion.versions = "none"`: нативно поддерживается Minecraft Java 1.21.1 (протокол 767). Старое значение `"all"` остаётся допустимым и не включает несуществующие трансляторы.
- Явный выбор неподдерживаемой версии выдаёт понятную ошибку; статус не объявляет неподдерживаемые протоколы совместимыми.
- Уточнены сообщения при отказе подключения и диагностике игрока; исправлен тест, обращавшийся к пустому списку.

**Проверено:** реальные исходники сети Linux: 47 тестов сообщили об успешном выполнении (тест старой трансляции пропускает сценарий без трансляторов); 37 тестов конфигурации, 3 теста политики протокола и 20 комбинаций профилей/настроек. Изолированная TCP-проверка обоих значений: 8 запросов статуса показали только 767, 6 несовместимых входов отклонены до игровой очереди, 2 нативных входа получили login success. Проверка компиляции нативного Linux CLI также прошла (5 мин 49 с). Это тест сетевого уровня и компиляции, не полный тест сервера и Windows.

**Ограничения:** межверсионный перевод, ViaVersion/ViaBackwards/ViaRewind и взаимодействие с отображаемыми заменителями блоков ещё требуют проверки. Замена блоков должна быть только визуальной, без изменения реальных блоков или предметов. Новых сравнений производительности нет. Опубликованный JAR не изменён.

## Українська

**Змінено**
- Нова конфігурація використовує `multiversion.versions = "none"`: нативна підтримка Minecraft Java 1.21.1 (протокол 767). Старе значення `"all"` залишається допустимим і не вмикає відсутні транслятори.
- Явний вибір непідтримуваної версії повертає зрозумілу помилку; статус не оголошує непідтримувані протоколи сумісними.
- Уточнено повідомлення під час відмови у з'єднанні й діагностики гравця; виправлено тест, що звертався до порожнього списку.

**Перевірено:** справжній вихідний код мережі Linux: 47 тестів повідомили про успішне виконання (тест старої трансляції пропускає сценарій без трансляторів); 37 тестів конфігурації, 3 тести політики протоколу і 20 комбінацій профілів/налаштувань. Ізольована TCP-перевірка обох значень: 8 запитів статусу показали лише 767, 6 несумісних входів відхилено до ігрової черги, 2 нативні входи отримали login success. Перевірка компіляції нативного Linux CLI також пройшла (5 хв 49 с). Це тест мережевого рівня та компіляції, не повна перевірка сервера та Windows.

**Обмеження:** міжверсійна трансляція, ViaVersion/ViaBackwards/ViaRewind і взаємодія із візуальними замінниками блоків ще потребують перевірки. Заміна має бути лише візуальною, без зміни справжніх блоків або предметів. Нових порівнянь продуктивності немає. Опублікований JAR не змінено.

## Source and verification

- [Patch](native-only-policy.patch) and [exact pre/post SHA-256 manifest](manifest.tsv). Patch SHA-256: `42598b96773397752f9a9cfa98e0426f56274e9e34083cacdcf77c2a642ad63c`.
- Start from the [0.2.1 native source chain](../rust-0.2.1/README.md), applying and verifying the hashes of the release sources. Verify the five exact preimages in this manifest. Then `git apply --check native-only-policy.patch` and `git apply native-only-policy.patch`.
- Targeted tests are included in the patch. From the prepared workspace, run `cargo test -p soulshale-multiversion --lib native_767_tests`, `cargo test -p soulshale-net --lib native_767`, and `cargo test -p soulshale-config --lib native_767`. The actual reported tests were compiled from the changed Rust sources against cached 1.21.1 dependencies. A complete independently reproducible JAR build has not been established.
- Developer: Noxar (@FmailX), AI-assisted. Upstream: Hannes Thöne and Soulshale contributors; [Apache-2.0](../LICENSE) and [NOTICE](../NOTICE) remain intact. [Shalebloom source terms](../SOURCE-TERMS.md) apply only where the relevant rights are held.
