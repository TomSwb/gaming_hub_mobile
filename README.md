# Gaming_Hub_Mobile - a program by TomSwb

## Description

#### Goal:

The Android version of my [Gaming Hub](https://github.com/TomSwb/gaming_hub), for my emulation games only: a library that shows the games on my phone, and a launcher that opens each one in the right emulator, in my wife's look. Made for a phone in a telescopic controller.

It is also a learning project: Kotlin, Jetpack Compose and Android, all new to me.

> ✅ **v1 is finished: version 1.0.1** (29 Dec 2026). I find a game in a list or a grid, by its cover, its platform or a search, press one button, and it starts in its emulator. By touch or with a controller only, in my wife's colours. When something is missing (the access, the folder, the platforms file, the games, the emulator), it says what. Next: Steam games. Plan and progress: [`docs/plan.md`](docs/plan.md).

#### Brief overview:

| Part | Shows / does |
| --- | --- |
| Library | Every game in the phone's game folders, in a list or a grid with covers, with search and a platform filter |
| Launcher | Picking a game opens it in its platform's emulator |
| Look | My wife's five colours and her controller icon |

Not in v1: session timer and breaks, live stats, sound and power sections, which stay on the laptop hub, and Steam games, which come right after v1 ([why](docs/plan.md#what-it-is-and-what-it-isnt)).

**Rule: the app does nothing while a game runs.** No background service, no timers, no polling.

## Instructions

To build and run it:

1. Install [Android Studio](https://developer.android.com/studio), open this folder in it, and wait for the Gradle sync.
2. On the phone, turn on [USB debugging](https://developer.android.com/studio/debug/dev-options), plug it in and approve the computer.
3. Pick the phone in the top bar and click **Run**. This installs **Hub debug**, the version for trying things out. The real one is [below](#the-release-version).
4. On the phone, make a folder called `Emulation` in the internal storage, with the games inside: `roms/nes`, `roms/ps2`, and so on.
5. Copy [`platforms.example.ini`](platforms.example.ini) into it under the name `platforms.ini`. It says which folder, which file types and which emulator belong to each platform. From the root of this repo: `adb push platforms.example.ini /sdcard/Emulation/platforms.ini`
6. Images, if you have some: covers in `Emulation/covers/<platform>/`, wide images in `Emulation/covers/wide/`, each named after its game's ID ([details](docs/from-the-laptop-hub.md#covers-step-8)). A game without one shows a controller instead.
7. In the app, tap **Allow access**: Android 10 shows a pop-up, Android 11 and newer opens a settings page with a switch. It's asked once.
8. Install and set up the emulators ([which ones, and how](docs/emulators.md)). Then tap a game to select it, and tap it again to start it.

**With a controller:**

| Button | Does |
| --- | --- |
| D-pad, left stick | move; the navy game is the one you're on |
| A | starts that game, presses a button, opens the keyboard in the search box |
| B | back: closes the keyboard or the menu |
| X | switches List / Grid |
| Y | goes to the search box |
| L2 / R2 | previous / next platform |

The search box's ✕ only works by touch. The controls inside the games are set in each emulator ([my settings](docs/emulators.md#the-controller)).

### The release version

Smaller, faster and signed with my own key. It sits next to Hub debug on the phone, and an update keeps the app's settings.

1. **Once: a key.** Without it, only the debug version builds. `keytool` comes with Android Studio, in `jbr/bin`:

```sh
keytool -genkeypair -keystore ~/Keys/gaming_hub_mobile.jks -alias gaming_hub_mobile -keyalg RSA -keysize 4096 -validity 10000 -dname "CN=yourname"
```

2. **Once: `~/Keys/gaming_hub_mobile.properties`**, readable by you only (`chmod 600`). It holds the password, so it never goes in git:

```properties
storeFile=/home/yourname/Keys/gaming_hub_mobile.jks
storePassword=…
keyAlias=gaming_hub_mobile
keyPassword=…
```

3. **For each update:** in `app/build.gradle.kts`, add 1 to `versionCode` and change `versionName`. Then connect the phone, by cable or [over Wi-Fi](docs/plan.md#adb-over-wi-fi), close the phone emulator, and run:

```sh
JAVA_HOME="$HOME/Applications/android-studio/jbr" ./gradlew installRelease
```

It installs on **every** connected device. `JAVA_HOME` is where Android Studio's own Java is.

**Back up the key and its password.** Without them, the app can't be updated anymore, only uninstalled and installed again.

### Good to know

- **File names:** `Title (Region) [ID].ext`. Another name works too, and is shown whole.
- **New games, new images or a changed `platforms.ini`:** the app looks when it starts, so close it completely and open it again.
- **Runs on:** Android 10 (API 29) and newer.
- **Access:** the app needs to read the phone's shared files to find the games. It only reads, and never writes there.
- **Written in:** Kotlin and Jetpack Compose.
- **Installed:** from my laptop with `adb`, over USB or Wi-Fi. No Play Store.

## Phone and controller

I build and test on my old Huawei nova 5T. It plays the light consoles well, but not all my games. To play all of them later, this is the set I have in mind. **The controller is here (29 Dec 2026)** and works with the nova; the phone and the power bank aren't bought. Prices seen on 23 Dec 2026; they move a lot.

| | Pick | Why | Price |
| --- | --- | --- | --- |
| Phone | [Xiaomi Poco F8 Pro, 512 GB](https://www.galaxus.ch/de/s1/product/xiaomi-poco-f8-pro-512-gb-black-659-dual-sim-5g-smartphone-65404280) | Snapdragon 8 Elite, 12 GB RAM; 512 GB because it has no microSD slot | ~CHF 510 (black) |
| Controller | GameSir G8+ MFi ([FAQ](https://gamesir.com/pages/faq-questions-about-g8-mfi)) | the phone slides in the middle; wired through its built-in USB-C, so no Bluetooth and no battery of its own; the phone can charge while playing | **bought** |
| Power bank | [Anker Zolo, 20,000 mAh](https://www.galaxus.ch/en/s1/product/anker-zolo-20000-mah-87-w-65-wh-powerbanks-47765579) | about two full charges of the phone, built-in USB-C cable | CHF 40–65 |

**Battery:** the phone charges **through the controller while I play** (tested on the nova 5T, 29 Dec). That needs USB Power Delivery 2.0 or newer on the phone and on the charger, and the controller takes 5 V / 3 A at most. The controller has no battery, so it runs on the phone's. A power bank with Power Delivery can then stay plugged in, away from a wall plug (not tried yet). Without charging, a reviewer measured 15–20 % per hour in heavy games on the Poco, so roughly 5–6 hours.

**The controller takes the phone's only USB port,** so new versions of the app are installed [over Wi-Fi](docs/plan.md#adb-over-wi-fi).

**If that phone is gone by then:** any phone with a Snapdragon 8 Gen 2 or newer flagship chip, and 256 GB or more (512 GB for all my games at once). Not MediaTek, Exynos or Google Tensor: emulators work best on Snapdragon graphics.

More: [Poco F8 Pro review with emulators](https://gbatemp.net/review/poco-f8-pro.2672/), [Snapdragon 8 Elite emulation test](https://www.androidauthority.com/samsung-galaxy-s25-ultra-emulator-test-3537850/), [battery in a Poco F8 Pro review](https://www.gadgetmatch.com/poco-f8-pro-review-5g-specs-camera-performance/).

## Documentation

| File | What it covers |
| --- | --- |
| [`docs/emulators.md`](docs/emulators.md) | The emulator for each platform, how each one opens a game, its settings and its saves |
| [`docs/plan.md`](docs/plan.md) | What v1 is, the open decisions, the steps to v1 in four milestones, then Steam, estimates and progress |
| [`platforms.example.ini`](platforms.example.ini) | The platforms file to copy to the phone: folders, file types and launch lines |
| [`docs/from-the-laptop-hub.md`](docs/from-the-laptop-hub.md) | The rules this app copies from the laptop hub: file names, platforms file, covers, colours, and what has to differ on Android |

## Credits

Colour palette and app icon (the controller) by my wife.

## Resources

* [Kotlin docs](https://kotlinlang.org/docs/home.html)
* [Jetpack Compose](https://developer.android.com/develop/ui/compose/documentation)
* [Android developer guides](https://developer.android.com/guide)
