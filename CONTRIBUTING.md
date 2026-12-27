# Contributing to NXTPAPER_E-Ink-Pre-Commitment-Mode

Welcome! We are excited to collaborate with the TCL NXTPAPER community.

## Our Niche & Philosophy

This project is dedicated exclusively to **TCL NXTPAPER devices with physical buttons and switches** (such as the NXTPAPER Key / physical slider).

Instead of diluting the project into a generic screen-dimmer or trying to support every phone manufacturer, we purposefully specialize in TCL's unique hardware: pairing their physical e-ink switch and native Max Ink reading environment with an enforceable, distraction-free pre-commitment mechanism powered by [Shizuku](https://shizuku.rikka.app/).

Whether you are a developer, a researcher, or a TCL NXTPAPER phone owner, your contributions are warmly welcomed!

---

## Ways You Can Contribute

### 1. Test Your TCL NXTPAPER Handset
The easiest and most valuable way to contribute is by running the guided setup on your own TCL phone or tablet:
- Models of interest include: **TCL 40 NXTPAPER / 5G**, **TCL 50 NXTPAPER / 50 Pro**, **TCL 70 Pro**, **NXTPAPER tablets**, and different regional/carrier firmware releases.
- Open the app, go to **Phone setup → Show → Preview compatibility report**, review your details, and click **Open GitHub report form**.
- Both successful tests and failed attempts help us map out firmware variations!

### 2. Submit a New TCL Device Profile
If you have an untested TCL NXTPAPER model or a new firmware release:
- Extract hardware parameters safely using the read-only `nxtpaper_diag.py` script.
- Create a new declarative `.properties` file under `compatibility/profiles/`.
- See our comprehensive [Guide to Adding TCL Device Profiles](docs/ADDING_TCL_PROFILES.md).

### 3. Localization & Translations
The app currently supports English and Arabic. We welcome translations into other languages!
- Translation files live under:
  - English: [nxtpaper_guard/app/src/main/res/values/strings.xml](nxtpaper_guard/app/src/main/res/values/strings.xml)
  - Arabic: [nxtpaper_guard/app/src/main/res/values-ar/strings.xml](nxtpaper_guard/app/src/main/res/values-ar/strings.xml)
- To add a new language, create `values-<locale>/strings.xml` and add the locale tag to `nxtpaper_guard/app/src/main/res/xml/locales_config.xml`.

### 4. Code & Test Improvements
We welcome bug fixes, documentation improvements, and architectural refinements for the Kotlin Android application (`nxtpaper_guard`), the shell daemon (`nxtpaper_guard.sh`), and the PC diagnostic tools (`nxtpaper_diag.py`).

---

## Development & Test Environment Setup

### Prerequisites
- **Python 3.10+**: Used for the test suite, diagnostic tools, and PC controller.
- **JDK 17**: Required for building the Android application.
- **Android SDK**: Platform 36 and Build-Tools 36.0.0.
- **Git for Windows** (or Linux shell): Required for running shell test mocks.

### 1. Running the Python Test Suite
From the repository root:
```powershell
python -m unittest -v
```
All 276+ test cases cover state transitions, firmware parsing, timeout bounds, and recovery mechanisms. All tests must pass before submitting any pull request.

### 2. Running Android Unit Tests & Lint
From the `nxtpaper_guard` directory:
```powershell
cd nxtpaper_guard
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug --max-workers=1 --no-parallel --console=plain
```
Ensure there are zero lint errors and all unit tests pass.

---

## Strict Safety & Architecture Guidelines

Because this app manages hardware mode switches and interacts with Shizuku (UID 2000 shell), safety is paramount. Any contribution must respect these principles:

1. **No Dangerous Shell Execution**: Profiles and adapters are declarative key-value data, never executed as scripts.
2. **Passive Proof Before Active Commands**: The app never sends mode-switch commands until the owner has physically demonstrated Normal → Max Ink → Normal transitions.
3. **Always Guarantee Normal Restoration**: If any error, unexpected input, or timeout occurs, the system must immediately restore normal phone operation.
4. **Zero-Knowledge Privacy**: Compatibility reports must never contain serial numbers, user account details, installed app lists, or private keys.

---

## Pull Request Process

1. Fork the repository and create your feature branch:
   ```bash
   git checkout -b feature/tcl-50-pro-profile
   ```
2. Commit your changes with clear, descriptive commit messages.
3. Run the complete test suite locally:
   - `python -m unittest -v`
   - `cd nxtpaper_guard && .\gradlew.bat testDebugUnitTest`
4. Push to your fork and submit a Pull Request using our [PR Template](.github/pull_request_template.md).
5. Explain your changes, device tested, and verification evidence.

Thank you for helping make TCL NXTPAPER the ultimate distraction-free reading and focus device!
