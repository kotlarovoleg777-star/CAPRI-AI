# CAPRI AI — Android project

Lightweight native Android chat app for Redmi Note 8 Pro and other Android 8.0+ devices.

## Features
- Native Android UI; no heavy image/animation dependencies.
- Russian-language Capri persona.
- Conversation history saved locally.
- Configurable OpenAI-compatible Chat Completions endpoint, API key, and model.
- Network requests run off the UI thread.
- Sends a short recent conversation window to reduce latency and token use.

## Build an APK
1. Install Android Studio (or Android SDK + Gradle) on a computer.
2. Open this folder as an existing project.
3. Let Android Studio download Gradle and Android Gradle Plugin dependencies.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

The build environment used to prepare this source did not include Android SDK, Gradle, or an APK compiler, so an APK binary is not included.

## Configure the AI
Open CAPRI AI > gear icon and enter:
- API endpoint: `https://api.openai.com/v1`
- API key: your own API key from your provider
- Model: a model available to your account, e.g. `gpt-4o-mini`

The app appends `/chat/completions` to the endpoint. Use only an HTTPS provider you trust. API usage may incur charges. The key is stored in the app's private local preferences; do not share the device or key.

## Notes
- minSdk 26 (Android 8.0).
- No microphone, location, contacts, or storage permissions.
- This is an initial build: no streaming tokens, voice, avatar animation, or cloud sync.
