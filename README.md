# SIT708 Task 5.1 Media and Content Apps

Android Studio project containing both mandatory subtasks from the assignment brief:

1. Sports News Feed App
2. iStream Personal Video Playlist App

## Included features

- Single `MainActivity` with fragment-based navigation
- Sports screen with horizontal featured stories and vertical latest news feed
- Story detail screen with large image, description, related stories, and bookmark toggle
- Bookmarks screen backed by a local Room table
- Login and sign-up screens backed by a local Room database
- iStream home screen with YouTube URL input and embedded player via WebView/iFrame
- Private per-user playlist storage and playlist playback handoff
- Logout flow and basic invalid URL handling

## How to open

1. Open Android Studio.
2. Choose **Open**.
3. Select `C:\Users\heman\OneDrive\Desktop\Sit708PersonalEventPlanner`.
4. Let Gradle sync finish.
5. Run on an emulator or Android device with internet access for YouTube playback.

## Tech stack

- Kotlin
- Room
- Navigation Component
- RecyclerView
- Material 3

## Notes

- Package name remains `com.heman.sit708eventplanner`.
- All sports stories are dummy hardcoded content as allowed by the brief.
- User accounts and playlists are stored locally on the device.
