# BungeeCord and Velocity: protocol 767 command completion fix

Source-only patch for the Minecraft 1.21.1 Rust port, based on Soulshale by Hannes Thöne and contributors (Apache-2.0). The released Shalebloom 0.2.1-beta is unchanged; the following is verified on a private rebuilt Linux candidate, not on Windows or a public release.

The stock JAR disconnected clients through BungeeCord build 2121 because internal `minecraft:trigger.objectives` was advertised as a client-side command suggestion provider. This patch maps server-local names to the official `minecraft:ask_server` identifier, retaining the registered server-side provider. Apply only to the matching native file preimage:

- Before: `6ee65069ea70e5e0b9a1e58ca38b263f0fecc1321828f1df62ece7eaad1e4cdc`
- After: `2e5b1be51b6f8fa5f745a992042515c99271249711d54851d80e69dcd355131f`
- Full offline Linux build passed (release-fast); exact native third-party license comparison passed.
- Private Linux candidate: BungeeCord build 2121 and Velocity 3.5.1 build 615, actual protocol 767 clients. For each proxy: join and initial chunks, command graph, trigger objective completion on both backends, lobby → second → lobby switching, exact forwarded UUID and client IP, direct backend refusal. Bungee also rejected forged legacy data from an untrusted loopback source on both backends. All isolated servers stopped and saved cleanly.

Offline identity was used only in an isolated loopback test. Production users must restrict the backend port to trusted proxy addresses, authenticate players at the proxy, and prefer signed Velocity modern forwarding when possible. This is not a blanket claim about every proxy feature, plugin or Windows build.

Русский: исправление исходников для автодополнения команд; закрытая Linux-сборка успешно прошла реальный вход, переход между двумя серверами, сохранение UUID/IP, защиту бэкенда и подсказки команд через BungeeCord и Velocity. Опубликованный JAR пока не изменён.

Українська: виправлення вихідного коду для автодоповнення команд; закрита Linux-збірка успішно пройшла реальний вхід, переходи між двома серверами, збереження UUID/IP, захист бекенду та підказки команд через BungeeCord і Velocity. Опублікований JAR поки не змінено.
