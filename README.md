# RBIM

**An offline barangay census app for Android**, at an early stage.

*Part of [uyanArch](https://github.com/hanzoolo/uyanArch)'s projects.*

<img src="docs/screenshots/household-list.png" width="30%" alt="Household list">

*The household list on an Android emulator, with sample records placed in its database.*

## Where it stands

- A Room database for households (number, head, purok, barangay, municipality).
- A household list and a detail screen.
- An add-household form exists in the code but is not wired into the app yet, so there is no way to add a record from the UI.
- Known layout issue: the first line of each screen sits under the status bar.

## Stack

- Java, Android SDK (Gradle Kotlin DSL)
- Room for the local database (`app/src/main/java/com/example/rbim/database/`)
- Screens in `app/src/main/java/household/`

## Build

Open the folder in Android Studio, or:

```sh
./gradlew assembleDebug
```

## License

MIT, see [LICENSE](LICENSE).
