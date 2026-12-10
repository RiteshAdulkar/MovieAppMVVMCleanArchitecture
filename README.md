# Movie App - MVVM Clean Architecture

A modern Android application for discovering and searching movies using the real **OMDB API**, built with **MVVM Clean Architecture**, **Multi-Module Project Structure**, **Jetpack Compose**, and **Hilt**.

---

## 🏗️ Architecture & Modules

The project strictly adheres to **Clean Architecture** principles separated across decoupled modules:

```
                      ┌──────────────────────┐
                      │        :app          │
                      └──────────┬───────────┘
                                 │
            ┌────────────────────┴────────────────────┐
            ▼                                         ▼
   ┌─────────────────┐                       ┌─────────────────┐
   │  :presentation  │                       │      :data      │
   └────────┬────────┘                       └────────┬────────┘
            │                                         │
            │              ┌─────────────┐            │
            └─────────────►│   :domain   │◄───────────┘
                           └─────────────┘
                                  ▲
            ┌─────────────────────┴───────────────────┐
            │                                         │
   ┌─────────────────┐                       ┌─────────────────┐
   │  :core:network  │                       │ :core:database  │
   └─────────────────┘                       └─────────────────┘
```

- **`:app`**: Application entry point, Hilt setup, UI theme, and Top-level Navigation Graph.
- **`:presentation`**: Jetpack Compose ViewModels (`HomeViewModel`, `SearchViewModel`, `DetailViewModel`, `FavoritesViewModel`) using `StateFlow`.
- **`:domain`**: Pure Kotlin business models (`Movie`, `MovieDetail`), Repository interfaces, and Use Cases (`GetPopularMoviesUseCase`, `SearchMoviesUseCase`, `GetMovieDetailsUseCase`, etc.).
- **`:data`**: Repository implementations, OMDB DTOs, and Extension Mappers (`MovieMapper.kt`).
- **`:core:network`**: Centralized, generic Retrofit and OkHttp client providers.
- **`:core:database`**: Centralized Room Database (`MovieDatabase`), Entity, and DAO for offline Favorites persistence.

---

## 🚀 Tech Stack & Libraries

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) with Material 3 & Responsive `BoxWithConstraints` / `GridCells.Adaptive`.
- **Navigation**: [Navigation Compose 2.8.0](https://developer.android.com/guide/navigation) (Modern Type-Safe Navigation using `@Serializable`).
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android).
- **Networking**: [Retrofit](https://square.github.io/retrofit/) + [OkHttp3](https://square.github.io/okhttp/) (OMDB API integration).
- **Local Persistence**: [Room Database](https://developer.android.com/training/data-storage/room).
- **Asynchronous Flow**: Kotlin Coroutines + `StateFlow` + Flow operators (`debounce`, `distinctUntilChanged`, `flatMapLatest`).
- **Image Loading**: [Coil Compose](https://coil-kt.github.io/coil/compose/).
- **Testing**: JUnit4, Kotlin Coroutines Test (`runTest`, `UnconfinedTestDispatcher`).

---

## 📱 Features

1. **Popular Movies**: Browse movies by dynamic category chips (Marvel, Batman, Avengers, etc.).
2. **Real-time Search**: Debounced search with automatic cancellation of stale network requests using `flatMapLatest`.
3. **Movie Details**: View poster, rating, runtime, genre, director, plot, and actors. Fully adaptive for phones and tablets/landscape mode.
4. **Favorites Persistence**: Save and toggle favorite movies offline powered by Room.

---

## 🧪 Testing

Run unit tests across all modules using Gradle:
```bash
./gradlew test
```

---

## ⚙️ Building the App

1. Clone the repository.
2. Open in **Android Studio**.
3. Build & run on an Android Device or Emulator (API 24+).
