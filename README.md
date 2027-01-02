# MyMovieList
MyMovieList is a Kotlin Multiplatform application (Android + iOS) that displays the popular movies of the day according to TMDB API.

More info about the API here: https://www.themoviedb.org/documentation/api

# Installation
Clone or download the project

# Run
- Android: run the `app` module on an Android device (virtual or not)
- iOS: open `iosApp/iosApp.xcodeproj` in Xcode and run the `iosApp` scheme

# Login
The app asks for an email and a password from Firebase Authentication, through its REST API, so Android and iOS share the code. It has no sign-up: create users in the Firebase console, under Authentication > Users.

# End-to-end tests
Every PR to `master` or `develop` runs the [Maestro](https://maestro.dev) flows in `.maestro/` on an Android emulator and an iOS Simulator (`.github/workflows/mobile-e2e.yml`), through [mobile-test-automator](https://github.com/barcellosdeaguiar00-gif/mobile-test-automator). PRs from forks skip them, because GitHub gives those no secrets.

- **Movies**: Hoverfly answers the TMDB calls from `e2e/mocks/hoverfly-simulation.json`, so the run needs no TMDB key. When the app calls a new route, add it to that file.
- **Login**: `login.yaml` logs in through the screen. The other flows start logged in: mobile-test-automator logs in before the run (`mobile-test-automator.config.json`), and the flow opens `mymovies://session?token=...`. Only debug builds accept that link.

The test account comes from the `E2E_ENV` repository secret, one variable per line:

```
FIREBASE_API_KEY=<current_key in app/google-services.json>
MAESTRO_E2E_EMAIL=<test user>
MAESTRO_E2E_PASSWORD=<password>
```

To run the flows against the real TMDB API, install the app built with your own `API_KEY`, export those three variables and run:

```
npx mobile-test-automator run .maestro --platform android --no-hoverfly --config mobile-test-automator.config.json
```

# Technology
 - Kotlin Multiplatform (Android + iOS), shared business logic and UI
 - MVVM + Clean Architecture
 - Compose Multiplatform
 - Flow & Coroutines
 - Koin for dependency injection
 - Ktorfit + Ktor for networking
 - Unit Tests with Mockk and Turbine
 - Github Actions for build & test
 - Maestro end-to-end flows
 - Kodiak automerge

<img src="https://user-images.githubusercontent.com/34826500/219980278-afc99c69-1a43-41ec-a71b-b2dd8ffa9629.png" width="400">
