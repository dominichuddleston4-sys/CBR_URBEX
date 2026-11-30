# Canberra Explorer 2.2 test plan

Status: **RELEASED — READY FOR USER ACCEPTANCE TESTING — DEVICE CHECKS PENDING**

Release date: 30 November 2026  
Android version: 2.2 (versionCode 390)  
Pull request: [#19](https://github.com/dominichuddleston4-sys/CBR_URBEX/pull/19) — merged  
Merge commit: `2630af89dadc46c0239cc0c201d59ce55173bf40`

## Production release checks — passed

- [x] Inline JavaScript syntax validation and required 2.1/2.2 feature anchors passed.
- [x] Permanent Android signing key restored successfully in the production workflow.
- [x] Signed release APK built successfully.
- [x] GitHub Release `v2.2` created and `app-release.apk` uploaded successfully.
- [x] Update metadata published; `version.json` reports versionCode 390 and versionName 2.2.
- [x] Final production workflow run [46406239074](https://github.com/dominichuddleston4-sys/CBR_URBEX/actions/runs/46406239074) completed successfully, including the refreshed APK upload to release `v2.2`.
- [x] No new Firebase writes or Firestore-rule changes were introduced for the 2.2 tools.

## Android feature acceptance checks — user testing pending

These are post-release user acceptance checks, not claims of completed device testing. Leave each box unchecked until tested on a real phone.

- [ ] Install/update from the current 2.1 Android app; confirm app opens and reports version 2.2.
- [ ] Confirm Google sign-in, account state and logout still work.
- [ ] Confirm the map loads, current place data appears and normal navigation remains responsive.
- [ ] Map clusters split into individual pins when zooming in.
- [ ] Map category layers combine correctly with the existing category filter.
- [ ] Historical map mode shows heritage places and places with personal timeline notes.
- [ ] Trip planner accepts up to 10 directory-confirmed map pins, shows straight-line estimates and opens a multi-stop Google Maps route.
- [ ] Collections can be created, viewed, edited by removing entries and deleted without deleting places.
- [ ] GPS permission is requested only after tapping Get GPS position; position and accuracy display correctly.
- [ ] Compass starts only after tapping Start compass and behaves correctly on the device.
- [ ] Weather coordinates are disclosed and sent to Open-Meteo only after the user taps Weather near me.
- [ ] Field safety checklist persists after closing and reopening the app.
- [ ] Before/current/after photos can be selected, resized, stored locally and shown against the correct location; verify the eight-photo local retention limit and backup/restore.
- [ ] Research checks require a public source before a checked status can be saved and do not change shared directory status.
- [ ] Watchlist shows only local condition reports; no remote alert or push-notification claim is made.
- [ ] Offline field pack exports selected data and excludes unconfirmed coordinates and map tiles.
- [ ] Community suggestions remain local and can be exported for manual review; no Firebase writes occur.
- [ ] Backup and restore preserve the new local 2.2 records.
- [ ] Clear personal data removes 2.2 local data as well as 2.1 personal data.
- [ ] Confirm app update detection, download/installation prompt and update-banner clearing.

## Privacy, safety and known limitations

- GPS is user-initiated. Weather requests transmit coordinates to Open-Meteo only after the explicit weather action.
- Photos, collections, research checks, watchlist, safety checklist and suggestions are local to this device/browser; the 2.2 photo studio does not upload to the shared Firebase gallery.
- The watchlist is local-only and does not provide remote change detection or push notifications.
- Community suggestions are not automatically sent to the admin or published.
- The offline field pack exports data only; it does not include map tiles or guarantee offline routing.
- Trip distances are straight-line estimates; Google Maps handles road routing after hand-off.
- Do not add Firebase write permissions or publish user submissions automatically.
- Do not add exact access instructions or sensitive/private location coordinates.
- Clearly distinguish personal research checks from official/public verification.
- Do not claim offline map tiles are included in the JSON field pack.

## Website deployment status

The production signed APK and GitHub Release upload are confirmed by the successful Actions run. The GitHub Pages workflow is configured for pushes to `main`, but its deployment completion and the Netlify production URL https://cbrurbex.netlify.app/ were not independently verified during this check. Do not mark the production website as verified until it has been opened and checked.

## Manual device record

Record Android device model, OS version, test date, result and screenshots for the checks above. Automated CI and a successful signed APK build do not replace physical-device testing. The user will provide the device results.

## Explorer tools reliability follow-up — proposed changes (not yet released)

This follow-up hardens the existing 2.2 tools without changing Firebase rules or making local data public:

- GPS now checks secure-context availability, validates returned coordinates and gives actionable permission/timeout/unavailable messages.
- Weather validates the device position and API response before displaying values; failures are logged locally and explained without exposing coordinates in the UI.
- Compass now has an explicit stop control, removes listeners on close and reports when no sensor heading arrives. Real-device sensor behaviour still requires user acceptance testing.
- Location research checks and community suggestions validate public source URLs/references and only update in-memory records after localStorage confirms the save.
- JSON exports share a safer download helper that keeps the object URL alive briefly after the download click; field-pack exports deduplicate selections and clarify that map tiles/offline routing are not included.
- Watchlist changes validate the selected place and report storage failures rather than silently claiming a save.

Automated CI must validate inline JavaScript syntax and build a test APK for this follow-up PR. No claim is made that GPS, compass, camera, offline operation or other Android hardware checks have passed; these remain physical-device acceptance tests after installation.
