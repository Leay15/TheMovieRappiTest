# Repository Guidelines

## Agent Guide
- Refer to `docs/ANDROID_BEST_PRACTICES.md` for Android development principles and testing practices.

## Project Structure & Module Organization
- `app/` is the main Android application module.
- Source code lives in `app/src/main/java/com/rappi/themovietestrappi/`, organized by feature and MVP layers.
- UI resources are in `app/src/main/res/` (layouts, drawables, strings).
- Unit tests live in `app/src/test/`; instrumentation tests in `app/src/androidTest/`.
- Room schemas are generated under `app/schemas/` and used by instrumentation tests.

## Architecture Overview
- The app follows MVP with Clean Architecture principles (feature packages include `presentation`, `view`, `interactor`, `model`, and DI setup like `component`/`module`).
- Networking is centralized under `net/` (Retrofit interfaces + `DataConfiguration`).
- Persistence is under `persistencia/` (Room entities, DAOs, type converters).

## Build, Test, and Development Commands
- `./gradlew assembleDebug` builds a debug APK.
- `./gradlew installDebug` installs the debug APK on a connected device/emulator.
- `./gradlew test` runs local JVM unit tests.
- `./gradlew connectedAndroidTest` runs instrumentation tests with Espresso.
- `./gradlew clean` clears build outputs.

## Coding Style & Naming Conventions
- Kotlin/Java use 4‑space indentation and standard Android Studio formatting.
- Packages are lowercase (e.g., `com.rappi.themovietestrappi.topRated`).
- Classes use `PascalCase` and functions/variables use `camelCase`.
- XML resource names use `lower_snake_case` (e.g., `activity_movie_detail.xml`).

## Testing Guidelines
- Unit tests: JUnit4 in `app/src/test/`.
- Instrumentation tests: AndroidX Test Runner + Espresso in `app/src/androidTest/`.
- Name tests by behavior (e.g., `TopRatedInteractorImplTest`).
- Run Room migration tests with schemas under `app/schemas/`.

## Commit & Pull Request Guidelines
- Commit history uses short, sentence‑style Spanish messages (e.g., “Se actualiza Readme”); keep messages concise and descriptive.
- PRs should include: a brief summary, linked issue/ticket if applicable, and screenshots for UI changes.
- Call out API or persistence changes explicitly in the PR description.

## Configuration & Security Tips
- API constants live in `app/src/main/java/com/rappi/themovietestrappi/net/DataConfiguration.kt`; avoid committing real keys when rotating or replacing them.
