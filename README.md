# TalkDeck

TalkDeck is an offline-first Android conversation app built with Kotlin and Jetpack Compose. Its question ideas and suggested answers come from bundled, hand-written templates; no AI service, account, API key, Firebase setup, or network connection is required.

## GitHub APK Build

The workflow in `.github/workflows/android-build.yml` runs on pushes and pull requests to `main` or `master`, and can also be started from the Actions tab. It runs unit/Robolectric tests, builds the debug APK, and uploads it as the `TalkDeck-debug-apk` artifact.

## Local Build

Requires JDK 21 and Android SDK Platform 37.0 with Build Tools 37.0.0:

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
