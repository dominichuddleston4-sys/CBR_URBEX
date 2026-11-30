# Canberra Explorer 2.2 test plan

Status: **DEVELOPMENT PREVIEW — NOT RELEASED**  
Branch: `feature/canberra-explorer-2-2`  
Target: Android app and PWA. Keep the 2.1 production APK and site unchanged until all automated checks pass and the preview is reviewed.

## Automated checks
- [x] Inline JavaScript syntax validation passes in GitHub Actions run 46402558860.
- [x] Required 2.2 UI anchors and feature functions are present.
- [x] Android 2.2-test APK built successfully; artifact 15371006353 (expires 14 December 2026).
- [x] Netlify pull-request deploy preview #19 completed successfully: https://deploy-preview-19--cbrurbex.netlify.app/.
- [x] GitHub Pages and latest signed APK remain unchanged while the PR is open.

## Feature checks
- [ ] Map clusters split into individual pins when zooming in.
- [ ] Map category layers combine correctly with the existing category filter.
- [ ] Historical map mode shows heritage places and places with personal timeline notes.
- [ ] Trip planner accepts up to 10 mapped stops, calculates only straight-line estimates and opens a multi-stop Google Maps route.
- [ ] Collections can be created, viewed, edited by removing entries and deleted without deleting places.
- [ ] GPS and compass only start after the user taps the field-kit controls.
- [ ] Weather lookup clearly discloses that GPS coordinates are sent to Open-Meteo.
- [ ] Field safety checklist persists after closing and reopening the app.
- [ ] Before/current/after photos are resized, stored locally and shown in the right location.
- [ ] Research checks require a source before a status can be marked checked and do not change shared directory status.
- [ ] Watchlist shows only local reports; no remote alert or push-notification claim is made.
- [ ] Offline field pack exports selected data and excludes unconfirmed coordinates and map tiles.
- [ ] Community suggestions remain local and export for manual review; no Firebase writes.
- [ ] Backup and restore preserve all 2.2 local data.
- [ ] Clearing personal data removes 2.2 local data as well as 2.1 personal data.

## Privacy and safety constraints
- Do not add Firebase write permissions or publish user submissions automatically.
- Do not add exact access instructions or sensitive/private location coordinates.
- Weather requests must only happen after explicit user action.
- Clearly distinguish personal research checks from official/public verification.
- Do not claim offline map tiles are included in the JSON field pack.

## Manual device record
Record Android device model, OS version, test date, result and any screenshots for the checks above. Automated builds do not replace testing on a physical phone.
