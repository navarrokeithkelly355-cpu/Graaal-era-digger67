# Graal Era Auto Digger

Android Studio / GitHub Actions project for a basic coordinate-based auto tapper.

## Build with GitHub Actions
1. Extract this ZIP.
2. Upload the **contents** of this folder to the root of your GitHub repository. The root must contain `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`, and the `app` folder.
3. Commit and push to the `main` branch, or open Actions and run **Build Android APK** manually.
4. When the workflow succeeds, open the run and download the artifact named `Graal-Era-Auto-Digger-APK`.

## First use
1. Install the generated debug APK on your Android device.
2. Open the app and choose **Open Accessibility Settings**.
3. Enable **Graal Era Auto Digger**.
4. Return to the app, enter screen X/Y coordinates and an interval (at least 150 ms), then tap **Start tapping**.
5. Return to your game. Reopen the app and tap **Stop tapping** to stop.

Accessibility permission is powerful. Enable it only for this app when you intend to use the tapper, and disable it in Android Settings when you are finished. Use the app only where automated tapping is allowed.
