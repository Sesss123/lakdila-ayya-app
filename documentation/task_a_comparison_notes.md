# Task A - OS, Tools, and Technology Comparison Notes

## Mobile OS Comparison (Assignment Context)

| Aspect | Android | iOS |
|---|---|---|
| Development language | Kotlin / Java | Swift / Objective-C |
| IDE | Android Studio | Xcode |
| Distribution | Play Store + side loading | App Store |
| Device range | Wide (many vendors) | Limited (Apple devices) |
| Customization | High | Moderate |

### Why Android for PrintXpress
- CSE5011 WRIT1 requires native Android implementation.
- Large Sri Lankan user base uses Android mid-range devices.
- Cost-effective development and testing using Android Studio.

## Tools Comparison

| Tool | Purpose | Why Used |
|---|---|---|
| Android Studio | Main IDE | Official Android IDE with emulator, debugger, layout tools |
| Kotlin | Programming language | Modern, concise, beginner-friendly with null safety |
| XML | UI layout language | Clear separation of UI and logic; assignment requirement |
| Room (SQLite wrapper) | Local database | Simple persistence with compile-time query checks |

## Architecture/Technology Choice
- Native Android app with Activities + Fragments.
- Local persistence via Room for offline-first assignment behavior.
- SharedPreferences for login session.
- Local notifications using NotificationChannel + NotificationCompat.
