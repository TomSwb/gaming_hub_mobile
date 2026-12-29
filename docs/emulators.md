# The emulators

Which emulator runs each platform, and exactly how it takes "open this game". Tested on the nova 5T (Android 10): by hand with `adb shell am start` on 27 Dec 2026 (step 4), then from the app on 28 Dec (step 9). Names of games are made up. Back to the [README](../README.md).

## Chosen

| Platform | Emulator | From | Path | `content://` | Format on the phone |
| --- | --- | --- | --- | --- | --- |
| GameCube, Wii | Dolphin | Google Play | yes, with the storage permission | yes, for an allowed folder | RVZ |
| N64 | RetroArch, core Mupen64Plus-Next GLES3 | the 64-bit APK from [retroarch.com](https://www.retroarch.com/?page=platforms) | yes | black screen | `.z64` |
| NES | RetroArch, core Mesen | same app | yes | not tested | `.nes` |
| SNES | RetroArch, core Snes9x | same app | not tested yet | not tested | |
| GB, GBA | RetroArch, core mGBA | same app | not tested yet | not tested | |
| PSP | PPSSPP (free version) | Google Play | yes | not tested | |
| PS2 | ARMSX2 3.1, the `legacy … sdk26` APK | its [GitHub releases](https://github.com/ARMSX2/ARMSX2/releases) | **no on Android 10** | yes, for an allowed folder | CHD |

- **Not tested yet:** SNES, GB and GBA (no dumps before the cartridge reader). They get checked with the first game of each. Wii and PSP games start since 28 Dec.
- **RetroArch and `content://`:** it had no access to the folder through the picker, so this isn't proof that it can never work. The path does.
- **ARMSX2 and paths:** it only asks for "all files access", which starts with Android 11. On the nova the path gives "permission denied"; on the future phone it may work, to test again.

## The launch lines

Format: [`from-the-laptop-hub.md`](from-the-laptop-hub.md#the-launch-line-step-9). The ones known so far are in [`platforms.example.ini`](../platforms.example.ini); SNES, GB and GBA get theirs once their core names are checked. `%f` is the game's path, `%u` its `content://` address.

```ini
# GameCube, Wii
launch=-n org.dolphinemu.dolphinemu/.ui.main.MainActivity --es AutoStartFile %f

# N64
launch=-n com.retroarch.aarch64/com.retroarch.browser.retroactivity.RetroActivityFuture --es ROM %f --es LIBRETRO /data/data/com.retroarch.aarch64/cores/mupen64plus_next_gles3_libretro_android.so --es CONFIGFILE /sdcard/Android/data/com.retroarch.aarch64/files/retroarch.cfg

# NES: the same line with mesen_libretro_android.so
# SNES: snes9x_libretro_android.so (name not checked yet)
# GB, GBA: mgba_libretro_android.so (name not checked yet)

# PSP
launch=-n org.ppsspp.ppsspp/.PpssppActivity --es org.ppsspp.ppsspp.Shortcuts %f

# PS2
launch=-n com.armsx2/.MainActivity -a android.intent.action.VIEW -d %u
```

## Starting a second game

What happens when a game is started from the hub while another one is still open in the same emulator (28 Dec 2026, nova 5T):

| Emulator | The second game |
| --- | --- |
| RetroArch, PPSSPP, ARMSX2 | replaces the first one |
| Dolphin | doesn't start: **the first game comes back** |

- **With Dolphin, quit a game before starting another:** Back → Exit in the game. That leads straight back to the hub, and the next game starts normally.
- **Save in the game first,** with every emulator: a replaced game is closed without asking.
- **Tried and dropped for Dolphin:** `--activity-clear-task`, which closes the emulator's screens before starting the new game. Dolphin went to its own menu and crashed. The hub doesn't know that option, so a line with it "can't be read".

## The controller

GameSir G8+ MFi on the nova 5T, 29 Dec 2026. The hub has no part in this: each emulator has its own mapping, set once in its own settings. Buttons are mapped **by position**, as on the laptop.

| Emulator | With the controller |
| --- | --- |
| ARMSX2 (PS2), PPSSPP (PSP) | work as they are |
| Dolphin (GameCube, Wii) | mapped by hand, below |
| RetroArch (N64, NES; the other consoles use the same mapping) | "not configured" at first, mapped once, below |

### Dolphin: GameCube

Settings → **GameCube Input** → **GameCube Controller 1** = **Standard Controller**, then its own settings page. **Device** = the GameSir, first of all.

| GameCube | GameSir |
| --- | --- |
| A / B / X / Y | A / X / B / Y |
| Z | R1 |
| Start | Menu |
| Control Stick, C Stick, D-Pad | left stick, right stick, D-pad |
| L and L-Analog, R and R-Analog | L2, R2 |

### Dolphin: Wii

Settings → **Wii Input** → **Wii Remote 1** = **Emulated Wii Remote**, then its own settings page, with the GameSir as **Device**. Two profiles, each saved with **Profiles** → **(New Profile)** → **Save**:

| | `Sideways` | `Nunchuck` |
| --- | --- | --- |
| Sideways Wii Remote (under Options) | on | off |
| Extension | None | Nunchuk |
| A | B | A |
| B | not mapped | R2 |
| 1 / 2 | X / A | X / Y |
| − / + | View / Menu | View / Menu |
| D-Pad | D-pad | D-pad |
| Shake X, Y and Z | R1 | R1 |
| Nunchuk stick, C, Z | | left stick, L1, L2 |

- **`Nunchuck` is the active mapping,** so every game uses it unless told otherwise.
- **For a game held sideways:** long press on it in Dolphin's list → **Edit Game Settings** → **Wii Input** → **Wii Remote 1** → **Profile** = `Sideways`.
- **Not mapped:** HOME, and pointing at the screen.
- **`Nunchuck`, with a c,** is how the profile is spelled. A game finds it by its exact name.

### RetroArch

Settings → Input → RetroPad Binds → Port 1 Controls → **Set All Controls**, then **Save Controller Profile** on the same page, then **Quit RetroArch** from its main menu.

The RetroPad has the letters of a Super Nintendo pad, so go by position:

| RetroPad | GameSir |
| --- | --- |
| B (down) / A (right) / Y (left) / X (up) | A / B / X / Y |
| Select / Start | View / Menu |
| L, R, L2, R2 | L1, R1, L2, R2 |
| L3, R3 | click the left, the right stick |
| D-Pad, left and right analog | the same on the pad |

- **N64:** A = A, B = X, Z = L2, R = R1, C buttons = right stick, Start = Menu.
- **NES:** A = B, Start = Menu. Y also acts as A.
- **NES, the left stick as a D-pad:** in a game, RetroArch's menu → Controls → Port 1 Controls → **Analog to Digital Type** = **Left Analog**, then Controls → Manage Remap Files → **Save Core Remap File**. It counts for every NES game, not for the N64.
- **Where the mapping is kept:** in `retroarch.cfg`, so copying that file is enough. The saved controller profile goes into RetroArch's private folder (`/data/user/0/com.retroarch.aarch64/autoconfig`), which `adb` can't open, not into the shared folder that [its docs](https://docs.libretro.com/guides/controller-autoconfiguration) name.

### The touch buttons in Dolphin

Drawn over the game until they're turned off: in a game, Back → **Overlay Controls** → **Toggle Controls** → **Toggle All**. The same path brings them back, to play without the pad.

### Taking the settings to another phone

The settings are ordinary files, copied to the laptop with `adb pull` on 29 Dec 2026 (never put back yet, so the way back is still to test):

| Emulator | Files on the phone |
| --- | --- |
| Dolphin | `Config` (`GCPadNew.ini`, `WiimoteNew.ini`, `Profiles/Wiimote/`) and `GameSettings`, in `/sdcard/Android/data/org.dolphinemu.dolphinemu/files/` |
| RetroArch | `/sdcard/Android/data/com.retroarch.aarch64/files/retroarch.cfg`, and `/sdcard/RetroArch/config/` for the NES stick |
| PPSSPP | `/sdcard/PSP/SYSTEM/` |
| ARMSX2 | `PCSX2-Android.ini`, `armsx2-settings.json`, `gamesettings/` and `inputprofiles/`, in `/sdcard/Android/data/com.armsx2/files/` |

- **Still by hand on the new phone:** installing the emulators and RetroArch's cores, allowing each one its folder, and the graphics settings, which should be higher there anyway.
- **Dolphin's `Device` line** has a number (`Android/1/GameSir…`) that the phone gives out. If the pad does nothing, choose the GameSir again under Device; the buttons stay mapped.
- **Newer Android versions** protect `Android/data` more, so putting files back there may need another way.

## Testing a line by hand

A path (Dolphin):

```sh
adb shell "am start -S -n org.dolphinemu.dolphinemu/.ui.main.MainActivity --es AutoStartFile '/sdcard/Emulation/roms/gc/Star Garden 2 (Europe) [ABCP01].rvz'"
```

A `content://` address (ARMSX2):

```sh
adb shell "am start -S -n com.armsx2/.MainActivity -a android.intent.action.VIEW -d 'content://com.android.externalstorage.documents/tree/primary%3AEmulation%2Froms%2Fps2/document/primary%3AEmulation%2Froms%2Fps2%2FMoon%20Quest%20(Europe)%20%5BSCES-00002%5D.chd'"
```

- **Two layers of quotes:** the outer ones for the laptop's shell, the inner ones for the phone's.
- **`-S`** closes the emulator first, so it reads the new message. Only for tests: RetroArch writes a game's save when the game is closed properly, so killing it can lose progress.
- **The address** has the allowed folder after `tree/` and the file after `document/`. `primary` is the internal storage; `%3A` is `:`, `%2F` is `/`, `%20` a space, `%5B` and `%5D` the brackets.
- **When it fails,** `adb logcat` says why. Dolphin without permission shows a black screen and logs "invalid GCM/ISO file", although the file is fine.

## Setting up each emulator

- **Dolphin:** needs the storage permission to open a path: `adb shell pm grant org.dolphinemu.dolphinemu android.permission.READ_EXTERNAL_STORAGE` (`revoke` undoes it). The game folder is added with its **+** button. On the nova: 1x resolution.
- **RetroArch:** allow the file access at the first start, then download each core from its menu. Google Play Protect stops the install at first ("made for an older version of Android"): More details → Install anyway. It turns with the phone only if auto-rotate is on.
- **PPSSPP:** its data goes into `/sdcard/PSP`.
- **ARMSX2:** the BIOS from `Emulation/bios`, the games from `Emulation/roms/ps2`, both through the folder picker. On the nova: 1x and **Blending Accuracy at its lowest**. Its own Mali driver (MaliSX2) made no difference.
- **Phone:** performance mode on (Settings → Battery).

## Where the saves are

For the later [sync with the laptop](plan.md#later-saves-synced-with-the-laptop).

| Emulator | In-game saves | `adb` | Same format as the laptop? |
| --- | --- | --- | --- |
| Dolphin (GameCube) | `/sdcard/Android/data/org.dolphinemu.dolphinemu/files/GC/<region>/Card A/`, one `.gci` per save | reads and writes | Yes. The laptop has no `Card A` folder |
| Dolphin (Wii) | not looked at yet | | |
| RetroArch | `/sdcard/RetroArch/saves/<core>/<file name>.srm` | reads (writing not tried) | **N64: no.** One file of 296,960 bytes with all four N64 save types; RMG has one file per type. The others: to check |
| PPSSPP | `/sdcard/PSP/SAVEDATA/` | reads and writes | Same folder name; to check with a real game |
| ARMSX2 | `/sdcard/Android/data/com.armsx2/files/memcards/mcd001.ps2` and `mcd002.ps2` | reads and writes | Same card size (8,650,752 bytes) as PCSX2, where the names start with a capital `M` |

- **What's under `Android/data` is deleted with the app:** uninstalling Dolphin or ARMSX2 deletes its saves.
- **A PS2 memory card holds the saves of every game,** so two different games played on two devices already make a conflict.
- On Android 11 and newer, `adb` may not reach `Android/data` the same way: check on the future phone.

## Smaller files

Made on the laptop, without losing anything; the ISOs stay there as the originals. Gain on the one game tried for each:

| Format | For | Gain | Command |
| --- | --- | --- | --- |
| RVZ | GameCube, Wii | 39 % | `flatpak run --command=dolphin-tool org.DolphinEmu.dolphin-emu convert -f rvz -b 131072 -c zstd -l 5 -i game.iso -o game.rvz` |
| CHD | PS2 (DVD games) | 32 % | `chdman createdvd -i game.iso -o game.chd` |

`chdman` is in Fedora's `mame-tools` package, which also installs MAME itself (359 MiB in all).
