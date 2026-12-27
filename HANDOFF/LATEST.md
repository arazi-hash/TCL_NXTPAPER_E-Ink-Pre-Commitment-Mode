# Project checkpoint

Updated: 2026-12-27 09:03:00 +03:00 (Asia/Riyadh)
Project / root: `C:\AnalogAnchor_NXTPAPER_Demo`
Task / checkpoint owner: `1.0.6-beta.4` (`versionCode = 10`) — unblock reinstall, fix stale-lock recovery, auto-resume on app restart/reopen, idle read resilience, live TCL verification, and GitHub/ShizuCoreFetch publication
Status: complete

## Objective and latest user steering

Founder asked to diagnose why the physical NXTPAPER button stopped activating, why reinstalling the downloaded APK failed with *"please uninstall it again"*, install the right version on the connected TCL NXTPAPER 70 Pro (`XCCYGE8H79GEB6YD`), ensure the guard resumes on app restart/reopen without breaking again, and push `1.0.6-beta.4` (`versionCode = 10`) to GitHub for ShizuCoreFetch sync.

## Completed and saved

- **Root causes fixed in `1.0.6-beta.4` (`versionCode = 10`, commit `27607b5`):**
  1. Leftover uninstalled-with-data package stub on User 100 (`cloneUser`, old private-signed `1.0.6-beta.2` key `36b5feda`) blocked installing public APKs. Purged globally via `adb uninstall com.analoganchor.nxtpaperguard`; installed `1.0.6-beta.4` strictly on User 0 with the permanent public certificate (`434a6ec4...`).
  2. Stale previous-boot and same-boot dead-daemon `/data/local/tmp/nxtpaper_guard.lock/` wedged `GuardRuntime.deployFiles()`. Fixed in `GuardRuntime.kt` via `dead_valid_pid`, `recoverStaleBeforeStart()` (calling bundled `reset-stale`), `controllerUpToDate()`, safe dead-PID lock cleanup under `operation.lock`, and clearing stale `^ERROR:` state caches before `nohup`.
  3. Reopening/restarting the app or reconnecting Shizuku only polled `STATUS`. Added `AutoResumePolicy.kt` and wired `MainActivity.kt` to auto-start once per visit/reconnect when `desired == true`, while surfacing an attention summary + auto-expanding recovery UI if an unrecoverable conflict exists.
  4. Hardened `nxtpaper_guard.sh` idle phases (`WAIT_SWITCH`/`IDLE`/`WAIT_OFF`) to tolerate up to 10 consecutive transient `settings list secure` hiccups without issuing commands, preserving 3-tick fail-fast during active commitments.
- **Verification completed:**
  - `python -m unittest -q`: **278 passed** (`OK`).
  - `.\gradlew.bat testDebugUnitTest lintDebug assembleRelease`: **BUILD SUCCESSFUL**.
  - `scripts/verify_publication.py --require-screenshots`: **passed** for `1.0.6-beta.4` / code `10`, SHA-256 `38343dcf011bfc1b2556a4fb5920a6f4742a89aff99073ebd87fdc11f63d89a`, permanent public cert `434a6ec4f84e1720f8f05e826fe2ccc0d148c47df73e561eac02d1b6f0845202`.
  - Archived locally under ignored `dist/resume-reliability-1.0.6-beta.4/E-Ink-Precommitment-Mode-1.0.6-beta.4.apk` (+ `.sha256`).
  - Live TCL handset (`T807D` / `Frida`, Android 16 `AMD9`, User 0): passed full guided physical+software setup (`QUALIFIED`), normal Start (`WAIT_SWITCH`), previous-boot stale-lock cold restart recovery, same-boot `SIGKILL` warm reopen recovery, and stale `ERROR` cache warm reopen recovery.
- **Published to GitHub:**
  - Branch `codex/nxtpaper-demo` pushed at commit `27607b5eda5e1758d46b96ed6229f5e1b0e5b8df` (preceded by `5c041a1` for 23 Nov community docs).
  - Tag `v1.0.6-beta.4` and GitHub prerelease published at `https://github.com/arazi-hash/TCL_NXTPAPER_E-Ink-Pre-Commitment-Mode/releases/tag/v1.0.6-beta.4` with `E-Ink-Precommitment-Mode-1.0.6-beta.4.apk`, `.sha256`, and `RELEASE_NOTES.md`; anonymous public APK download verified byte-for-byte.

## In progress or not yet done

- ShizuCoreFetch crawls GitHub asynchronously; monitor `Verify CoreFetch sync` GitHub Actions run to confirm catalog picks up `v1.0.6-beta.4`.

## Verification and working tree

- Branch: `codex/nxtpaper-demo` synced with `origin`.
- Connected TCL currently has `1.0.6-beta.4` (`versionCode = 10`, User 0) installed, `QUALIFIED`, and live guard running in `WAIT_SWITCH`.

## Exact next action

Optionally check the `Verify CoreFetch sync` workflow run and let the founder test flipping the physical NXTPAPER switch into a live commitment.

## Resume prompt

Read AGENTS.md, HANDOFF/START_HERE.md, this checkpoint and its referenced task files in this project. Check the actual files and current working state, then continue the unfinished task within the existing authorization. Preserve unrelated work and save updated checkpoints as you go.
