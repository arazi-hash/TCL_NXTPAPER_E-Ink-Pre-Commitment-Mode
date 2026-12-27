## Summary of Changes

A concise description of the problem solved, feature added, or profile contributed.

## Category
- [ ] New TCL NXTPAPER Device Profile (`compatibility/profiles/`)
- [ ] Bug fix in Android app (`nxtpaper_guard`)
- [ ] Bug fix in shell daemon or PC scripts (`nxtpaper_guard.sh` / `nxtpaper_diag.py`)
- [ ] Localization / Translation
- [ ] Documentation update

## TCL Device Testing (if applicable)
- **TCL Model**: (e.g. TCL NXTPAPER 70 Pro T807D, TCL 50 Pro, TCL 40)
- **Android Version & Build Fingerprint**:
- **Hardware Button / Switch Type**: (e.g. 2-position physical slider, cycle button)
- **Test Result**: (e.g. Guided setup passed, manual physical switch verified)

## Verification Checklist
- [ ] I ran `python -m unittest -v` and all tests passed (zero failures).
- [ ] I ran `cd nxtpaper_guard && .\gradlew.bat testDebugUnitTest` and all tests passed.
- [ ] No private user data, serial numbers, personal app lists, or signing keys are included.
- [ ] Declarative `.properties` files contain only key-value data, never executable shell code.
