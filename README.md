# CineMax

A native Android movie browser and search app built with Kotlin and Jetpack Compose.

## Overview

CineMax is an Android app for discovering and browsing movies. The home screen shows several horizontally-scrolling carousels and lists of movies grouped by genre-flavoured keyword categories (action, comedy, horror, sci-fi), a dedicated search screen with infinite-scroll pagination, and a movie details screen showing full metadata (plot, cast, ratings, box office, etc.) for a selected title. All movie data comes from the public OMDb API.

## Problem it solves

Gives users a fast, curated way to browse and search movies on Android with a modern Compose UI, without needing to build or maintain a movie database — it's a thin, well-structured client over OMDb's search/detail endpoints.

## Key features

- **Curated home feed**: four hand-picked keyword lists (e.g. "Batman", "Warrior", "Heist" for action; "Haunted", "Demon", "Ghost" for horror) are used to query OMDb and populate themed carousels/horizontal lists, giving the home screen a "browse by mood/genre" feel despite OMDb having no native genre filter.
- **Infinite-scroll search**: `SearchScreen` paginates through OMDb search results, tracking current page and last-page state in the ViewModel and appending results as the user scrolls.
- **Movie details screen**: fetches full metadata by IMDb ID (title, year, rating, runtime, genre, director, cast, plot, awards, poster, box office, etc.) via `getMovieById`.
- **Sealed `UiState` pattern** (`Loading` / `Success` / `Error`) driving the search screen's loading/error/empty states cleanly through Compose recomposition.
- **Coil** for async image loading (posters) and **Accompanist Navigation Animation** for animated transitions between screens via Jetpack Navigation Compose.

## What's unique about it

- **Keyword-list curation over a keyword-less API**: OMDb only supports title search, not genre browsing, so the app fakes genre-based discovery by mapping curated keyword lists to UI sections, all resolved through the same `searchMovies` endpoint.
- **Single-Activity, fully Compose UI** with a small, explicit `MovieViewModel` (no repository/DI framework) directly wrapping a Retrofit service — a minimal, easy-to-read MVVM setup without extra architectural layers.

## Tech stack

- Kotlin, Jetpack Compose (Material 3 + Material icons extended)
- Jetpack Navigation Compose + Accompanist Navigation Animation
- Retrofit2 + Gson converter for OMDb API calls
- Coil (Compose) for image loading
- AndroidX Lifecycle (ViewModel + `viewModelScope` coroutines)
- Gradle Kotlin DSL (`build.gradle.kts`), Android Gradle Plugin 8.10, min SDK 24 / target SDK 35 / compile SDK 36

## Setup / running instructions

1. Open the project in Android Studio (Giraffe or newer recommended for AGP 8.10 / Kotlin 2.0).
2. Let Gradle sync (uses the version catalog in `gradle/libs.versions.toml`).
3. The app currently uses a hardcoded OMDb API key in `app/src/main/java/com/example/cinemax/models/MovieModel.kt` (`WeatherApi.API_KEY`) — replace it with your own free key from https://www.omdbapi.com/apikey.aspx before building.
4. Run on an emulator or device (min SDK 24) via Android Studio's Run button, or from the command line:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Unit and instrumented tests:

```bash
./gradlew test
./gradlew connectedAndroidTest
```
