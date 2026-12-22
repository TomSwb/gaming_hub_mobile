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

## Phone and controller

I build and test on my old Huawei nova 5T. It plays the light consoles well, but not all my games. To play all of them later, this is the pair I have in mind. **Nothing is bought.** Prices seen on 23 Dec 2026; they move a lot.

| | Pick | Why | Price |
| --- | --- | --- | --- |
| Phone | [Xiaomi Poco F8 Pro, 512 GB](https://www.galaxus.ch/de/s1/product/xiaomi-poco-f8-pro-512-gb-black-659-dual-sim-5g-smartphone-65404280) | Snapdragon 8 Elite, 12 GB RAM; 512 GB because it has no microSD slot | ~CHF 510 (black) |
| Controller | [GameSir X5s](https://www.galaxus.ch/en/s1/product/gamesir-x5s-wireless-controller-android-ios-pc-switch-switch-2-game-controllers-64848040) | the phone slides in the middle; analog triggers (GameCube needs them), sticks that don't drift, Bluetooth or USB-C cable | ~CHF 40 |
| Power bank (optional) | [Anker Zolo, 20,000 mAh](https://www.galaxus.ch/en/s1/product/anker-zolo-20000-mah-87-w-65-wh-powerbanks-47765579) | about two full charges of the phone, built-in USB-C cable | CHF 40–65 |

**Battery:** a reviewer measured 15–20 % per hour in heavy games, so roughly 5–6 hours per charge. The X5s can't charge the phone while playing: the phone comes out of the grip to charge. To play while charging, the [GameSir G8 Galileo](https://www.galaxus.ch/en/s1/product/gamesir-g8-galileo-android-game-controllers-40870605) (~CHF 60) passes power through, also with analog triggers, but it is bigger and not every phone supports it: check with the Poco F8 Pro before buying.

**If that phone is gone by then:** any phone with a Snapdragon 8 Gen 2 or newer flagship chip, and 256 GB or more (512 GB for all my games at once). Not MediaTek, Exynos or Google Tensor: emulators work best on Snapdragon graphics.

More: [Poco F8 Pro review with emulators](https://gbatemp.net/review/poco-f8-pro.2672/), [Snapdragon 8 Elite emulation test](https://www.androidauthority.com/samsung-galaxy-s25-ultra-emulator-test-3537850/), [X5s manual](https://gamesir.com/support/manuals/gamesir-x5s-wireless-mobile-game-controller), [battery in a Poco F8 Pro review](https://www.gadgetmatch.com/poco-f8-pro-review-5g-specs-camera-performance/).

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
