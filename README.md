# Dummy

A desk robot whose face is an Android phone. Two round eyes on a black screen follow you around,
and when you talk to it, it answers in Tamil.

- **Eyes** that watch you, blink, doze and react. Face tracking runs on the phone.
- **Talks in Tamil** through the Gemini Live API, with your own key. Say "Dummy" or tap the eyes.
- **Turns to look at you** with an optional pan/tilt neck: two servos and an ESP32, over Bluetooth.
- **Reminders, timers, weather and music** by voice.

## What you need

- An Android phone, Android 9 or newer
- A Gemini API key from <https://aistudio.google.com/apikey>, pasted in the app under
  Settings > Device. Never put a key in this repository.
- Optional: an ESP32 and two hobby servos. See [neck/NECK_SETUP.md](neck/NECK_SETUP.md).

## Folders

| Folder | What's in it |
|---|---|
| `app/` | The Android app (Kotlin, Jetpack Compose) |
| `neck/` | ESP32 firmware and wiring for the pan/tilt neck |
| `desk/` | Optional helper for your computer: screenshots and news from coding agents |
| `docs/` | The neck's Bluetooth protocol, and privacy |

## Build

You need JDK 17 or newer and the Android SDK (platform 37).

```
./gradlew testDebugUnitTest assembleDebug
```

The APK appears in `app/build/outputs/apk/debug/`. For a signed release build, set
`DUMMY_KEYSTORE_FILE`, `DUMMY_KEYSTORE_PASSWORD`, `DUMMY_KEY_ALIAS` and `DUMMY_KEY_PASSWORD`, then run
`./gradlew assembleRelease`.

## Controls

| On the eyes | Does |
|---|---|
| Tap | Start or end a conversation |
| Double-tap | Sleep or wake |
| Long-press | Settings |

## License

MIT, see [LICENSE](LICENSE). It covers earlier MIT-licensed code this project contains, so keep that
file in any copy. Models by others are listed in [NOTICE](NOTICE).
