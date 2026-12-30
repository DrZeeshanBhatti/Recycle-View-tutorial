# Recycle View tutorial

Developed by Dr. Zeeshan Bhatti

## Overview
`Recycle View tutorial` (package: `com.drzeeshan.recview`) is a focused Android Studio Java tutorial demonstrating how to populate a `RecyclerView` using a custom `RecyclerView.Adapter` (`TopicAdapter`) and item layout (`item_topic.xml`).

## Learning Objectives
- Adding and configuring `androidx.recyclerview:recyclerview`.
- Writing a custom `RecyclerView.Adapter` and `ViewHolder` (`TopicAdapter`).
- Binding list data to an item layout (`item_topic.xml`) inside `MainActivity`.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `RecyclerView` (`1.3.1`)
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.11.0), `constraintlayout` (2.2.1), `recyclerview` (1.3.1)
- **Design:** Material Components (`com.google.android.material:material` 1.13.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Minimal `RecyclerView` example wired with `TopicAdapter` and `item_topic.xml`.

## Project Structure
```text
Recycle View tutorial/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/recview/
│       │   ├── MainActivity.java
│       │   └── TopicAdapter.java
│       └── res/layout/
│           ├── activity_main.xml
│           └── item_topic.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the cloned project folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational tutorial for teaching `RecyclerView` fundamentals in Android.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
