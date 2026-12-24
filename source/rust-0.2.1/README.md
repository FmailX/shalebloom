# Shalebloom — selected native Rust source (0.2.1-beta)

28 real Rust source files reconstructed from the already-public [Soulshale revision](https://github.com/hthoene/soulshale/tree/f0914e99e1509e4eb594141b0d664f8052a58183), [native port patch](../native-port.patch), [0.2.0 delta](../windows-0.2.0/native-0.2.0.patch), and [0.2.1 WorldEdit delta](../worldedit-0.2.1/worldedit-auto-repair.patch). The selection covers native server startup, networking, protocol, chunks, player movement, inventory, commands, world transitions, storage and plugin integration. See [SHA-256 manifest](manifest.tsv). Every file matches the recorded build-source hash after accounting for the publication attribution line. No generated game-data files, official game JAR, or private source checkpoint is included.

This is a browsable, selected source view, **not** a complete standalone Cargo workspace or a claim that the entire JAR can be reproduced. The full public review patch and later deltas remain in their original locations. The Java bootstrap remains a separate component.

## Русский

28 настоящих Rust-файлов версии 0.2.1-beta, восстановленных из уже опубликованных патчей и открытого исходного кода Soulshale. Контрольные суммы сверены с исходниками сборки. Представлены сетевой протокол, команды, чанки, механики игрока, хранение мира и интеграция плагинов. Это выборочная публикация для изучения, а не полный самостоятельный проект Cargo или гарантия воспроизводимой сборки всего JAR.

## Українська

28 справжніх Rust-файлів версії 0.2.1-beta, відновлених з уже опублікованих патчів та відкритого вихідного коду Soulshale. Контрольні суми звірено з вихідними файлами збірки. Представлено мережевий протокол, команди, чанки, механіки гравця, зберігання світу та інтеграцію плагінів. Це вибіркова публікація для ознайомлення, а не повний самостійний проєкт Cargo чи гарантія відтворюваного збирання всього JAR.

## Attribution and licensing

Shalebloom port: Noxar (@FmailX), developed with AI assistance. Upstream Soulshale: Hannes Thöne and contributors. The upstream [Apache-2.0 license](../LICENSE) and [NOTICE](../NOTICE) remain intact. [Shalebloom source terms](../SOURCE-TERMS.md) apply only to original modifications for which the relevant rights are held, not to the underlying upstream code. Nothing here changes third-party rights.
