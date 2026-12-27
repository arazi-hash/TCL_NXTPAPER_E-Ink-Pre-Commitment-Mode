# Latest checkpoint — TCL NXTPAPER open-source contribution & profile guide completed

23 November 2026, Bahrain. Founder approved focusing exclusively on the TCL NXTPAPER physical button/switch hardware niche. Community contribution pathways and documentation are now live and fully tested.

- Completed work:
  - Added [CONTRIBUTING.md](../CONTRIBUTING.md): Welcoming contribution guide for the TCL NXTPAPER community covering handset testing, profile creation, translations, development environment setup, and safety guidelines.
  - Added [.github/pull_request_template.md](../.github/pull_request_template.md): PR template with checklist for TCL hardware testing, safety validation, and automated test passage.
  - Added [.github/ISSUE_TEMPLATE/tcl_model_profile.yml](../.github/ISSUE_TEMPLATE/tcl_model_profile.yml): Structured GitHub issue form for community members proposing or submitting hardware parameters for new TCL NXTPAPER models.
  - Added [docs/ADDING_TCL_PROFILES.md](../docs/ADDING_TCL_PROFILES.md): Step-by-step technical guide explaining the kernel `tswt` node, Linux scancodes (`592/593`), Android `.kl` mappings, and how to use `nxtpaper_diag.py` to contribute new `.properties` profiles.
  - Updated [README.md](../README.md): Sharpened the niche focus on TCL NXTPAPER hardware and linked to community contribution guides and forms.
- Verification:
  - Python unit & shell regression suite: All 276 tests passed in 153.837s (`Ran 276 tests in 153.837s, OK`).
  - Android Gradle test suite: `.\gradlew.bat testDebugUnitTest` succeeded (`26 actionable tasks: 26 up-to-date`).
  - Zero regressions on the reference TCL NXTPAPER 70 Pro AMD9 implementation.
- Next step: Review git status and commit/push changes to the repository when authorized.
