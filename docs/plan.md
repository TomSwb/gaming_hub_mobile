# The plan

An Android version of the hub for my emulation games only: the library and the launcher, in my wife's look, on a phone in a telescopic controller. Planned 19 Dec 2026 in the laptop hub's repo, moved here and completed on 23 Dec 2026. Back to the [README](../README.md).

**Where I am:** milestone A done (26 Dec 2026): the app shows a scrolling A–Z list of made-up games on the nova 5T, with clean titles made by my own code, and a tap highlights a game. Step 4 done (27 Dec): an emulator chosen for every platform, each started from the laptop with `adb`, and decision 5 taken (real paths). Step 5 done (27 Dec): the app asks for access to the phone's files once and reads the Emulation folder, on Android 10 and on Android 11 and newer. Step 6 done (27 Dec), and milestone B with it: the app reads `platforms.ini` from the phone and lists the real games. Step 8 done (27 Dec): a list and a grid of the same games, each with its image, and a toggle between them. Step 9 done (28 Dec): a tap on the selected game starts it in its platform's emulator, and the app says what's wrong when it can't. Step 10 done (28 Dec), and milestone C with it: a search box and a platform filter above the games. Step 11 done (29 Dec): my wife's colours, a layout for the phone sideways, and the controller as the app icon. Step 12 done (29 Dec): the whole app works with my GameSir G8+ MFi. **Step 13 done (29 Dec), and with it milestone D and v1:** version 1.0.1, signed with my own key, is on the nova. Next: milestone E, Steam (step 14).

## What it is, and what it isn't

**In v1:**
- The library: my dumps (GB, GBA, NES, SNES, N64, PSP, PS2, GameCube, Wii) from folders on the phone, in a list or a grid with covers, with search and a platform filter.
- The launcher: picking a game opens it in the right emulator.
- The look: my wife's palette, her controller as the app icon.

**Not in v1 (decided 19 Dec):**
- **No session timer or breaks.** The healthy-gaming features stay on the laptop hub.
- **No live stats.** Android blocks apps from most of `/proc` and `/sys`. Battery level is possible, but the phone shows it already.
- **No sound or power sections, no GameMode, no MangoHud.** They're Linux-only.
- **No Steam games yet.** v1 is for emulation only; Steam comes right after it, as [milestone E](#milestone-e-steam-games-after-v1-steps-1416-about-24-h) (decided 23 Dec).

**Later ideas (not planned):** edit dialog, hide, grouping by universe → series (as in the laptop library), a library file that remembers edits, and [saves synced with the laptop](#later-saves-synced-with-the-laptop) over USB.

**Rule (the phone's version of "must not cost fps"):** the app does nothing while a game runs. No background service, no timers, nothing polling. Once the emulator is in front, the hub is asleep.

## Devices

- **Now, for learning and testing: the Huawei nova 5T** (YAL-L21, Kirin 980, Android 10 = API 29). Good enough to build and test the app, and to play everything up to PSP; GameCube and Wii depend on the game. The one small PS2 game tried is playable with lighter graphics settings, and the graphics chip is the limit.
- **Later: a Snapdragon phone** for PS2, GameCube and Wii (Poco F8 Pro 512 GB in mind, not bought: links in the [README](../README.md#phone-and-controller)). The aim is to switch phones without changing the code.
- So the app targets **API 29 and newer** (`minSdk = 29`), to run on both. The two phones have different storage rules (decision 5), so steps 5 and 9 get checked again on the new one.

## Tools

- **Kotlin** (the language) and **Jetpack Compose** (the UI toolkit: the UI is written as functions, no XML layouts).
- **Android Studio** on Fedora. It brings Gradle (the build system), the Android SDK and `adb`. Installed from Google's download (decided 23 Dec), not Flathub's Flatpak: no sandbox between the app, `adb` and the terminal, and Google's guides match it.
- **Library versions:** the ones the Android Studio template gives. Not upgraded unless something needs it.
- **Testing on the real phone over USB** (`adb`) first: it has the real controller and the real emulators. Android Studio's phone emulator is a second option for quick checks of a screen (decided 23 Dec); it's expected to be slow on the ThinkPad.
- **No Play Store.** I install my own app on my own phone.
- **I write all the code**, as with the laptop hub. Claude explains, points to the docs and reviews like a 42 correction, and writes these docs.

## Decisions (step 0)

**Step 0 ends when I have no questions left**, not just when the table is filled in (decision 5 waited for step 4).

| # | Question | Options | Status |
| --- | --- | --- | --- |
| 1 | Where the code lives | (A) its own repo; (B) an `android/` folder in `gaming_hub` | **Decided 23 Dec: A**, this repo (public since 29 Dec) |
| 2 | Application id | e.g. `ch.bitminded.gaminghub.mobile` | **Decided 23 Dec: `ch.bitminded.gaminghub.mobile`.** Same domain as the laptop hub (`ch.bitminded.GamingHub`), all lowercase as usual on Android. Never changes: with another id, Android sees another app. |
| 3 | Where the games live on the phone | e.g. `Emulation/roms/<platform>/` on internal storage | **Decided 23 Dec: `Emulation/` on internal storage**, with `roms/<platform>/` and `covers/<platform>/` inside, the laptop's layout and folder names. Only the games I want on the phone get copied. |
| 4 | How the platforms are described | (A) a `platforms.ini` in the Emulation folder, the laptop's format plus an Android launch line; (B) built into the app | **Decided 23 Dec: A.** I know the format, and adding or changing an emulator needs no rebuild. The launch line's format (decided 27 Dec): [`from-the-laptop-hub.md`](from-the-laptop-hub.md#the-launch-line-step-9). |
| 5 | How the app reads the folder (added 23 Dec) | (A) real paths, with the "all files" permission; (B) the system folder picker, which gives `content://` addresses | **Decided 27 Dec: A, real paths**, see below. |

**About decision 5.** The 19 Dec plan assumed B. A is possible too, because this app never goes on the Play Store, which is where that permission is restricted:
- **Android 11 and newer:** the [all files access](https://developer.android.com/training/data-storage/manage-all-files) permission, switched on once in the phone's settings.
- **Android 10 (the nova 5T):** that permission doesn't exist yet. Instead, [`requestLegacyExternalStorage`](https://developer.android.com/about/versions/11/privacy/storage) in the manifest, plus the normal storage permission.
- **For A:** ordinary file reading, like on the laptop. **Against:** two cases to handle, and the app can see all shared files.
- **For B:** the app sees one folder only, and it works the same on both phones. **Against:** a new way of reading files to learn, slower on big folders.
- What decides it is what the emulators accept (step 4): a path, a `content://` address, or one or the other depending on the emulator.

**Decided 27 Dec: A.** On the nova, three emulators out of four take a path (RetroArch, PPSSPP, Dolphin); ARMSX2 (PS2) only takes a `content://` address. So the app needs both forms at launch either way, and the address can be made from the path. For the app's own reading (games, `platforms.ini`, covers), paths are ordinary file reading and fast. ARMSX2 should open the address because I gave it that folder myself: confirmed from the app at step 9 (28 Dec).

## The steps

Four milestones for v1, then Steam. Each ends with something I can see working.

### Milestone A: first app (steps 0–3, 9–12.5 h)

**Done when:** a list of games on the nova 5T shows clean titles, made by my own code from file names.

| # | Step | What I learn | Estimate | Actual |
| --- | --- | --- | --- | --- |
| [x] 0 | The decisions above, except 5 (no code). Done when I have no questions left | | 0.5 h | ~0.5 h |
| [x] 1 | Set up: Android Studio, USB debugging on the nova 5T, the template app running on the phone | Gradle, the SDK, `adb`, how an Android project is laid out | 2–3 h | ~0.7 h |
| [x] 2 | Kotlin by writing the app's logic, tested on the laptop, no phone needed: (a) a `Game` class and clean names from `Title (Region) [ID].ext`; (b) reading the text of a `platforms.ini`; (c) search, filter and A–Z sort on a list of games | `val` / `var`, types, `data class`, strings and `Regex`, null safety (`?`, `?.`, `?:`), lists, lambdas, `map` / `filter`, unit tests | 3.5–5 h | ~1.9 h |
| [x] 3 | Compose basics: one screen, a list that uses the `Game` class and name code from step 2 on a few typed-in file names | composable functions, state (`remember`, `mutableStateOf`), recomposition, `LazyColumn` | 3–4 h | ~1.1 h |

### Milestone B: my real games in the list (steps 4–6, 4–6.5 h)

**Done when:** the app lists the files in the phone's Emulation folder with clean titles.

| # | Step | What I learn | Estimate | Actual |
| --- | --- | --- | --- | --- |
| [x] 4 | Look by hand (no code): choose and install the emulators, and test how each one accepts "open this game" with `adb shell am start`. Then decision 5. | intents, activities, package names | 1–2 h | ~1.9 h |
| [x] 5 | Folder access, the way decision 5 says; asked once, remembered | Android's storage rules, permissions, `content://` addresses vs paths | 2–3 h | ~1.3 h |
| [x] 6 | The scan: the real `platforms.ini` read from the phone (with step 2's code), and every file with a platform's extensions becomes a game | listing a folder, reading a file from the phone, error messages | 1–1.5 h | ~1.3 h |
| – 7 | Names from file names: **moved into step 2** (23 Dec) | | – | |

### Milestone C: pick a game and play it (steps 8–10, 7–11.5 h)

**Done when:** I find a game by its cover or by searching, tap it, and it starts in its emulator.

| # | Step | What I learn | Estimate | Actual |
| --- | --- | --- | --- | --- |
| [x] 8 | List + grid with a toggle, covers from a folder (`%i` pattern) | `LazyVerticalGrid`, loading images (the Coil library), keeping the selection | 3–4 h | ~2 h |
| [x] 9 | Launch: picking a game opens it in its emulator | building an intent per platform, handing over the file, errors when the emulator is missing | 3–6 h | ~2.5 h |
| [x] 10 | Search box + platform filter on the screen (the logic is from step 2) | state hoisting, text fields, the keyboard | 1–1.5 h | ~1.4 h |

### Milestone D: finished v1 (steps 11–13, 5–8 h)

**Done when:** the installed app works with the controller only, and nothing of it runs while I play.

| # | Step | What I learn | Estimate | Actual |
| --- | --- | --- | --- | --- |
| [x] 11 | The look: my wife's five colours as the app's theme, the app icon | Material theme, resources, adaptive icons | 2–3 h | ~1.1 h |
| [x] 12 | Controller navigation: the whole app usable with a pad (D-pad moves, A opens, B goes back) | focus in Compose, key events | 2–3 h | ~1.7 h |
| [x] 13 | Wrap-up: release version on the phone, check that nothing runs in the background while playing, README | build types, signing my own app | 1–2 h | ~1.1 h |

### Milestone E: Steam games, after v1 (steps 14–16, about 2–4 h)

**Done when:** a Steam game installed on the phone is in the library and starts from the hub.

| # | Step | What I learn | Estimate | Actual |
| --- | --- | --- | --- | --- |
| [ ] 14 | Look by hand (no code): install [GameNative](https://github.com/utkarshdalal/GameNative), one small Steam game, its exported `.steam` file, and a launch with `adb` | how it hands games to other launchers | 0.5–1 h | |
| [ ] 15 | A `[Steam]` section in `platforms.ini`, and a launch line that uses the ID written **inside** the file instead of the file itself | reading a small file at launch, a number as an intent extra | 1–2 h | |
| [ ] 16 | Covers and names: `.steam` files are named after the game only, without region or ID | a second way to find a cover | 0.5–1 h | |

**Total for v1: ~18.5 h, for an estimate of 25–39 h** (milestone A ~4.2 h, B ~4.5 h, C ~5.9 h, D ~3.9 h). Milestone E: 2–4 h more. Actual hours are written down after each step, as with the laptop hub.

## Notes for the steps

**Step 1**
- **Done 23 Dec:** Android Studio Rabbit 3 Patch 1 (2026.2.3) checked by SHA-256 and unpacked in `~/Applications/android-studio`, SDK in `~/Android/Sdk`, app menu icon, starter project (Empty Activity, Kotlin + Compose) created in the root and synced. My README, `.gitignore` and docs came through unchanged.
- **Versions from the template:** Android Gradle Plugin 9.5.3, Gradle 9.6.0, Kotlin 2.2.10, Compose BOM 2026.02.01, compiled against API 37, `minSdk` 29.
- **Done 24 Dec:** USB debugging on the nova 5T, the starter app running on it, then on the laptop emulator ("Medium Phone API 37.0"), and a tour of the project (folders, build files, manifest, `MainActivity.kt`). `adb` is in `~/Android/Sdk/platform-tools`; Fedora needed no USB rule for the nova.
- The Android Studio project goes in the **root of this repo**. The folder isn't empty, so check `git status` and `git diff` before the first commit: the template brings its own `.gitignore`, and mine and the README must survive.

**Step 2: no throwaway code (decided 23 Dec)**
- The first plan had 4–6 h of separate Kotlin exercises. Dropped: I learn the language by writing parts the app needs anyway, the ones that don't touch Android.
- They run on the laptop as unit tests, in seconds. The name examples in [`from-the-laptop-hub.md`](from-the-laptop-hub.md) are the first tests, and they stay useful for the whole project.
- **Part a, done 24 Dec (~0.6 h):** `Game.kt` has the `Game` data class (`title`, and `region` and `id` that can be `null`) and `gameFromFileName`, which removes the extension and matches the rest against one `Regex`. A name that doesn't fit is kept whole as the title. `GameTest.kt` has the five examples as unit tests, all passing.
- **Part b, done 24 Dec (~0.9 h):** `Platform.kt` has the `Platform` data class and `platformsFromText`, which cuts the text into sections and gives back the platforms plus a message for each section skipped (no `folder` or no `extensions`). `PlatformTest.kt` has three tests, all passing. The format it reads: [`from-the-laptop-hub.md`](from-the-laptop-hub.md#the-platforms-file-steps-2-and-6).
- **Part c, done 24 Dec (~0.4 h):** `Library.kt` has three functions on a `List<Game>` that can be chained: `searchTitle` (capitals and outer spaces don't matter, an empty search keeps everything), `filterPlatform` (`null` = all platforms) and `sortedByTitle`. `Game` got a `platform`, empty until the scan fills it in (step 6). `LibraryTest.kt` has three tests, all passing: 11 in total for step 2.
- To run the tests: the green arrow next to a test class (`GameTest`, `PlatformTest`, `LibraryTest`) in Android Studio, no phone needed. The button in the top bar runs whatever was selected last.
- The code only stores the launch line's text; step 9 reads it.

**Step 3, done 26 Dec (~1.1 h)**
- `GameList.kt` has `GameRow` (one game: the title over the platform, tappable, coloured when selected) and `GameList` (a `LazyColumn` of rows, which remembers the selected game), each with a preview. `MainActivity` shows the list; the starter's `Greeting` is gone.
- **The second line is the platform, not the region** (decided 26 Dec), as in the laptop library. The region is still read from the file name.
- `SampleGames.kt` has 17 made-up file names with a platform each, turned into games by `gameFromFileName` and sorted. Since the scan (step 6), only the previews use it.
- The row and the tile only report the tap. Since step 9, `FoundScreen` decides what it does.
- Checked on the nova 5T: nothing hidden by the system bars, scrolling, one highlight at a time, and the selection kept when its row scrolls off the screen and back.
- **Watch out with Alt+Enter:** choose "Import", not "Add dependency". Two dependencies the app doesn't need (`androidx.compose.runtime` and a second `material3`, with versions of their own) got in with this step's commit and were removed the same evening. The Compose BOM already chooses those versions.

**Step 4, done 27 Dec (~1.9 h)**
- Everything found is in [`emulators.md`](emulators.md): the emulators chosen, their launch lines, settings, save folders and smaller formats.
- Chosen: Dolphin (GameCube, Wii), RetroArch (NES, SNES, GB, GBA, N64), PPSSPP (PSP), ARMSX2 (PS2). RVZ and CHD files on the phone, the ISOs stay on the laptop.
- `adb` can reach every save folder looked at so far.
- **Still to check, with the first game of each:** SNES, GB, GBA, and the Wii saves. Wii and PSP games start since step 9.

**Step 4, the notes from before the tests**
- Each emulator takes "open this game" differently: some open a plain file (a `VIEW` intent), some need their own activity name and an extra with the path, some may not support it at all. Each one is tested by hand before any code, as with the laptop library's step 1.
- **Several laptop emulators have no Android version** (as far as I know: ares, mGBA, RMG, PCSX2, PrimeHack; to confirm). Candidates to test:

  | Platform | On the laptop | To test on the phone |
  | --- | --- | --- |
  | NES, SNES, GB, GBA | ares, mGBA | RetroArch (one app, one core per console) |
  | N64 | RMG | M64Plus FZ, or RetroArch |
  | PSP | PPSSPP | PPSSPP |
  | GameCube, Wii | Dolphin, PrimeHack | Dolphin |
  | PS2 | PCSX2 | to choose in step 4 (decided 26 Dec: tested on the nova 5T too, no longer waiting for the Snapdragon phone). The nova is at the limit, so it starts with one small game; needs my own PS2 BIOS on the phone |

- **Saves count in the choice of emulator** (added 23 Dec), for the later [sync with the laptop](#later-saves-synced-with-the-laptop). For each emulator: where it keeps its in-game saves, whether `adb` can read **and** write that folder (Android protects some app folders), and whether its save format matches the laptop emulator's.
- Known traps, from the notes of the ES-DE frontend, to check on my own phone: handing over the file through a temporary address was reported broken in Dolphin on Android 13 and later, and unreliable in M64Plus FZ. Its published launch rules, and Daijisho's, are good references for the exact commands.

**Step 5, done 27 Dec (~1.3 h)**
- `FolderAccess.kt` has the Android side: `hasFolderAccess` (may the app read the files?), `emulationFolder` (where the folder is), `fileNamesIn` (the names in a folder, A–Z, or `null` if it can't be read) and `accessSettingsIntent` (the settings page to open).
- `HubScreen.kt` picks what to show; `MainActivity` now only calls it. `MessageScreen.kt` is one message with one button, used by the first three cases:

  | Case | Shows | Button |
  | --- | --- | --- |
  | No access yet | why access is needed | Allow access: the pop-up on Android 10, the settings page on Android 11 and newer |
  | Refused (Android 10) | what to turn on in the settings | Open settings |
  | Access, but no `Emulation` folder | where to copy it | Try again |
  | Access and folder | what the scan found (step 6) | |

- **Two permissions in the manifest:** `READ_EXTERNAL_STORAGE` up to Android 10, with `requestLegacyExternalStorage`, and `MANAGE_EXTERNAL_STORAGE` for Android 11 and newer. The second one also allows writing (there's no read-only version), but the app only reads.
- **The app saves nothing about the access.** Android remembers the permission, and the app asks for it again at each start.
- **After any refusal, the button opens the settings** (decided 27 Dec). Android stops showing the pop-up after repeated refusals, and the "Allow access" button would then do nothing. The other idea, asking Android whether the pop-up is still allowed, gives up to one more pop-up but is easier to get wrong.
- **The app looks again when its own settings button brings you back** (decided 27 Dec). A change made in the settings any other way is seen at the next start.
- Checked on the nova 5T (Android 10): pop-up accepted, next start straight to the list, refused until the pop-up stopped coming, allowed from the settings, folder renamed away and back. On the laptop's phone emulator (API 37): the settings switch, no folder, then an empty `Emulation` folder.
- **To do again on the future phone:** the Android 11+ case, so far only tried on the emulator.

**Step 6, done 27 Dec (~1.3 h), and milestone B with it (~4.5 h for 4–6.5 h)**
- `Scan.kt` has the scan: `scanGames` reads `platforms.ini`, lists each platform's folder and gives back a `ScanResult`; `gamesFromFileNames` keeps the names with a right extension and turns them into games.
- **`ScanResult` is a sealed interface** (decided 27 Dec): `NoFolder`, `NoPlatformsFile`, or `Found` with the games and the error messages. Only real cases can exist, and the compiler checks that the screen handles each one. The other idea, one data class with flags, would have allowed "no folder, but 12 games".
- `FolderAccess.kt`: `textIn` reads a file (`null` = can't be read), and `fileNamesIn` now leaves out subfolders.
- `ScanScreen.kt` shows the result, and `HubScreen` keeps only the access:

  | The scan found | Shows | Button |
  | --- | --- | --- |
  | no `Emulation` folder | where to copy it | Try again |
  | no `platforms.ini`, or it can't be read | where to copy it | Try again |
  | no game | where the games go | Try again |
  | games | the list, A–Z | |
  | a broken section | a red line above the list (or above "no game found") | |

- **The scan runs in the background** (decided 27 Dec): a `LaunchedEffect` starts it and `withContext(Dispatchers.IO)` moves it off the main thread, so the screen never freezes. It runs when the app starts, when the access is given and on "Try again", then it's over: no timer, no polling.
- **Errors are lines above the list** (decided 27 Dec), not a snackbar or a pop-up: they stay until the file is fixed.
- **The phone's file is in this repo** (decided 27 Dec) as [`platforms.example.ini`](../platforms.example.ini), copied with `adb push`. Nine platforms; SNES, GB and GBA have no launch line yet. The `cover` and `wide` lines came with step 8.
- `ScanTest.kt` has four tests, on a temporary folder made by JUnit: 15 in total.
- Checked on the nova 5T: my four real games, `platforms.ini` renamed away and back, a misspelled key in one section. On the laptop's phone emulator (API 37): no file, no game, then one empty file with a made-up name.
- **Watch out:** a test without its `assertEquals` always passes, and `Column(…) {}` closes the column at once, so what follows is drawn outside it. Both compile.

**Step 8, done 27 Dec (~2 h for 3–4 h)**
- **The images are found by the scan.** `Game` has two new paths, `cover` and `wide`. In `Scan.kt`, `imagePath` fills the platform's pattern with the ID, and `existingImage` drops a path when there's no such file. So a path in a `Game` always means a real file, and a new image shows up at the next scan.
- **What each view shows** (decided 27 Dec, as in the laptop library):

  | View | Image | Without it |
  | --- | --- | --- |
  | List | the wide image, 96 × 45 dp | the cover, then the controller |
  | Grid | the cover, in a 2:3 slot | the controller |

- **`GameImage.kt`** draws any of them with `AsyncImage`, whole in its slot (`ContentScale.Fit`). The controller is its `error` image: it covers a missing image and a broken file.
- **Coil 3.4.0, not the newest** (decided 27 Dec). 3.4.0 brings Kotlin's 2.3.10 library, which Kotlin 2.2.10 can still read. Newer ones (3.7.0 in December) are built with Kotlin 2.4 or later, so they need a newer Kotlin in the project first. Android Studio will keep suggesting the update: refuse it until then. Only `coil-compose` is used, without Coil's network part, so the app still doesn't ask for internet access.
- **The controller** is `res/drawable/remote_icon.xml`, made from `assets/branding/remote_icon.svg` with Android Studio's Vector Asset. The import took the SVG's size, 8400 dp: `width` and `height` were set to 48 dp by hand, and the viewport stays at 8400. Do the same if the icon is ever imported again.
- **`GameGrid.kt`** has `GameTile` and `GameGrid`: as many columns as fit, each at least 110 dp wide.
- **`ViewToggle.kt`** has the `LibraryView` enum (`LIST`, `GRID`) and the two joined buttons. `FoundScreen` holds the view and the selected game, and hands them to the list or the grid: neither owns the selection.
- **What is remembered** (decided 27 Dec):

  | | Phone turned | App closed |
  | --- | --- | --- |
  | View | kept (`rememberSaveable`) | kept (`Settings.kt`) |
  | Selected game | kept (`rememberSaveable`) | nothing selected |

- **`Settings.kt`** uses `SharedPreferences` (decided 27 Dec), for one word. Android's guide recommends `DataStore` today; it's worth it if the app ever has many settings.
- **A view opens at the selected game,** so it's never out of sight after a switch.
- Tests: two new ones in `ScanTest.kt`, 17 in total.
- Checked on the nova 5T: the images, the controller, the toggle, the phone turned, the app closed and opened again. On the laptop's phone emulator, with 40 empty files (`Test Game 01` to `40`, left there for step 10): opening at the selected game, an empty image file (controller), a JPEG named `.png` (shown).
- **Watch out:** after a new file in `res`, the preview can fail with `NoSuchFieldError … R$drawable`. The code is fine, the preview has an old copy: restart Android Studio.

**Steps 5–9: what to test with**
- On 23 Dec 2026 my dumps are GameCube, Wii and PS2 only, the consoles that are hit and miss on the nova 5T. The cartridges wait for the reader (about early January), the PSP games for a PSP.
- Steps 5–8 don't need real games: **empty files with correct names** (`touch`) are enough, as on 16 Dec for the laptop.
- Steps 4 and 9 need one real game per emulator: one of my own dumps, or a free homebrew game. Which ones: in my own notes, not in this repo. No need to wait for the reader.

**Steps 6 and 9: leave room for Steam**
- The platforms file must accept any extension and any launch line, with nothing about emulators fixed in the code. Then Steam is one more section.
- The launch line's format (written after step 4) keeps a place for "the ID written inside the file", next to "the file".

**Step 9, done 28 Dec (~2.5 h for 3–6 h, copying the games included)**
- **From the text to the emulator**, in two files: `Launch.kt` is plain Kotlin, tested on the laptop, and `Launcher.kt` is the Android side.

  | Function | Does |
  | --- | --- |
  | `launchLineFromText` | cuts the line at the spaces into a `LaunchLine` (component, action, data, extras), or `null` when it can't be read |
  | `fillLaunchLine` | replaces the placeholders. It gets them as a map (`%f` → path, `%u` → address), so `%t` for Steam is one more pair |
  | `documentAddress` | makes the `content://` address for `%u`, inside the platform's own folder: the one allowed in the emulator |
  | `intentFromLine` | turns the `LaunchLine` into an Android `Intent` |
  | `startGame` | does all of it and starts the emulator. Gives back `null`, or the message to show |

- **`Game` has a `file`,** its path from the Emulation folder (`roms/nes/…`), and `ScanResult.Found` also carries the platforms, so a tapped game finds its launch line.
- **The first tap selects, a tap on the selected game starts it** (decided 28 Dec), with no time limit between the two, so a double tap works. The others were one tap to start, and a "Play" button.
- **A launch error is a red line above the list** (decided 28 Dec), like the errors of `platforms.ini`. It stays until another game is selected.

  | Case | Message |
  | --- | --- |
  | no `launch` line | NES has no launch line in platforms.ini. |
  | a word it doesn't know, a missing value, no `-n` | The launch line of NES can't be read. Check it in platforms.ini. |
  | nothing on the phone answers | The emulator for NES isn't installed, or its name in platforms.ini is wrong. |
  | the emulator keeps that screen private | The emulator for NES doesn't let other apps open it this way. (not seen yet) |

- **The emulator gets its own card in the recent apps** (`FLAG_ACTIVITY_NEW_TASK`), as with `am start`.
- Checked on the nova 5T: GameCube, Wii, PS2, PSP, N64 and NES games start from the app, and what happens when a second game is started without quitting the first ([`emulators.md`](emulators.md#starting-a-second-game)). On the laptop's phone emulator: the first three messages.
- Tests: four in `LaunchTest.kt`, 21 in total.
- **Left for later:** on Android 11 and newer, try ARMSX2 with a path in its `path` extra (on Android 10 it understood it, but wasn't allowed to read the file).
- **Knowing when a game ends:** Android doesn't let an app watch another app's process. The app only sees that it's back in front, and that's enough without a timer: the library is simply there again.
- Controls inside the games are set in each emulator, not in the hub.

**Step 10, done 28 Dec (~1.4 h for 1–1.5 h), and milestone C with it (~5.9 h for 7–11.5 h)**
- **`SearchBox.kt`** has the text field: a hint, a ✕ that empties it (only when there's text), and the keyboard's Search key, which closes the keyboard. The games follow each letter typed, so there's nothing to confirm.
- **`PlatformFilter.kt`** has a button with the current choice and the menu it opens. `platformNames` in `Library.kt` makes the menu's names from the games: each one once, A–Z.
- **`FoundScreen` holds the search text and the chosen platform.** The games shown are `found.games`, then `filterPlatform`, then `searchTitle`; the list and the grid get the same result.
- **The text field is the state-based kind** (`TextFieldState`), the one Google recommends today. It keeps its text when the phone turns, without extra code.
- **Decided 28 Dec:**

  | Question | Decision | The other idea |
  | --- | --- | --- |
  | How the filter looks | a drop-down button next to List / Grid | a row of chips: one more line, too high with the phone sideways |
  | What it offers | "All platforms", then only the platforms with games | every platform in `platforms.ini` |
  | Nothing matches | one line, only when a platform is chosen: `No game matches "moon" on NES.` With all platforms, the empty list says enough | a message every time |
  | The selected game is filtered out | it stays selected, and is highlighted again when it comes back | drop the selection |
  | After closing the app | every game, an empty search, all platforms. The view is still remembered | remember the filter, or both as on the laptop |

- **Nothing hides behind the keyboard:** in `MainActivity`, `consumeWindowInsets` then `imePadding` follow `padding(innerPadding)`. Without the first one, the navigation bar's height would count twice.
- **Two icons:** `close_icon` and `arrow_down_icon`, made with Vector Asset. No icon library added.
- Tests: one new in `LibraryTest.kt`, 22 in total.
- Checked on the nova 5T: the menu, search and filter together, both views, the phone turned, coming back from a game, the app closed and opened again. On the laptop's phone emulator: the message, and the last game above the keyboard.
- **Watch out:** `modifier` (small m) is the function's own parameter and goes to its outermost element only; everything inside starts from `Modifier`. The buttons' row used the small one by mistake, and got the space for the system bars a second time.

**Step 11, done 29 Dec (~1.1 h for 2–3 h)**
- **The theme** is in `ui/theme/`: `Color.kt` has the five colours, `Theme.kt` gives each Material role one of them. Always dark: the light scheme and the phone's own colours (Android 12+) are gone. Which role has which colour: [`from-the-laptop-hub.md`](from-the-laptop-hub.md#in-the-app).
- **Before the app draws:** `res/values/themes.xml` colours the window and both system bars ink, so nothing flashes white or black at the start. `navigationBarColor` and `statusBarColor` are marked as deprecated: they do nothing on Android 15 and newer, where the bars show the window behind them, but the nova needs them. Once the app runs, `enableEdgeToEdge` with `SystemBarStyle.dark` keeps the bars' icons light, even with the phone in light mode.
- **Sideways** (a window at least 600 dp wide): the search box, List / Grid and the platform button share one line, about 50 dp more for the games. The list is a `LazyVerticalGrid` now, with as many columns of at least 320 dp as fit: one upright, two sideways.
- **The platform menu** looks like its button: same width (140 dp), same margins, round corners and a thin border. It's never higher than half the window and scrolls inside. Before that, sideways, it didn't fit under the button and jumped to the top.
- **The app icon** is an adaptive icon: `@color/ink` behind, the controller in front. `ic_launcher_foreground.xml` is an inset (20 dp) around `remote_icon.xml`, so the drawing exists only once and no phone's mask cuts it. The template's `.webp` icons are deleted: only phones older than Android 8 need them.
- **Decided 29 Dec:**

  | Question | Decision | The other ideas |
  | --- | --- | --- |
  | `primary` (main buttons, the search box in use) | green | navy: the cursor and the border would nearly disappear on ink (contrast 2.0) |
  | The selected game | navy background only | plus a green border, or a green border only |
  | Titles in the grid | `minLines = 1`: no empty line under a short title | 2: the platform names line up |
  | Platform names | green, and smaller than the title | |
  | Error lines | plain orchid | bold, or sky text in an orchid frame |
  | Sideways | one line above the games, two columns in the list | the controls scroll away with the games |
  | The icon's background | ink | navy, sky; transparent isn't reliable on Android |
  | Themed icons (Android 13+) | the controller's silhouette, without its buttons | a second drawing with the buttons cut out |

- Checked on the nova 5T: the start, both views upright and sideways, the menu, the keyboard, a game started and quit. On the laptop's phone emulator: an error line.
- No new test: 22 in total.
- **Watch out:** Android Studio's previews can show black text on white. The `Scaffold` that sets the background and the text colour is in `MainActivity`, so judge the colours in the app.

**Step 12, done 29 Dec (~1.7 h for 2–3 h)**
- **The controller: a GameSir G8+ MFi,** wired through its built-in USB-C. The nova 5T accepts it without any setting, and charges through it. Its triggers arrive as buttons (`ButtonL2`, `ButtonR2`); another pad may send them only as an axis, and L2 / R2 would then do nothing.
- **What came for free:** Compose moves the focus with the D-pad, and A and B already count as "click" and "back". The code is only for what was missing.
- **One mark:** a game that gets the focus is selected (`onFocus` in `GameRow`, `GameTile`, `GameList`, `GameGrid`; `selectGame` in `FoundScreen`). So one A starts it. By touch, nothing changed: the first tap selects, the second starts.
- **Decided 29 Dec:**

  | Question | Decision | The other ideas |
  | --- | --- | --- |
  | Focused and selected | the same game: one A starts it | two things: A selects, A again starts |
  | How it looks | navy only, as with touch: enough on the nova in my hands | plus a green border while it has the focus |
  | The keyboard | opens with A, not when the pad only passes over the search box | as soon as the box has the focus |
  | Other buttons | X = List / Grid, Y = search box, L2 / R2 = previous / next platform | none, or the search only |
  | The search box's ✕ | touch only: I wouldn't type with the pad | |

- **Where the focus goes** (`FocusRequester`s in `FoundScreen`):

  | When | The focus goes to |
  | --- | --- |
  | the first press on the pad, or the app opened with it | the first game shown (`gamesFocus`) |
  | a finger touches the screen | the screen itself (`screenFocus`), without any mark, so the shortcuts still work |
  | another platform | its first game: `key(selectedPlatform)` builds a new list, and `withFrameNanos` waits until it's drawn |
  | Y | the search box (`searchFocus`) |

- **The shortcuts** are in `onButton`, on the outer `Column`: a press goes to the focused element first, then up to its parents. `repeatCount == 0` ignores a held button. `nextPlatform` in `Library.kt` goes round in a circle, "All platforms" included.
- **`SearchBox.kt`:** with `showKeyboardOnFocus = false`, Compose opens the keyboard for a tap only, not for A. So `wantsKeyboard` turns the option on when A is pressed, and off again when the focus leaves.
- Tests: one new in `LibraryTest.kt`, 23 in total.
- Checked on the nova 5T with the pad and by touch: both views, a game started and quit, both ways of opening the app, the search box, the platform menu, every shortcut.
- **Left for the emulators:** PS2 and PSP games take the pad as it is; GameCube, Wii, N64 and NES were mapped in Dolphin and RetroArch the same day, just before step 13 ([`emulators.md`](emulators.md#the-controller)).
- **Watch out:** the order in a `Modifier` chain counts. `onFocusChanged`, `focusRequester` and `onKeyEvent` work for what comes after them, so they go before `clickable` or `focusable`.

### `adb` over Wi-Fi

The controller takes the phone's only USB port. On Android 10, with the laptop and the phone on the same Wi-Fi, and `adb` in `~/Android/Sdk/platform-tools`:

```sh
adb -d tcpip 5555                      # once, on the cable
adb -d shell ip -4 addr show wlan0     # the phone's address, after "inet"
adb connect 192.168.1.20:5555          # cable out, with the phone's own address
```

- **"No route to host":** the phone's Wi-Fi is asleep. Wake the phone and connect again.
- **To turn it off:** restart the phone. Until then the port is open to the whole Wi-Fi, so only at home. After a restart, begin again with the cable.
- Android 11 and newer have their own [wireless debugging](https://developer.android.com/tools/adb#wireless), without a cable.

**Step 13, done 29 Dec (~1.1 h for 1–2 h), and milestone D with it (~3.9 h for 5–8 h): v1 is finished**
- **Before it, not counted (~0.7 h):** the controller mapped in Dolphin and RetroArch ([`emulators.md`](emulators.md#the-controller)).
- **Two versions from the same code**, side by side on the phone:

  | | Release | Debug |
  | --- | --- | --- |
  | Name | Gaming Hub Mobile | Hub debug (`app/src/debug/res/values/strings.xml`) |
  | Id | `ch.bitminded.gaminghub.mobile` | the same + `.debug` |
  | Signed with | my own key | Android Studio's debug key |
  | Optimized (R8) | yes | no |
  | For | playing | trying new code |

- **Decided 29 Dec:**

  | Question | Decision | The other ideas |
  | --- | --- | --- |
  | Release and debug | side by side | the release replaces the debug version: an uninstall at each change |
  | Version number | two numbers, `1.0`; a third one only for a quick fix, `1.0.1` | always three |
  | The key | outside the repo, in `~/Keys`, with a copy in the repo folder that git ignores | |
  | Its password | in a password manager, and in `~/Keys/gaming_hub_mobile.properties`, which Gradle reads | typed at each build |
  | Optimization | the whole app | only `androidx` and Kotlin (the template), or none |
  | Installing an update | `./gradlew installRelease` in a terminal; Android Studio's Run button is only for Hub debug | the release variant in Android Studio |

- **Signing:** `app/build.gradle.kts` reads the `.properties` file into the `release` signing config. Without that file, the debug version still builds. The key and its password are backed up, on encrypted drives. **Lost key or password** = no more updates: uninstall, then install with a new key.
- **One key per app, checked by Android:** the release didn't install over the old debug version (`INSTALL_FAILED_UPDATE_INCOMPATIBLE`) until that one was uninstalled. It cost the List / Grid choice and the file access, nothing else.
- **The optimization breaks nothing and needs no keep rule:** 3.4 → 2.3 MB by including my code and Coil. Tested on the laptop's phone emulator: the list, the covers, the phone turned, and the app killed in the background (`adb shell am kill`) then opened again with the same game selected, which is the real test for the `Serializable` `Game`. On the nova: the library with the pad only, and games started from it.
- **Nothing runs while I play:** the hub's processor time (`/proc/<pid>/stat`) was the same before and after a minute in a game, 1.0 s in total since its start.
- **Bug found with the pad, fixed in 1.0.1:** after X (List / Grid) the focus was gone, because the focused game disappeared with the old view. Now the selected game has its own `FocusRequester` (`selectedFocus`), and a `LaunchedEffect(view)` gives it the focus back. 1.0.1 was also the first update: installed over 1.0, view and access kept.
- **On GitHub (29 Dec):** the repo is public, with a `v1.0.1` release and the signed APK attached. For a later version: build it, copy `app-release.apk` under a name with its version, and attach it to a new release (the `.apk` only, never the key).
- No new test: 23 in total.
- **Watch out:** `adb -e` means "the device on the network", so a phone over Wi-Fi counts too. With more than one, use `-s` and the name from `adb devices`.
- **Google's developer verification** (checked again 29 Dec): required since 30 Sept 2026 in Brazil, Indonesia, Singapore and Thailand, everywhere else in 2027. [Installing over `adb` stays the same](https://developer.android.com/developer-verification/guides), so my way isn't affected. If I ever share the app: there's a kind of registration without an identity check, for up to 50 devices.

**Milestone E (Steam)**
- GameNative runs my own Steam games on the phone. On 23 Dec 2026 it could save a `.steam` file per installed game (holding the Steam ID) and be started from another app with that ID. It changes fast: check again at step 14.
- Best done on the future Snapdragon phone. The nova 5T may not run it: no results found for its graphics chip.
- Each Steam game can need its own settings. Those are made in GameNative, not in the hub.

## Later: saves synced with the laptop

An idea from 23 Dec 2026, to build after v1, once there are real saves on both sides. Not in the estimates.

**What it does:** I plug the phone into the laptop, press a button in the laptop hub, and the in-game saves are the same on both. A script copies them over `adb`: no cloud, no account, and nothing running on the phone, so the app's rule holds. The button and the script belong to the laptop hub.

**Rules, so no progress is lost:**
- **In-game saves only,** no save states: those usually break between emulators, or even versions.
- **Back up both sides before every sync.**
- **The newest save wins, except in a conflict:** if a game was played on both since the last sync, the script stops and asks which save to keep. It can't merge two saves. So it has to remember what each save looked like at the last sync.
- **Emulators closed on both sides** during a sync, or they could write an old save over the new one.

**What to expect per platform** (to test, not checked yet):

| Platform | Laptop | Expected |
| --- | --- | --- |
| PSP | PPSSPP | Easy if the phone uses PPSSPP too: same save folders |
| GameCube, Wii | Dolphin, PrimeHack | Good with Dolphin on the phone: same formats |
| GB, GBA, NES, SNES | mGBA, ares | Usually the same data, but the file name or extension changes between emulators |
| N64 | RMG | Needs a conversion: RetroArch packs all the N64's save types into one file |
| PS2 | PCSX2 | Same memory card size in ARMSX2; one card holds every game's saves |

**Found in step 4:** `adb` reaches Dolphin's GameCube, RetroArch's, PPSSPP's and ARMSX2's save folders on the nova. Where they are and which formats match: [`emulators.md`](emulators.md#where-the-saves-are).
