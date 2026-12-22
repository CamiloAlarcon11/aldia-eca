# AlDía ECA

*[Versión en español](README.md)*

Android app for reminders and recurring payments. It works without an account and without a connection: data stays on the phone.

> **Status: under development.** The base project builds and runs, but the app does not have user-facing features yet. Anything marked "planned" below is the plan, not something that exists today.

## Idea

Register a responsibility in seconds and get a reliable alert on time. The app adapts its wording to the kind of reminder:

| Kind | Examples | Notification buttons |
| --- | --- | --- |
| Bill | Phone, electricity, water, rent | Paid / Not yet |
| Activity | Water the plants, take out the trash | Done / Later |
| Important date | Birthday, doctor appointment | Got it / Remind me later |

## Goals

- Create a common reminder in under 10 seconds.
- Never lose or duplicate alerts after a reboot or an app update.
- Keep the payment history.
- Keep all data on the device, with no account and no internet permission.

## Planned MVP features

- Create, edit, complete and delete reminders.
- Repetition: once, daily, every N days, weekdays, monthly and yearly.
- Local alerts with actions from the notification, even when the app is closed.
- Bills with due date, amount, status and payment history.
- "Today" screen with overdue items, today's items and upcoming ones.
- Categories, light and dark theme.

Details are in [docs/requisitos.md](docs/requisitos.md) (in Spanish).

## Tech stack

**In use:**

- Kotlin
- Jetpack Compose with Material 3
- Gradle with Kotlin DSL and a version catalog

**Planned, not added yet:** Room, DataStore, coroutines and Flow, Hilt, WorkManager and AlarmManager.

## Architecture

Layered MVVM with unidirectional data flow. The domain layer knows nothing about Android.

| Module | Contents | Depends on |
| --- | --- | --- |
| `:app` | Screens, ViewModels, navigation | The three `core` modules |
| `:core:domain` | Models, recurrence rules, use cases | No Android |
| `:core:data` | Database and repositories | `:core:domain` |
| `:core:notifications` | Alarms and notifications | `:core:domain` |

Decisions and the alternatives considered are in [docs/decisiones](docs/decisiones) (in Spanish).

## Running it

Requirements: a recent Android Studio (tested with Rabbit 3 | 2026.2.3). It ships with its own JDK.

```bash
git clone https://github.com/CamiloAlarcon11/aldia-eca.git
```

1. Open the `aldia-eca` folder in Android Studio and wait for Gradle to sync.
2. Pick an emulator or a phone running Android 8.0 (API 26) or later.
3. Press **Run**.

To run the domain tests:

```bash
./gradlew :core:domain:test
```

On Windows use `.\gradlew.bat` instead of `./gradlew`.

## Screenshots

Pending: they will be added once the screens are implemented.

## License

[Apache 2.0](LICENSE)

## Author

Edgar Camilo Alarcon Ayala
