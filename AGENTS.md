# Project notes

- Build: `gradle assembleDebug` (system Gradle 8.9 at `/opt/gradle-8.9/bin/gradle`).
- SDK at `/opt/android-sdk`; `local.properties` sets `sdk.dir=/opt/android-sdk`.
- JDK 17 at `/usr/lib/jvm/java-17-openjdk`; set `JAVA_HOME` and add `$ANDROID_HOME/cmdline-tools/latest/bin` to PATH for sdkmanager.
- Memory is tight (~2 GB free): keep Gradle `-Xmx` modest; builds rely on swap and may be slow.
- DI is manual via `AppContainer` (no Hilt). New features: add a ViewModel in `AstraViewModelFactory` and a route in `AstraNavHost`.
