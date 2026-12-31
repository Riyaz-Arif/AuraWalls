# AuraWalls v0.2 Android Studio source + private admin tool

Open the `AuraWalls` folder in Android Studio, sync Gradle, build and test on an Android device. No APK or device test was possible in this environment.

## Manual premium process
- User taps Premium -> Unlock ₹50, sees app-scoped random App ID, opens UPI app to pay `8292089436@ybl`, then sends App ID and payment reference to WhatsApp `+91 8292089436`.
- Owner independently checks payment and opens **PRIVATE_Admin_License_Generator.html**, checks confirmation, enters App ID, generates signed activation code, and sends it privately.
- User enters code -> RSA-SHA256 signature and exact App ID are checked offline -> Premium activates on this app installation. The private signing key is in the HTML, NEVER publish or share it. Keep private backup; reinstalling can change App ID. No online revocation, refund handling, automatic verification, or recovery is implemented.
- **Important:** This manual UPI activation model is generally not suitable for a Google Play-distributed app selling digital features. Before publishing on Google Play, replace it with compliant Play Billing and purchase verification. Do not launch the manual UPI flow on Play Store without checking applicable policies.

## Wallpaper catalog
- 120 curated **search combinations** (12 themes × 10 moods) linking to Pixabay. These are not 120 bundled/downloadable photo assets. User must visit source and download under its license. Pexels and Pixabay are not licensed as an embedded wallpaper API catalog by this project.

## Other features and limitations
- Local photo import, static wallpaper, native live wallpaper service, rotation-vector parallax, person-only ML Kit depth segmentation (when premium), four-page UI, feedback via email chooser.
- 60fps is an intended ~16ms schedule, not a measured guarantee. Video wallpapers, in-app download gallery, 100+ hosted media files, background removal of arbitrary objects and device-universal compatibility are not implemented.
- No actual build performed. Check Android Studio errors and test before distribution. No broad photo permissions used.
