# ARIYAN GLORY PRO MAX — starter project

Android Studio project scaffold: Kotlin + WebView UI + Chaquopy Python 3.13 configuration + foreground-service starter.

## Required build tools
- **Gradle 8.11.1** (the project uses Android Gradle Plugin 8.10.1; Gradle 7.4.2 is too old)
- JDK 17
- Android SDK Platform 35
- Internet connection for Gradle/plugin/dependency downloads

The project includes `gradle/wrapper/gradle-wrapper.properties` pointing to Gradle 8.11.1. If your Android IDE ignores the wrapper and keeps using Gradle 7.4.2, open its Gradle settings and select/install **Gradle 8.11.1** (or a compatible 8.x release accepted by AGP 8.10.1), then sync again.

## Build
- Open this folder in Android Studio.
- Set Gradle JDK to JDK 17.
- Ensure the Gradle distribution is 8.11.1.
- Sync Gradle (internet required).
- Build > Build Bundle(s) / APK(s) > Build APK(s).

## Current scope
This is a starter scaffold, not a finished app or installable APK. The visual UI is a WebView prototype. GitHub repository clone/update/delete, repository browser, dependency manager, live stdout/stderr bridge, and true WindowManager overlay still need implementation and testing.

Safety boundary: it accepts only `python filename.py`, not arbitrary shell commands. Python scripts must be placed under the app-private `files/runner/` directory. Running unknown repository code can expose files or data; only run code you trust.

The generated APK must be built and tested in Android Studio on a real device. Android may stop background work due to force-stop, battery policies, or OEM restrictions.
