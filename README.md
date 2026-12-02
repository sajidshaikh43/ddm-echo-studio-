# DDM Echo Studio

Android starter project for DDM Echo Studio.

## Build
This project is configured for Android Gradle Plugin 8.5.2 and Kotlin 1.9.24 (JDK 17).
The included GitHub Actions workflow builds a debug APK without requiring a Gradle wrapper on your phone.

## Current status
This is a starter app. It provides a simple interface and microphone permission request.
It is **not** a finished audio editor: real-time echo processing, ping-pong stereo delay,
audio import/export, recording, and equalizer processing still need implementation and testing.

## Build APK on GitHub
Push the contents of this project to a GitHub repository. The workflow at
`.github/workflows/android-build.yml` runs on push and creates a debug APK artifact.
