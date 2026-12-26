# Shalebloom Releases — Privacy Policy

**Effective date:** 26 December 2026  
**Data controller / operator:** Vladyslav (FmailX / Noxar, Shalebloom Development)  
**Private privacy contact:** [Contact the developer on Discord](https://discord.com/users/571002723294773261)

This policy applies to the Shalebloom Releases Discord bot. It does not replace the privacy policies of Discord, GitHub, or third-party sites reached from a release link.

## 1. Information processed

The Bot polls public Shalebloom release metadata from GitHub and posts release announcements to a configured Discord channel.

- **Discord configuration:** the operator's configured Discord account ID, authorized server and channel IDs, optional manager role ID, preferences such as language and display style, and necessary permission information. IDs and role information are used to authorize commands and send notices only to the configured destination.
- **Command interactions:** Discord supplies the initiating user's ID, role IDs, server/channel IDs, and command arguments. The Bot checks them to authorize the request and perform the command. Ordinary command user IDs, role memberships and message contents are not intentionally written to the Bot's database as user profiles. Authorized configuration changes are saved.
- **Delivery records:** public GitHub release identifiers, delivery status, timestamps and identifiers of the Bot's own Discord announcements are stored locally to avoid duplicate announcements and recover from interruptions. In a pending-delivery recovery, the Bot reads recent history in the configured channel to match its own announcement marker; it does not intentionally retain other users' messages.
- **Operational logs:** technical status messages and error information may be retained by the hosting system for troubleshooting and security. Do not place personal or sensitive information in configuration values or commands.
- **Support requests:** if you privately contact the operator, we may process your Discord identity and the information you voluntarily provide to respond to your request.

The Bot does not request privileged message-content access, collect payment data, inspect direct messages, collect Minecraft player data, or track individual download activity. It does not use Discord API data for advertising, profiling, sale, or AI training.

## 2. Purposes and legal bases

We process necessary configuration, interaction, and delivery information to provide the requested notification service, verify permissions, prevent duplicate announcements and abuse, diagnose failures, and protect the service. For users in the EEA, the relevant basis is performance of the requested service where applicable and our legitimate interests in safe, reliable operation and handling support requests (GDPR Article 6(1)(b) and (f)). We may process information to comply with a legal obligation where required (Article 6(1)(c)).

We do not make automated decisions with legal or similarly significant effects about individuals.

## 3. Recipients and storage

The Bot uses Discord to receive commands and deliver announcements, GitHub to obtain public project releases, and the operator-managed hosting service to run the application. Access to the Bot's stored settings and delivery records is limited to the operator and authorized hosting infrastructure. We do not send Discord user identifiers to GitHub as part of routine release polling. Announcements are visible to people who can access the configured Discord channel. External services have their own privacy policies: [Discord](https://discord.com/privacy) and [GitHub](https://docs.github.com/en/site-policy/privacy-policies/github-general-privacy-statement).

The operator's current hosting region is the European Union (EU). Discord and GitHub may process data internationally in accordance with their respective privacy policies and applicable transfer safeguards. Information about applicable safeguards for the operator's own transfers may be requested through the private contact above.

## 4. Retention and deletion

Configuration records are retained while they are needed to run the configured notification service. Delivery records are retained to prevent duplicate release announcements while the service is active. Technical logs are retained only as long as needed for operation, troubleshooting or security, according to the host's log-retention settings. Support correspondence is retained only as needed to address the request or meet applicable legal obligations.

When the service or configuration is discontinued, or a valid deletion request is received, the operator will remove API data that is no longer needed, subject to applicable legal obligations and Discord's developer requirements. Deleting a Bot record from our local database does not automatically delete Discord messages or Discord's own records. Server administrators can remove the Bot or its posts using Discord's controls.

## 5. Security

We restrict access to the hosting environment, keep credentials separate from public source and release files, and use authenticated HTTPS connections to Discord and GitHub. No online service can guarantee absolute security. If you believe your information has been exposed, contact us privately.

## 6. Your rights

Where applicable, you may request access to, correction or deletion of your personal data, restriction of processing, portability, or object to processing. To exercise your rights, [contact the developer privately on Discord](https://discord.com/users/571002723294773261). We may request reasonable information to verify your authority over the relevant Discord account, but please do not send passwords, bot tokens or unnecessary sensitive documents.

You may also lodge a complaint with your local data protection authority. In Poland, this is the [Personal Data Protection Office (UODO)](https://uodo.gov.pl/en).

## 7. Changes and contact

We may update this policy as the Bot's features or data handling change. The effective date and repository history will identify changes. For questions or requests, use the private Discord contact listed above.
