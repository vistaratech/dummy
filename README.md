<p align="center">
  <img src="docs/images/banner.svg" alt="Dummy, a phone with two glowing round eyes that look around and blink" width="100%">
</p>

<p align="center">
  <b>Tony Stark had DUM-E. This one lives on your desk, wears a phone for a face, and talks to you in Tamil.</b>
</p>

<p align="center">
  <img alt="Made in India" src="https://img.shields.io/badge/Made_in-India-FF9933">
  <img alt="Speaks Tamil" src="https://img.shields.io/badge/Speaks-Tamil-c2272d">
  <img alt="Android 9 or newer" src="https://img.shields.io/badge/Android-9%2B-3DDC84?logo=android&logoColor=white">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-Compose-7F52FF?logo=kotlin&logoColor=white">
  <img alt="ESP32" src="https://img.shields.io/badge/Neck-ESP32-E7352C?logo=espressif&logoColor=white">
  <a href="https://github.com/vistaratech/dummy/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/vistaratech/dummy?label=Download&color=c2272d"></a>
  <a href="LICENSE"><img alt="MIT license" src="https://img.shields.io/badge/License-MIT-f2b632"></a>
</p>

<p align="center">
  <a href="#try-it">Try it</a> ·
  <a href="#talk-to-it">Talk to it</a> ·
  <a href="#how-it-works">How it works</a> ·
  <a href="#give-it-a-neck">Give it a neck</a> ·
  <a href="#join-in">Join in</a>
</p>

## Why "Dummy"?

In the Iron Man films, Tony Stark's workshop helper is DUM-E: a clumsy robot arm that gets scolded all
day, and still hands him what he needs when it matters most. Everyone deserves a helper like that. And
in India, it should understand you when you talk the way you talk at home.

So this is Dummy. No billionaire's workshop needed: an Android phone, a free API key, and, when you're
ready, an ESP32 and two small servos.

## What it does

| | |
|---|---|
| 👀 **Looks alive** | Two glowing eyes that follow your face, blink, daydream, doze off and wake when you come back |
| 🗣️ **Talks Tamil** | Everyday spoken Tamil, not textbook Tamil. Mix in English and it still follows |
| 📷 **Sees what you show it** | Hold something up and ask what it is. It only takes a photo when you ask |
| ⏰ **Helps out** | Timers, reminders, weather, music and focus sessions, all by voice |
| 🤖 **Turns to face you** | With the optional neck, its head follows you around the room |
| 🔒 **Respects your privacy** | Face tracking stays on the phone, and one phrase switches the camera and microphone off |

## Try it

**[⬇ Download Dummy.apk](https://github.com/vistaratech/dummy/releases/latest/download/Dummy.apk)** for any
Android phone with Android 9 or newer.

1. Open the downloaded file on the phone. Android asks once to allow installing from your browser: allow it.
2. Open **Dummy**, allow the camera and microphone, and stand the phone sideways.
3. Get a free key from [Google AI Studio](https://aistudio.google.com/apikey).
4. Long-press the eyes, open **Device**, paste the key and tap **Test**.
5. Tap the eyes and say hello.

Without a key the eyes still work; it just can't talk. **Keep your key in the app, never in this repository.**

| On the eyes | Does |
|---|---|
| Tap | Start or end a conversation |
| Double-tap | Sleep or wake |
| Long-press | Settings |

## Talk to it

Speak in Tamil, English or a mix of both; it answers in Tamil. To call it by name, turn on
**Settings > Dummy > Talk by saying "Dummy"**, then try:

| Say | It should |
|---|---|
| "Dummy, what is this?" | Look through the camera and tell you |
| "Set a timer for five minutes" | Start the timer and chime when it's done |
| "Will it rain today?" | Check today's weather |
| "Play the sound of rain" | Play a rain soundscape |
| "Say that in English" | Switch to English until you ask for Tamil again |
| "Good night, Dummy" | Say goodnight and go to sleep |

## How it works

```mermaid
flowchart LR
  you(["You"]) <-- "voice, face" --> phone["Android phone<br/>eyes, face tracking, wake word"]
  phone <-- "speech in, Tamil out" --> gemini["Gemini Live API"]
  phone -- "Bluetooth: pan and tilt" --> esp["ESP32"]
  esp --> servos["Two servos"]
  servos -. "turns the head" .-> phone
```

There is no Dummy server. The phone talks straight to Google with your own key.
[Privacy, in detail](docs/PRIVACY.md).

| Folder | What's in it |
|---|---|
| [`app/`](app) | The Android app: Kotlin and Jetpack Compose |
| [`neck/`](neck) | ESP32 firmware and wiring for the pan/tilt neck |
| [`desk/`](desk) | Optional helper for your computer: screenshots, and news from coding agents |
| [`docs/`](docs) | The neck's Bluetooth protocol, and privacy |

## Give it a neck

An ESP32, two hobby servos and a separate 5 to 6 V supply turn a phone on a stand into a robot that looks at
you. Follow [the wiring and set-up guide](neck/NECK_SETUP.md), or build something stranger: anything that
speaks [the neck protocol](docs/NECK_PROTOCOL.md) can be Dummy's body.

## Where it stands

- [x] Eyes, face tracking and the app, running on a real phone
- [x] Tamil voice and the "Dummy" wake word built in
- [ ] Tuning the spoken Tamil in everyday use
- [ ] Neck set up for small MG90S servos
- [ ] A 3D-printed body

## Build it yourself

You need JDK 17 or newer and the Android SDK (platform 37).

```bash
git clone https://github.com/vistaratech/dummy.git
cd dummy
./gradlew assembleDebug
```

The APK appears in `app/build/outputs/apk/debug/`. A copy you build is signed with your own key, so uninstall the
downloaded one first.

## Join in

Dummy is young, and there's plenty to build. Good places to start:

- **Teach it your language.** Hindi, Telugu, Malayalam, Kannada, Bengali, Marathi: change `SPEECH_LANGUAGE` in
  `Settings.kt` and `LANGUAGE_RULE` in `GeminiLive.kt`, then tell us how it sounds.
- **Design a body.** Print it, cut it from cardboard, or bolt it to an old desk lamp.
- **Report what sounds wrong.** If its Tamil is stiff or odd, open an issue with what it said and what you'd say.

Run the tests before a pull request with `./gradlew testDebugUnitTest`.

If Dummy made you smile, a ⭐ helps other people find it.

## License and thanks

MIT, see [LICENSE](LICENSE). Dummy is built on open-source code: the original authors' notice is in that
file, so keep it in any copy.

DUM-E and Iron Man belong to Marvel. This is a fan-inspired hobby project with no connection to them.

<p align="center"><b>Made in India by <a href="https://github.com/vistaratech">vistaratech</a></b></p>
