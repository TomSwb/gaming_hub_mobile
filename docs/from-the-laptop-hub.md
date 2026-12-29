# What comes from the laptop hub

No code is shared (C and GTK there, Kotlin and Compose here), but the **rules** are the same, so one set of game files works in both. This page is the short version of those rules, with what has to differ on Android. Details: the laptop hub's [`library.md`](https://github.com/TomSwb/gaming_hub/blob/main/docs/library.md) and [`style.md`](https://github.com/TomSwb/gaming_hub/blob/main/docs/style.md). Back to the [README](../README.md).

## File names (step 2)

Every dump is named `Title (Region) [ID].ext`.

| File | Title | Region | ID |
| --- | --- | --- | --- |
| `Sky Racers (Europe) [SLES-00001].iso` | Sky Racers | Europe | SLES-00001 |
| `Moon Quest (Europe, Australia) [SCES-00002].iso` | Moon Quest | Europe, Australia | SCES-00002 |
| `Star Garden 2 (Europe) [ABCP01].iso` | Star Garden 2 | Europe | ABCP01 |
| `Odd name.iso` | Odd name | none | none |
| `No region [TEST-1].iso` | No region [TEST-1] | none | none |

- **Read from the end:** the last `[…]` is the ID, the `(…)` just before it the region, everything before that the title. A title with brackets of its own then doesn't break it.
- **A name that doesn't fit is kept whole** (without the extension) as the title. There is always a title.
- The extension is what comes after the **last** dot (`Captain Dot vs. Dr. Dash … .iso`); capitals don't matter.
- NES, SNES and Game Boy files carry no ID, so theirs is the code on the cartridge label (`NES-XX-EUR`). Hyphens are fine.

These five rows are the unit tests in `GameTest.kt` (step 2, part a, done 24 Dec 2026).

## The platforms file (steps 2 and 6)

One section per platform; its name is the platform shown in the library. On the laptop:

```ini
[GBA]
folder=~/Emulation/roms/gba
extensions=gba
command=flatpak run io.mgba.mGBA -f %f
icon=io.mgba.mGBA
cover=~/Emulation/covers/gba/%i.png
wide=~/Emulation/covers/wide/%i.jpg
```

| Key | On Android |
| --- | --- |
| `folder`, `cover`, `wide` | Same idea, but there's no `~`: paths start from the Emulation folder (`roms/gba`), which `emulationFolder` in `FolderAccess.kt` gives (step 5) |
| `extensions` | Unchanged, separated by `;` |
| `command` | Replaced by `launch`, a launch line for an intent, see [below](#the-launch-line-step-9) |
| `icon` | Probably not needed: Android can give an installed app's icon |

Behaviour to keep: only the files directly in `folder` count (no subfolders); a missing folder is quiet; a section without `folder` or `extensions` is skipped with a message, and the others still load.

The reader is `platformsFromText` in `Platform.kt` (step 2, part b, done 24 Dec 2026). Lines starting with `#` are comments, spaces around `=` are fine, and extensions can have spaces or capitals (`iso; CSO`).

The scan (step 6, done 27 Dec 2026) applies them: `scanGames` in `Scan.kt`. A message is shown as a red line above the games.

So that the phone and the laptop can each have their own file, the phone's is not a copy of the laptop's `platforms.ini`. It's [`platforms.example.ini`](../platforms.example.ini) in this repo, copied to the phone as `Emulation/platforms.ini`:

```sh
adb push platforms.example.ini /sdcard/Emulation/platforms.ini
```

## The launch line (step 9)

Decided 27 Dec 2026, after trying every emulator by hand, and used by the app since 28 Dec: **the same words as `adb shell am start`**, so a line can be tested from the laptop before it goes into the file. The real lines are in [`emulators.md`](emulators.md#the-launch-lines).

```ini
launch=-n org.example.emulator/.GameActivity -a android.intent.action.VIEW --es file %f
```

| Word | Means |
| --- | --- |
| `-n package/activity` | which app and which of its screens. A leading dot stands for the package name |
| `-a action` | what to do, e.g. `android.intent.action.VIEW`. Optional |
| `-d address` | the intent's data. Optional |
| `--es name value` | an extra: a named text. As many as needed |

| Placeholder | Becomes |
| --- | --- |
| `%f` | the game's full path, as on the laptop |
| `%u` | the game's `content://` address, made from the path (ARMSX2). It only works if the emulator was given the platform's `folder` in its own folder picker |
| `%t` | reserved for Steam (step 15): the text inside the file |

- **Split at the spaces first, fill in the placeholders after.** A game name with spaces then stays in one piece, and the line needs no quotes.
- **Any other word makes the line unreadable,** and the app says so instead of guessing. The reader is `launchLineFromText` in `Launch.kt`.
- Placeholders work in `-d` and in the extras' values.
- A number as an extra (`--ei`) can be added for Steam if it needs one.
- The other idea, one key per part (`package=`, `activity=`, …), was dropped: up to six lines per platform.

## Covers (step 8)

Done 27 Dec 2026. Two images per game, both named after its ID:

| Key | Pattern in `platforms.ini` | Used in |
| --- | --- | --- |
| `cover` | `covers/<platform>/%i.png`, with the folder names of `roms/` (PS2: `.jpg`) | the grid |
| `wide` | `covers/wide/%i.jpg`, one folder for every platform | the list |

- `%i` in the pattern is replaced by the game's ID. No wide image: the list shows the cover. No image at all, no ID, or a broken file: my wife's controller is shown instead.
- Images are shown whole inside their slot, never stretched or cropped.
- The format comes from the file's content, not its name (some `.jpg` files are PNGs).
- An empty file called `.nomedia` in `covers/` keeps the images out of the phone's gallery.

**Where they come from.** On the laptop, the GameCube and Wii covers sit in Dolphin's and PrimeHack's own folders, together (IDs starting with `G` are GameCube, `R` or `S` Wii), and the PS2 covers in PCSX2's. The wide images are in `~/Emulation/covers/wide`. They're copied to the phone with `adb push`. A game that has another ID on the phone than on the laptop needs a copy of its images under that ID.

**After adding games,** this lists the covers that have no wide image (it only reads):

```sh
adb -d shell 'cd /sdcard/Emulation/covers && for f in gc/* wii/* ps2/* n64/*; do id=$(basename "${f%.*}"); [ -f "wide/$id.jpg" ] || echo "no wide image: $f"; done; echo checked'
```

## The look (step 11)

| Name | Hex | Role |
| --- | --- | --- |
| Ink | `#072B3D` | background |
| Navy | `#3A5294` | buttons, selected row, empty cover slots; never text |
| Sky | `#B4E0F4` | text |
| Green | `#ADD18E` | accent: headings, active buttons, platform names |
| Orchid | `#A167A5` | warnings, bold only on the laptop |

- Dark only.
- Sky and green are about equally bright: never tell two states apart by those two colours alone.
- In [`assets/branding/`](../assets/branding): `color_palette.jpg` and `remote_icon.svg` (the controller: app icon and cover placeholder). Copied from the laptop hub, where the originals live. Her break and eye icons aren't here: they belong to the timer.
- The icon was clear on the laptop at 48 px and up; at 16 px the buttons blur into the body.

### In the app

Done 29 Dec 2026. Compose's components ask for a **role**, and `Theme.kt` says which colour plays it. The number is the contrast between the two.

| Role | Colour / text on it | Where |
| --- | --- | --- |
| `background`, `surface` | Ink / Sky (10.5) | the screen |
| `onSurfaceVariant` | Sky | the search hint and icons |
| `primary` | Green / Ink (8.6) | main buttons, the search box in use, platform names |
| `primaryContainer` | Navy / Sky (5.3) | the selected game |
| `secondaryContainer` | Green / Ink (8.6) | the active half of List / Grid |
| `surfaceContainer` | Navy / Sky (5.3) | the platform menu |
| `outline`, `outlineVariant` | Sky | thin borders |
| `error` | Orchid on Ink (3.5) | error lines |

- **Different from the laptop:** main buttons are green, not navy, and the warnings aren't bold.
- **Ink is written twice:** in `Color.kt` for Compose, and in `res/values/colors.xml` for the window before the app draws and for the icon.
- **The app icon:** the controller on ink.

## Not carried over

**The search and the filter aren't remembered** after closing the app (decided 28 Dec 2026, step 10). The laptop hub remembers both. Here the app always opens with every game.

The session loop, the three states (Ready / Plug in / Not installed) and live drives, `library.ini`, adding and editing games, Hide, and grouping. The laptop reads the GameCube / Wii disc header as a check on the file name; here the name alone is enough, since the files come from the laptop already checked.
