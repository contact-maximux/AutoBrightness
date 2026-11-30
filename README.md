# AutoBrightness

A minimal Android app for changing the system brightness mode.

## Behaviour

- If adaptive/automatic brightness is OFF, the app enables it.
- If adaptive/automatic brightness is already ON, the app writes the maximum manual brightness setting (`255`).
- The activity closes immediately after the operation. There is no normal app screen.

## Important Android permission

Android requires the user to grant the special **Modify system settings** permission.

On the first launch:
1. Android opens the app's **Modify system settings** page.
2. Enable **Allow modifying system settings**.
3. Return to the app. It performs the action and closes.

This permission cannot be silently granted by an ordinary, unrooted app.

## Build

1. Open this folder in Android Studio.
2. Allow Gradle sync to complete (Android Studio may download the Android Gradle Plugin).
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install the APK and grant the special permission on first launch.

## Brightness limitation

When adaptive brightness is enabled, Android and the phone manufacturer's display policy control the actual brightness. The app writes `255` to the system brightness setting when adaptive brightness is already enabled, but Android/OEM adaptive-brightness logic may immediately override or reinterpret that value. An ordinary third-party app cannot guarantee that the physical display remains at maximum brightness while adaptive brightness is active.

## Project details

- Package: `com.notepad.autobrightness`
- Language: Kotlin
- Minimum Android version: Android 6.0 (API 23)
- Compile/target SDK: 35
