# Jarvis ChatGPT Helper (Android)

An experimental Android 8+ accessibility helper that watches the **ChatGPT Android app only** and attempts to place the literal text `next` into its editable message field after an accessibility-visible screen change. It **does not press Send**.

## Current behavior

- Target package: `com.openai.chatgpt` (ChatGPT for Android).
- Gemini and other apps are ignored by the accessibility event handler.
- Waits 2.2 seconds after a detected screen-content change, then attempts to insert `next`.
- Leaves a non-empty prompt field untouched.
- The screen-change heuristic does not reliably prove that ChatGPT has finished generating a response.

## Build

A GitHub Actions workflow builds a debug APK on pushes to `main` and on manual workflow dispatch. Open the repository's **Actions** tab and select the latest successful **Android debug build** run to download the `jarvis-debug-apk` artifact.

Build settings:
- Minimum Android version: Android 8.0 (API 26)
- Target SDK: 28
- Java: 17
- Gradle: 8.9
- Android Gradle Plugin: 8.7.3

## Setup on the phone

1. Download the `jarvis-debug-apk` artifact from a successful Actions run.
2. Install the APK on the Android phone.
3. Open Jarvis and choose **Open Accessibility Settings**.
4. Enable **Jarvis ChatGPT helper** in Android Accessibility settings.
5. Open the official ChatGPT Android app. Review any inserted text and send it manually if desired.

## Gemini API key

The Gemini API key is **not used by this current build**. It is not needed for the simple ChatGPT screen-watching and `next` text-insertion behavior. Do not commit an API key to this public repository. If a separate Gemini-powered Jarvis reasoning feature is added later, store the key securely outside source control.

## Limitations and privacy

- This is an experimental implementation. ChatGPT's package name or accessibility UI may change; verify behavior on the actual phone.
- A screen change is only a heuristic. It may trigger before a response is complete or for another UI change.
- Android 8 device manufacturers may stop background services. Continuous 24/7 operation cannot be guaranteed.
- Accessibility permission can expose on-screen content to the service. Enable it only if you understand this access.
- Microphone/voice typing, Gemini API integration, and a release-signed APK are not included.
- The CI workflow builds a debug APK; successful compilation does not prove correct operation on a physical device.

Do not use this as unattended automation. Check the screen and review the inserted text yourself.
