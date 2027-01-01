# Hidayet Android

Native Android WebView wrapper for the Hidayet PWA. It requests location permission for the web compass and prayer-time features, uses the Hidayet icon, opens external links in the browser, and shows a bottom AdMob banner.

The app loads `https://b4rtu1.github.io/Hidayet/`. Quran data, prayer times, recitation audio, and ads require internet access.

The build currently uses Google's official AdMob test app and banner IDs. Replace them with your own AdMob IDs before serving live ads. Android 7.0/API 24 is the minimum; new Play Store releases target Android 16/API 36.

## Play Store bundle

The signed release App Bundle is `app/build/outputs/bundle/release/app-release.aab`. It is signed with the upload key in `upload-key.jks`; its credentials are in `upload-key-credentials.txt`. Keep both files private and backed up. Use Play App Signing when creating the Play Console app.

Build it again with Android Studio's **Build > Generate Signed Bundle / APK > Android App Bundle**, choosing the release variant and the saved upload key, or run the local Gradle 8.11.1 distribution with `bundleRelease`.

## Debug APK

Install `app/build/outputs/apk/debug/app-debug.apk` on a phone for local installation. The debug APK is not the file to upload to Google Play.
