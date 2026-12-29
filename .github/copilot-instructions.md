# TalkDeck — GitHub Copilot Instructions

## Project Overview
- Android app built with Kotlin, Jetpack Compose, Room, and DataStore.
- Application ID: `com.aistudio.talkdeck.kxrmzq` (do not change).
- Source namespace: `com.example` (do not rename source packages).
- Question decks, custom-topic ideas, and suggested answers are bundled/offline. Do not add Firebase, network AI services, API keys, or account requirements.
- Keep built-in decks, navigation, and saved local data usable without internet.

## Build and CI
- CI is defined in `.github/workflows/android-build.yml`; it runs tests and uploads the debug APK.
- Requires JDK 21, Android SDK Platform 37.0, and Build Tools 37.0.0.
- Debug APK output: `app/build/outputs/apk/debug/app-debug.apk`.
- Preserve the existing Android application ID and signing configuration in `app/build.gradle.kts`.
