# Stillpoint • Android 8+
Open the folder containing settings.gradle in Android Studio with JDK 17, Android SDK 35 and Gradle 8.9. With Gradle installed run gradle :app:assembleDebug from that folder. No wrapper is bundled.

Alternatively commit the extracted project including .github/workflows/build.yml to a private GitHub repository at its root. Under Actions open Build Stillpoint and download the Stillpoint artifact after success. Extract the APK and open on Android. This is a debug build. Fresh CI runners generate different signing keys so export before uninstalling for a new build. For lasting use build locally with the same signing key.

On POCO pinch the home screen and choose Widgets, then Stillpoint. Resize to 4 × 2 or wider. Open the app to edit today’s entry. Save before exporting. Choose a folder available to Obsidian or copy the Markdown there. Exports contain the entire saved journal in plain text. No automatic sync. Uninstall deletes local entries.

Phases start at 05, 09, 14, 18 and 21 local time. Widget refresh is approximate and may be delayed by battery management. Next manually refreshes. No notifications or network permissions.

Device checks: add two cards, cycle prompts, save a short goal, reopen, test Pause, export and inspect Markdown. Test resizing and overnight rollover. Source prototype with stylized drawn scenery and 30 original prompts. No device build verified.