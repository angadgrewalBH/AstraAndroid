# AstraAndroid

Astra is an independent, native Android AI assistant. This repository contains
**Milestone 0**: the project foundation — a modular, premium dark Compose app
with the full architecture in place for the assistant features that follow.

## Stack

- Kotlin 2.0 + Jetpack Compose (Material 3)
- Gradle 8.9 + Android Gradle Plugin 8.5.2
- Coroutines & Flow, Room, manual DI (`AppContainer`)
- Target: Samsung Galaxy S24 Ultra (compileSdk/targetSdk 35, minSdk 26)

## Project layout

```
app/src/main/java/com/astra/android/
├── app/                  Application, MainActivity, DI container, navigation
├── core/ui/              Theme + shared Compose components
├── core/permissions/     PermissionManager + permission constants
├── core/network/         ConnectivityObserver / NetworkMonitor
├── core/database/        Room database, entities, DAOs
├── data/providers/       AI provider model + registry
├── data/repository/      Settings / AiProvider / Diagnostics repositories
└── feature/
    ├── assistant/        Dashboard
    ├── overlay/          Floating assistant configuration
    ├── voice/            Voice configuration
    ├── screenvision/     Screen vision configuration
    ├── automation/       Automation configuration
    ├── settings/         General settings
    ├── memory/           Memory & privacy
    ├── permissions/      Permission management
    └── diagnostics/      Connection status & diagnostics
```

## Build instructions

Prerequisites: JDK 17, Android SDK (platform 35, build-tools 35.0.0), Gradle 8.9.

```bash
# Using the system Gradle
gradle assembleDebug

# Or via the wrapper
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

Set `ANDROID_HOME` (or `local.properties`'s `sdk.dir`) to your SDK location.
This sandbox uses `sdk.dir=/opt/android-sdk`.

## Status

- Milestone 0 (foundation + screens): **complete**
- Milestone 1 (real assistant runtime): **not started**
