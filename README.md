# Jarvis Next Assistant (Android)

An experimental Android 8+ helper that can place the literal text `next` into a supported Gemini screen's editable message field after the visible screen has been quiet for a short delay. It **does not press Send**.

## Build

A GitHub Actions workflow builds a debug APK on pushes to `main` and on manual workflow dispatch. Open the repository's **Actions** tab and select the latest successful **Android debug build** run to download the `jarvis-debug-apk` artifact.

Build settings:
- Minimum Android version: Android 8.0 (API 26)
- Target SDK: 28
- Java: 17
- Gradle: 8.9
- Android Gradle Plugin: 8.7.3

## Setup on the phone

1. Install the debug APK from the Actions artifact.
2. Open Jarvis and choose **Open Accessibility Settings**.
3. Enable **Jarvis Gemini helper** in Android Accessibility settings.
4. Open Gemini. When the screen changes, Jarvis waits briefly and attempts to put `next` in the editable message field.
5. Check the text before sending it yourself.

## Important limitations

- This is an early implementation. Gemini's app package names and accessibility view structure can change, so detection and text insertion are **not yet verified** against a real Gemini session.
- A screen change is only a heuristic for a finished response. It can trigger at the wrong time; always review the inserted text.
- Android 8 device manufacturers may stop background accessibility services. 24/7 operation cannot be guaranteed.
- Accessibility permission lets the service inspect on-screen content in the configured apps. Enable it only if you understand this access.
- Microphone/voice typing and Gemini API integration are not included. Do not put API keys in this repository.
- No release APK, signing key, or device test is included. The workflow creates a debug APK only.

Contributions and device testing are needed before treating this as production-ready.
