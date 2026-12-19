# Al-Waad 0.3 offline educational demo

Android Studio source only; no APK, no signing key, no Internet permission, no payments or personal data. All amounts are fictional units. The package ends in `.demo` so it does not replace the earlier app.

Open this folder in Android Studio with JDK 17, Android SDK 35 and Gradle 8.9. Sync the project and run on an emulator. If a local Gradle installation is available, `gradle assembleDebug` builds the debug APK. No Gradle wrapper is included. Android build and device execution have not been verified in this environment. The bundled HTML can be opened locally in a browser.

## Build with GitHub Actions
Extract the ZIP into the root of a private GitHub repository, including the hidden `.github` directory. In Actions, select **Build Al-Waad offline demo APK**, then **Run workflow**. After a successful run, download the `al-waad-v0.3-demo-apk` artifact. It contains `app-debug.apk`. The workflow builds and lints the project and checks the debug APK signature. It has not been executed in this environment. No deployment, production signing, or financial service is configured.

## Build locally
Open the extracted project in Android Studio and use Build > Build Bundle(s) / APK(s) > Build APK(s). The output is `app/build/outputs/apk/debug/app-debug.apk`. Use a test device or emulator; the debug build is not suitable for store publication.
