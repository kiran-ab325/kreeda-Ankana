``markdown
# Kreeda-Ankana (Sports Ground & Match Organizer)
### Standard Operating Procedure (SOP) & Technical Blueprint

Kreeda-Ankana is an offline-first, real-time Android platform built to turn rural sports fields into structured athletic hubs. The platform uses an optimistic concurrency architecture to coordinate sports grounds, match challenges, and verified scores across communities, even in low-connectivity areas.

---

## 1. Project Identity & Vision

### 1.1 Problem Statement
Rural and semi-urban sports facilities face specific operational challenges:
* **Ground Monopolization:** Dominant groups frequently occupy fields during peak hours, preventing fair rotation.
* **Coordination Gaps:** Teams from neighboring villages lack direct ways to schedule friendly matches, leading to calendar conflicts or underutilized fields.
* **No Verified Records:** Athletic milestones and match histories go unrecorded, reducing long-term engagement.

### 1.2 Core Objectives
1. **Deterministic Scheduling:** A time-slotted booking framework that prevents duplicate or overlapping reservations.
2. **Asynchronous Match Coordination:** An open board for challenges with a negotiation and acceptance system.
3. **Verified Community Ledger:** A shared score wall where match histories are logged and confirmed by both team captains.

### 1.3 Design Language
The interface uses a high-contrast theme suited for outdoor visibility:
* **Background:** Dark Charcoal (`#121212`) to save power and minimize glare.
* **Accents:** High-Visibility Electric Lime (`#CCFF00`) and Muted Green (`#99CC00`) for action elements and confirmations.
* **Alerts:** Warning Crimson (`#D32F2F`) for unavailable slots or conflict notices.

---

## 2. System Architecture

The codebase follows Clean Architecture principles organized into three distinct layers:

```
+-------------------------------------------------------------------------+
|                        PRESENTATION LAYER (Jetpack Compose)             |
|   [Screens] <---> [ViewModels (Exposing UI State Flow via StateFlow)]    |
+-------------------------------------------------------------------------+
                                     │
                                     ▼
+-------------------------------------------------------------------------+
|                          DOMAIN LAYER (Business Logic)                  |
|          [Domain Models] <---> [Repository Interfaces]                  |
+-------------------------------------------------------------------------+
                                     │
                                     ▼
+-------------------------------------------------------------------------+
|                        DATA LAYER (State Persistence)                   |
|   [Repositories] <---> [Local: Room DB] & [Remote: Firebase RTDB]       |
+-------------------------------------------------------------------------+
```

### 2.1 Offline-First Sync Mechanics
* **Local Processing:** Bookings are processed immediately within the local SQLite instance (`Room DB`) to ensure quick response times.
* **Cloud Synchronization:** When a network connection is available, the data layer syncs modifications with the remote infrastructure (`Firebase Realtime Database`).
* **Conflict Prevention:** Concurrent bookings are verified through server-side transactions to ensure changes are unique.

---

## 3. Directory & File Tree

```
├── app
│   ├── build.gradle.kts
│   └── src
│       └── main
│           ├── AndroidManifest.xml
│           └── java
│               └── com
│                   └── kreedaankana
│                       ├── MainActivity.kt
│                       ├── data
│                       │   ├── local
│                       │   │   ├── BookingEntity.kt
│                       │   │   ├── KreedaAnkanaDatabase.kt
│                       │   │   ├── MatchHistoryEntity.kt
│                       │   │   └── TeamEntity.kt
│                       │   ├── remote
│                       │   │   └── ChallengeRemoteDataSource.kt
│                       │   └── repository
│                       │       ├── AuthRepositoryImpl.kt
│                       │       ├── ChallengeRepositoryImpl.kt
│                       │       ├── GroundRepositoryImpl.kt
│                       │       ├── ScoreRepositoryImpl.kt
│                       │       └── TeamRepositoryImpl.kt
│                       ├── domain
│                       │   ├── model
│                       │   │   ├── Booking.kt
│                       │   │   ├── Challenge.kt
│                       │   │   ├── ChallengeReply.kt
│                       │   │   ├── Ground.kt
│                       │   │   ├── MatchResult.kt
│                       │   │   └── Team.kt
│                       │   └── repository
│                       │       ├── AuthRepository.kt
│                       │       ├── ChallengeRepository.kt
│                       │       ├── GroundRepository.kt
│                       │       ├── ScoreRepository.kt
│                       │       └── TeamRepository.kt
│                       └── ui
│                           ├── navigation
│                           │   └── NavGraph.kt
│                           ├── screens
│                           │   ├── AuthScreen.kt
│                           │   ├── BookSlotScreen.kt
│                           │   ├── ChallengeBoardScreen.kt
│                           │   ├── DashboardScreen.kt
│                           │   ├── GroundCalendarScreen.kt
│                           │   ├── GroundSelectionScreen.kt
│                           │   ├── PostChallengeScreen.kt
│                           │   ├── ProfileScreen.kt
│                           │   ├── ReplyChallengeScreen.kt
│                           │   ├── ScoreWallScreen.kt
│                           │   └── TeamManagementScreen.kt
│                           └── theme
│                               ├── Color.kt
│                               ├── Theme.kt
│                               └── Type.kt
└── settings.gradle.kts
```

---

## 4. Technical Database Blueprints

### 4.1 Room Entity Schema

```kotlin
@Entity(
    tableName = "bookings",
    indices = [Index(value = ["groundId", "date", "startHour"], unique = true)]
)
data class BookingEntity(
    @PrimaryKey val id: String,
    val groundId: String,
    val teamId: String,
    val teamName: String,
    val date: String,          // ISO-8601 Format: YYYY-MM-DD
    val startHour: Int,       // 24-hour integer format (e.g., 16)
    val endHour: Int,         // 24-hour integer format (e.g., 17)
    val sport: String,
    val isSynced: Int         // Binary flag: 0 = Pending Sync, 1 = Synced
)
```

### 4.2 Remote NoSQL Path Tree

```json
{
  "bookings": {
    "ground_id_01": {
      "2023-11-20": {
        "16": {
          "id": "f89ca2-019b",
          "teamId": "team_alpha_09",
          "teamName": "Janapura Spikers",
          "startHour": 16,
          "endHour": 17,
          "sport": "Volleyball"
        }
      }
    }
  },
  "challenges": {
    "challenge_id_77": {
      "id": "challenge_id_77",
      "challengerTeamId": "team_alpha_09",
      "challengerTeamName": "Janapura Spikers",
      "challengerVillage": "Janapura",
      "sport": "Volleyball",
      "targetDate": "2023-11-25",
      "status": "OPEN",
      "timestamp": 1699945200000
    }
  }
}
```

---

## 5. Concurrency & Double-Booking Prevention

To ensure scheduling integrity across multiple devices running simultaneously on variable networks, the platform checks for potential conflicts at two levels:

```
[USER BOOKING INITIATION]
           │
           ▼
┌──────────────────────┐
│  Room Persistence   │ ──► Unique Constraints Validate (groundId + date + startHour)
└──────────┬───────────┘     On Failure: Throw SQLiteConstraintException & Abort
           │
           ▼ Local Validation Passed (isSynced = 0)
┌──────────────────────┐
│ Firebase Database    │ ──► Execute runTransaction() At Destination Coordinate Path
└──────────┬───────────┘
           ├─► If Path Empty: Confirm Node, Commit Node, Set isSynced = 1
           └─► If Path Occupied: Reject, Trigger Rollback, Display Error UI
```

### 5.1 Cloud Isolation Implementation Example

```kotlin
val remotePath = "bookings/${booking.groundId}/${booking.date}/${booking.startHour}"
val nodeReference = firebaseDatabase.getReference(remotePath)

nodeReference.runTransaction(object : Transaction.Handler {
    override fun doTransaction(currentData: MutableData): Transaction.Result {
        // If snapshot data exists, another device secured the slot first
        if (currentData.value != null) {
            return Transaction.abort()
        }
        // Slot is open; assign record mapping payload safely
        currentData.value = mapOf(
            "id" to booking.id,
            "teamId" to booking.teamId,
            "teamName" to booking.teamName,
            "sport" to booking.sport
        )
        return Transaction.success(currentData)
    }

    override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
        if (committed && error == null) {
            // Transaction succeeded; update local sync status to 1
        } else {
            // Transaction failed or was aborted; notify presentation layer to display conflict warning
        }
    }
})
```

---

## 6. App Navigation & Flow Blueprint

The app operates as a state machine. The table below outlines user transitions across the 11 key interfaces via the `CentralNavGraph`:

```
                    ┌──────────────┐
                    │  Login / UI  │
                    └──────┬───────┘
                           │ Authenticated
                           ▼
                    ┌──────────────┐
                    │  Dashboard   │
                    └──────┬───────┘
                           │
       ┌───────────────────┼───────────────────┐
       ▼                   ▼                   ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ Ground Select│    │ChallengeBoard│    │  Score Wall  │
└──────┬───────┘    └──────┬───────┘    └──────────────┘
       │                   │
       ▼                   ▼
┌──────────────┐    ┌──────────────┐
│GroundCalendar│    │ Reply/Negoti │
└──────┬───────┘    └──────────────┘
       │
       ▼
┌──────────────┐
│BookSlot Form │
└──────────────┘
```

| Source Screen | Action Trigger | Target Destination Screen | Forward Arguments Passed | Backward / Pop Execution Policy |
| :--- | :--- | :--- | :--- | :--- |
| **1. Auth / Login** | Successful profile lookup or registration sequence completion. | **2. Home / Dashboard** | None. | Clear entire auth backstack history; make Dashboard root entry. |
| **2. Home / Dashboard** | Selection of primary "Book Ground Slot" quick action trigger. | **3. Ground Selection** | None. | Retain Dashboard instance state history. |
| **3. Ground Selection** | Tap on a field profile card row. | **4. Ground Calendar** | `groundId: String` | standard return pathway to Ground Selection. |
| **4. Ground Calendar** | Selection of an available (Green) hourly timetable cell block. | **5. Book Slot Form** | `groundId: String`, `hour: Int` | Retain calendar configurations on fallback navigation. |
| **5. Book Slot Form** | Click on "Process Atomic Allocation" button. | **2. Home / Dashboard** | None. | Flash confirm notification; clear intermediate calendar backstack. |
| **2. Home / Dashboard** | Selection of secondary "Post Open Challenge" dashboard trigger. | **7. Post New Challenge** | None. | Standard single-top backward transition. |
| **2. Home / Dashboard** | Global bottom utility tab selection bar activation loop. | **6. Challenge Board Feed** | None. | Clear intermediate stack layers to root state level safely. |
| **6. Challenge Board Feed**| Tap on an open row card challenge tracking element. | **8. Reply to Challenge** | `challengeId: String` | Retain background challenge feed tracking state. |
| **8. Reply to Challenge**| Click on "Accept Match" confirmation trigger. | **6. Challenge Board Feed**| None. | Dismiss navigation profile instance cleanly. |
| **2. Home / Dashboard** | Navigation drawer or bottom bar profile selector click. | **9. Score Wall Ledger** | None. | Standard return pathway to Dashboard. |
| **2. Home / Dashboard** | Global structural management navigation option link. | **10. Team Roster Management**| None. | Standard single-top backward transition. |
| **2. Home / Dashboard** | Main drawer config or profile settings icon invocation. | **11. Profile Settings** | None. | If "Logout" is triggered, purge application states and route to Auth. |

---

## 7. Setup & Execution Guide

### Step 1: Clone and Configure Environment Dependencies
Ensure your development environment targets Android API Level 34 (Android 14) and uses Java 17 toolchains. Paste the following dependency definitions into your module-level build file:

```kotlin
// app/build.gradle.kts
dependencies {
    // Jetpack Compose Toolkit Core UI Elements
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Room SQLite Caching Engine Components
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // Firebase Realtime Infrastructure Backend Libraries
    implementation(platform("com.google.firebase:firebase-bom:32.7.2"))
    implementation("com.google.firebase:firebase-database-ktx")
    implementation("com.google.firebase:firebase-auth-ktx")
}
```

### Step 2: Integrate Firebase Service Configuration
1. Open the [Firebase Console](https://console.firebase.google.com/).
2. Create a new project named `Kreeda-Ankana`.
3. Register your Android app using the package name `com.kreedaankana`.
4. Download the `google-services.json` file and place it in your project's `/app` directory.
5. In the Firebase Console, go to **Build > Realtime Database** and click **Create Database**. Set your preferred server location.
6. Select **Start in test mode** to apply open rules during development, then update the security definitions under the **Rules** tab as shown below:

```json
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null",
    "bookings": {
      "$ground_id": {
        "$date": {
          "$hour": {
            ".validate": "!data.exists() || !newData.exists()"
          }
        }
      }
    }
  }
}
```

### Step 3: Run the Local Build System
1. Sync your project with the updated Gradle files.
2. Connect your target physical testing device or launch an active Android Emulator instance running API 24 or higher.
3. Click **Run 'app'** within Android Studio to build and install the debug APK.

---

## 8. Implementation Roadmap

```
+---------------------------------------------------------------------------------------------------------+
|                                    5-PHASE RUNTIME MILESTONE MATRIX                                     |
+---------------------------------------------------------------------------------------------------------+
|  MILESTONE 1             │  MILESTONE 2             │  MILESTONE 3             │  MILESTONE 4 & 5       |
|  [Core Infrastructure]   │  [Local Storage Engine]  │  [Remote Sync & Live]    │  [Polish & Production] |
|                          │                          │                          │                        |
|  - Configure toolchains  │  - Initialize Room DB    │  - Connect Firebase SDK  │  - Add double-booking  |
|  - Setup high-contrast   │  - Implement local DAOs  │  - Stream active feeds   │    prevention checks   |
|    sporty layout theme   │  - Build calendar grid   │  - Add real-time chat/   │  - Optimization and    |
|  - Register basic routes │    time-slot view screens│    challenge replies     │    final release build |
+---------------------------------------------------------------------------------------------------------+
```

### Verification Checkpoints for Students & Interns
* **Milestone 1:** The app should launch into the onboarding screen with the high-contrast sporty theme correctly applied.
* **Milestone 2:** Selecting a time slot on the calendar grid should save the booking to the local Room database and visually mark the slot as reserved.
* **Milestone 3:** Creating a challenge on one device should instantly display it on a second device's challenge board feed.
* **Milestone 4:** Simulating simultaneous booking requests on the same slot must successfully confirm one reservation while displaying a conflict warning to the second user.
* **Milestone 5:** The app should handle network disconnections gracefully, allowing users to browse cached data and queue bookings offline for later synchronization.
```