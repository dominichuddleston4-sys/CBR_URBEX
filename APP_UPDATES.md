# Canberra Explorer — App Update Log

## Current release: v2.2 — 30 November 2026

**Status:** The signed Android APK has been published and is ready for user acceptance testing. Automated build and release checks passed. Physical Android/device testing has not been performed; the user will verify the features on their phone and report results.

- **Release page:** https://github.com/dominichuddleston4-sys/CBR_URBEX/releases/tag/v2.2
- **Direct APK:** https://github.com/dominichuddleston4-sys/CBR_URBEX/releases/download/v2.2/app-release.apk
- **Latest-release APK URL:** https://github.com/dominichuddleston4-sys/CBR_URBEX/releases/latest/download/app-release.apk
- **Pull request:** https://github.com/dominichuddleston4-sys/CBR_URBEX/pull/19 — merged 30 November 2026.
- **Merge commit:** `2630af89dadc46c0239cc0c201d59ce55173bf40`.
- **Production build and release:** [GitHub Actions run 46406239074](https://github.com/dominichuddleston4-sys/CBR_URBEX/actions/runs/46406239074) — **success**. Inline JavaScript validation, permanent signing-key restoration, signed release APK build, GitHub Release creation and APK upload, update metadata publication, and commit status reporting all completed successfully.
- **Android version metadata:** `version.json` reports versionCode **390**, versionName **2.2**, and the latest-release APK URL.
- **Release asset:** GitHub Actions reported `app-release.apk` uploaded successfully to the `v2.2` release. A physical install and runtime check are still pending.
- **Website:** The GitHub Pages deployment workflow is configured to deploy on pushes to `main`; its deployment completion and the Netlify production URL https://cbrurbex.netlify.app/ could not be independently confirmed in this release check. The PR preview had previously completed successfully at https://deploy-preview-19--cbrurbex.netlify.app/.

### Included in v2.2

- Clustered map pins, selectable category layers and historical map mode.
- Multi-stop trip planner with up to 10 directory-confirmed map pins, straight-line distance estimates and Google Maps hand-off.
- Private custom collections stored on the device.
- Field kit with tap-to-request GPS, device compass, explicitly requested Open-Meteo weather and a local safety checklist.
- Private before/current/after photo studio and comparisons; photos stay on the device and are not uploaded to the shared Firebase gallery.
- Personal source-backed research checks that do not change shared directory verification.
- Local watchlist and local condition-report counts; no remote alerts or push notifications.
- Exportable offline field pack containing selected records; map tiles are not included.
- Local community suggestions for manual review/export; suggestions are not automatically sent or published.
- Backup/restore and clear-personal-data handling extended for the new local records.

### Privacy and operating notes

- No new Firebase writes or Firestore-rule changes were introduced for the 2.2 tools.
- GPS is requested only after the user taps the field-kit control. Coordinates are sent to Open-Meteo only after the user explicitly taps the weather action.
- Collections, photos, research checks, watchlist, safety checklist and community suggestions are local to the device/browser.
- The offline field pack is a data export, not an offline map-tile download.
- Trip distance is straight-line only; Google Maps calculates the actual route.

### User acceptance testing

The checklist in [the 2.2 test plan](docs/CANBERRA_EXPLORER_2_2_TEST_PLAN.md) is intentionally left unchecked until the user tests the installed update. Do not describe GPS, compass, photo handling, offline behaviour, upgrade/sign-in, map loading or other device behaviour as passed without user/device evidence.

### Post-release source polish

A follow-up source commit `902c180ef46a4f6cb56e5ae9525578ff1679a382` updates the app-info label to 2.2, changes the tools badge from preview to release, and aligns photo saving with the eight-photo local retention limit. The follow-up production build [run 46406239074](https://github.com/dominichuddleston4-sys/CBR_URBEX/actions/runs/46406239074) succeeded with versionCode 390 and uploaded the refreshed `v2.2` APK.

---

This is the running release record for the Canberra Explorer Android app and PWA in the [CBR_URBEX GitHub repository](https://github.com/dominichuddleston4-sys/CBR_URBEX).