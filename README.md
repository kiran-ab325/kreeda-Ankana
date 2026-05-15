# Kreeda-Ankana Android App

Kotlin Android implementation of the Sports Ground & Match Organizer blueprint.

## What is included

- Jetpack Compose UI with auth, dashboard, ground booking, challenge board, score wall, team roster, and profile screens.
- Clean package split across `domain`, `data`, and `ui`.
- Room local database with a unique booking index on `groundId + date + startHour`.
- Offline-first booking flow: local write first, remote Firebase transaction when configured.
- Firebase Realtime Database data source prepared for atomic slot reservation.

## Open and run

1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Run the `app` configuration on an emulator or Android device.

The app works locally without Firebase configuration. Bookings, teams, scores, and challenges are saved through Room or shared preferences.

## Enable Firebase sync

1. Create a Firebase Android app with package `com.kreedaankana`.
2. Place `google-services.json` in `app/`.
3. Open `app/build.gradle.kts`.
4. Uncomment:

```kotlin
id("com.google.gms.google-services")
```

5. Sync Gradle again.

Firebase booking writes use a transaction at:

```text
bookings/{groundId}/{date}/{startHour}
```

If that node already exists, the app rolls back the local optimistic booking and shows a conflict message.
