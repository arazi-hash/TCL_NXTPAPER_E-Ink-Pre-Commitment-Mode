# Adding a TCL NXTPAPER Device Profile

This guide explains how TCL NXTPAPER hardware switches work and how to create a new device profile for an untested model or firmware release.

---

## 1. How the TCL NXTPAPER Physical Switch Operates

TCL NXTPAPER devices with a physical slider or button (such as the TCL 40 NXTPAPER, 50 Pro, and 70 Pro) interface with Android through several distinct software and hardware layers:

1. **Kernel Input Device**:
   - The physical switch is registered as a Linux input event node named `tswt` (TCL Switch) under `/dev/input/event*`.
   - Sliding the switch emits Linux scancodes (typically `592` for ON and `593` for OFF, mapped at the raw kernel level to `KEY_BRIGHTNESS_MIN` and `KEY_BRIGHTNESS_MAX`).

2. **Android KeyLayout (`.kl`)**:
   - Android maps the Linux scancodes to Android key symbols in a keylayout file (such as `/system/usr/keylayout/Generic.kl`):
     ```text
     key 592   TSWT_ON
     key 593   TSWT_OFF
     ```

3. **Runtime Keycodes**:
   - At runtime, Android Framework translates these symbols into numeric keycodes (e.g. `343` / `344` or `KEYCODE_TSWT_ON` / `KEYCODE_TSWT_OFF`).

4. **TCL System Settings**:
   - When the native system transitions between Normal and Max Ink, it updates specific keys in the `settings` database (`global` or `system` table):
     - `TSWT_state`: `0` (Normal) or `1` (Max Ink)
     - `nxtpaper_ink_style_state`: Display mode state
     - `tct_nxtpaper_mode_select`: `3` (Max Ink)
     - `tct_nxtpaper_switch_imm`: `1` (Immediate switching enabled)

---

## 2. Capturing Hardware Parameters with `nxtpaper_diag.py`

To safely gather hardware parameters without changing your phone's state, use the built-in diagnostic tool.

### Prerequisites
- Connect your phone via USB with USB debugging enabled.
- Ensure ADB is available.

### Step 1: Baseline Snapshot (Normal Mode)
With the physical slider in the Normal/OFF position:
```powershell
python nxtpaper_diag.py snapshot normal_before
```

### Step 2: Input Event Watch
Start the event monitor, then physically flip the slider to Max Ink:
```powershell
python nxtpaper_diag.py watch --seconds 20 --kind both
```
Take a snapshot once Max Ink settles:
```powershell
python nxtpaper_diag.py snapshot max_ink
```

### Step 3: Return to Normal
Physically flip the slider back to Normal, wait for the screen animation to finish, and snapshot:
```powershell
python nxtpaper_diag.py snapshot normal_after
```

### Step 4: Compare Observations
Run the comparison tool:
```powershell
python nxtpaper_diag.py compare "logs\<timestamp>-normal_before" "logs\<timestamp>-max_ink" --after "logs\<timestamp>-normal_after"
```
This generates a settings difference JSON showing exactly which system keys changed on your handset.

---

## 3. Creating the Profile File

Profiles are stored in `compatibility/profiles/<id>.properties`.

### Profile Rules:
- Format: Flat key-value pairs (`key=value`).
- Encoding: UTF-8 without BOM, LF newlines.
- **Data Only**: Never include shell code, commands, or executable logic.

### Example Profile (`compatibility/profiles/t807d-eea-amd9.properties`):
```properties
schema=1
id=t807d-eea-amd9
qualification=verified
model=T807D
device=Frida
android=16
sdk=36
fingerprint=TCL/T807D_EEA/Frida:16/BP2A.250605.031.A3/AMD9:user/release-keys
input_name=tswt
linux_on=592
linux_off=593
raw_on=KEY_BRIGHTNESS_MIN
raw_off=KEY_BRIGHTNESS_MAX
keylayout=/system/usr/keylayout/Generic.kl
layout_on=TSWT_ON
layout_off=TSWT_OFF
enter_key=343
exit_key=344
tswt_key=TSWT_state
ink_key=nxtpaper_ink_style_state
book_key=nxtpaper_book_style_state
applying_key=nxtpaper_is_applying_theme
animation_key=nxtpaper_animation_state
preset_key=tct_nxtpaper_mode_select
preset=3
immediate_key=tct_nxtpaper_switch_imm
immediate=1
evidence=FINDINGS.md
```

### Field Descriptions:
- `id`: Lowercase alphanumeric identifier, matching the filename (e.g. `t708a-global-v1`).
- `qualification`: `verified` for maintainer-reviewed handsets, `experimental` for newly contributed builds.
- `model`: Device model string (e.g. `T807D`, `T708A`).
- `device`: Hardware board/product name (e.g. `Frida`).
- `android`: Android major version number (e.g. `14`, `15`, `16`).
- `sdk`: Android SDK API level (e.g. `34`, `35`, `36`).
- `fingerprint`: Full `ro.build.fingerprint` property.
- `input_name`: Name of the kernel input node (`tswt`).
- `linux_on` / `linux_off`: Kernel scancodes.
- `keylayout`: Absolute path to the active `.kl` file.
- `enter_key` / `exit_key`: Numeric Android keycodes.

---

## 4. Validating Your Profile

1. **Python Registry Validation**:
   Run the test suite to ensure the new profile parses and meets canonical format requirements:
   ```powershell
   python -m unittest -v
   ```
2. **Android In-App Guided Setup**:
   Build the debug APK or install the latest release, grant Shizuku permission, and complete the guided physical test in **Phone setup → Show → Guided setup**.

Once verified, open a Pull Request using our [PR Template](../.github/pull_request_template.md)!
