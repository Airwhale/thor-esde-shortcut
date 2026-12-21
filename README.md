# Thor ES-DE Shortcut

A one-tap way back to ES-DE from the stock Google home screen on the **AYN Thor** dual-screen handheld.

## Why

On the Thor, a home app such as Mjolnir puts ES-DE on the top screen and ES-DE Companion on the bottom one. Opening ES-DE's own icon from the Google launcher only changes the top screen and leaves the bottom one on the Google UI.

This app's icon does what the Home button does instead: it opens the default home app on the top screen, which brings back ES-DE on top and Companion on the bottom.

It pairs with [Thor Android Home](https://github.com/Airwhale/thor-android-home), which goes the other way.

## Install

Download `EsdeShortcut.apk` from [Releases](../../releases) and install it, or run `adb install EsdeShortcut.apk`. Then drag the "ES-DE" icon onto the Google home screen wherever you like.

## Build

`build.sh` builds and signs the APK without Gradle, using only the Android SDK command-line tools (aapt2, javac, d8, zipalign, apksigner). It expects a portable JDK 17 and SDK under `C:\game\tools\android-build`; change the `T=` line to point at yours. A signing key is created on the first build and is never committed.

Target SDK 33, minimum SDK 26.

## Licence

MIT for the code. The icon is the ES-DE logo, taken from the ES-DE app; ES-DE is by Leon Styhre and contributors ([es-de.org](https://es-de.org)).
