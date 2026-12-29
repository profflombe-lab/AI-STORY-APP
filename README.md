# TalkDeck

TalkDeck is an Android (Kotlin + Jetpack Compose) conversation and discussion platform with offline-first question decks and an optional Firebase AI Helper.

## Required Firebase Configuration

APK builds now **fail loudly** if `app/google-services.json` is missing, so an APK can never be produced silently without Firebase initialization resources. Both previous warning/passthrough overrides have been turned off:

- `app/build.gradle.kts`: `missingGoogleServicesStrategy = MissingGoogleServicesStrategy.ERROR`
- `gradle.properties`: `googleServices.missing.passthrough=false`

Do **not** fabricate Firebase credentials or replace the Firebase AI integration. Supply the real `google-services.json` from your existing Firebase project registered for Android package:

```
com.aistudio.talkdeck.kxrmzq
```

Ensure Firebase AI Logic is enabled in that project. For release builds using Firebase App Check (reCAPTCHA), keep `recaptcha_site_key` configured in `app/src/main/res/values/firebase_applet_config.xml`.

## GitHub Actions Setup

The workflow at `.github/workflows/android-build.yml` runs unit/Robolectric tests and builds the debug APK on pushes, pull requests, and manual runs.

### Required Repository Secret

Add this secret under **GitHub repository → Settings → Secrets and variables → Actions → New repository secret**:

| Secret name | Required | Value |
| --- | --- | --- |
| `GOOGLE_SERVICES_JSON` | Yes (unless `app/google-services.json` is already present in the checkout) | Full contents of your Firebase project's `google-services.json` (raw JSON **or** base64-encoded). |

To base64-encode locally (optional):

```bash
base64 -w 0 app/google-services.json
```

The workflow injects `app/google-services.json`, validates its structure and package name (`com.aistudio.talkdeck.kxrmzq`) without printing secret values, runs the build and tests, and removes the injected file afterward.

### Optional Release Signing Secrets

If all three secrets below are configured, the workflow also builds and uploads a signed release APK and AAB:

| Secret name | Required | Value |
| --- | --- | --- |
| `RELEASE_KEYSTORE_BASE64` | For release builds | Base64-encoded upload keystore (`.jks`) containing alias `upload`. |
| `STORE_PASSWORD` | For release builds | Keystore password. |
| `KEY_PASSWORD` | For release builds | Key password for alias `upload`. |
| `RECAPTCHA_SITE_KEY` | Optional (overrides `firebase_applet_config.xml`) | reCAPTCHA Enterprise Android site key for release App Check. |

For debug builds, the workflow restores `debug.keystore` from `debug.keystore.base64` (or generates a standard fallback debug keystore with `keytool` if absent).

### Getting Firebase AI Helper Working on a Phone Installed from GitHub Actions

- **Release APK (recommended for phones):** Uses Firebase App Check with `RecaptchaAppCheckProviderFactory` automatically using `recaptcha_site_key` — no per-device debug token is needed once your release keystore secrets and valid reCAPTCHA Enterprise Android key are configured.
- **Debug APK (sideloaded directly):** Uses `DebugAppCheckProviderFactory`. Because sideloaded debug APKs do not receive a launch `FIREBASE_APPCHECK_DEBUG_TOKEN` Intent extra, copy the generated debug token from Logcat (`adb logcat | grep DebugAppCheckProvider`) on that device and register it in **Firebase Console → App Check → Apps → Manage debug tokens**, or install the signed release build instead.

## Local Builds

1. Place your Firebase project's `google-services.json` at `app/google-services.json`.
2. Run:

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug
```
