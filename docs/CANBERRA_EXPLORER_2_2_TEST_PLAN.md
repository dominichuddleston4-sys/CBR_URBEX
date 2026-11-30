# Canberra Explorer 2.2 test plan

Status: **AUTOMATED BUILD PASSED — DEVICE ACCEPTANCE TESTING PENDING — NOT RELEASED**
Branch: `feature/canberra-explorer-2-2`
Target: Android app and PWA. Keep the 2.1 production APK and site unchanged until the preview is reviewed and required device checks are recorded.

## Automated checks — passed
- [x] Inline JavaScript syntax validation and required 2.1/2.2 feature anchors passed in GitHub Actions run 46403720061.
- [x] Signed 2.2-test APK build completed successfully in run 46403720061.
- [x] Test APK artifact 15370937749 uploaded; SHA-256: `74dab647349f97ce16b34c65cfc03b9add8e0ab8e9c383fc0b14f8eeebf1150d`; available until 14 December 2026.
- [x] Netlify pull-request deploy preview #19 completed successfully: https://deploy-preview-19--cbrurbex.netlify.app/.
- [x] Release workflow version/tag configuration corrected to read versionName/versionCode from `version.json`; production release publishing remains separate from the PR test build.
- [x] No new Firebase writes or Firestore rules were introduced by the 2.2 feature set.
- [x] The 2.1 production APK and public website were not changed by this PR build.

## Manual Android feature checks — not yet performed
- [ ] Map clusters split into individual pins when zooming in.
- [ ] Map category layers combine correctly with the existing category filter.
- [ ] Historical map mode shows heritage places and places with personal timeline notes.
- [ ] Trip planner accepts up to 10 mapped stops, calculates only straight-line estimates and opens a multi-stop Google Maps route.
- [ ] Collections can be created, viewed, edited by removing entries and deleted without deleting places.
- [ ] GPS and compass only start after the user taps the field-kit controls.
- [ ] Weather lookup clearly discloses that GPS coordinates are sent to Open-Meteo and only runs after explicit action.
- [ ] Field safety checklist persists after closing and reopening the app.
- [ ] Before/current/after photos are resized, stored locally and shown in the right location.
- [ ] Research checks require a source before a status can be marked checked and do not change shared directory status.
- [ ] Watchlist shows only local reports; no remote alert or push-notification claim is made.
- [ ] Offline field pack exports selected data and excludes unconfirmed coordinates and map tiles.
- [ ] Community suggestions remain local and export for manual review; no Firebase writes.
- [ ] Backup and restore preserve all 2.2 local data.
- [ ] Clearing personal data removes 2.2 local data as well as 2.1 personal data.
- [ ] Install/upgrade from the current 2.1 Android app and confirm sign-in, map loading, update handling and basic navigation.

## Privacy and safety constraints
- Do not add Firebase write permissions or publish user submissions automatically.
- Do not add exact access instructions or sensitive/private location coordinates.
- Weather requests must only happen after explicit user action.
- Clearly distinguish personal research checks from official/public verification.
- Do not claim offline map tiles are included in the JSON field pack.

## Manual device record
Record Android device model, OS version, test date, result and screenshots for the checks above. Automated CI and a successful APK build do not replace physical-device testing. Do not mark these checks passed without evidence.
