# Gaming_Hub_Mobile - a program by TomSwb

## Description

#### Goal:

The Android version of my [Gaming Hub](https://github.com/TomSwb/gaming_hub), for my emulation games only: a library that shows the games on my phone, and a launcher that opens each one in the right emulator, in my wife's look. Made for a phone in a telescopic controller.

It is also a learning project: Kotlin, Jetpack Compose and Android, all new to me.

> 🚧 **Not started yet.** Planned 19 Dec 2026, repo created 23 Dec 2026. No code yet. Next: step 0, the open decisions. Plan and progress: [`docs/plan.md`](docs/plan.md).

#### Brief overview:

| Part | Shows / does |
| --- | --- |
| Library | Every game in the phone's game folders, in a list or a grid with covers, with search and a platform filter |
| Launcher | Picking a game opens it in its platform's emulator |
| Look | My wife's five colours and her controller icon |

Not in v1: session timer and breaks, live stats, sound and power sections, Steam games. They stay on the laptop hub ([why](docs/plan.md#what-it-is-and-what-it-isnt)).

**Rule: the app does nothing while a game runs.** No background service, no timers, no polling.

## Instructions

Nothing to build yet. The Android Studio project arrives with step 1 of the plan, and this section with it.

- **Runs on:** Android 10 (API 29) and newer.
- **Written in:** Kotlin and Jetpack Compose.
- **Installed:** from my laptop over USB (`adb`). No Play Store.

## Documentation

| File | What it covers |
| --- | --- |
| [`docs/plan.md`](docs/plan.md) | What v1 is, the open decisions, the 14 steps in four milestones, estimates and progress |
| [`docs/from-the-laptop-hub.md`](docs/from-the-laptop-hub.md) | The rules this app copies from the laptop hub: file names, platforms file, covers, colours, and what has to differ on Android |

## Credits

Colour palette and app icon (the controller) by my wife.

## Resources

* [Kotlin docs](https://kotlinlang.org/docs/home.html)
* [Jetpack Compose](https://developer.android.com/develop/ui/compose/documentation)
* [Android developer guides](https://developer.android.com/guide)
