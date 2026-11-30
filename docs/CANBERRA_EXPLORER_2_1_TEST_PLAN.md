# Canberra Explorer 2.1 — Test Plan

Status: **RELEASED — 30 November 2026**  
Android release: version 2.1, version code 380. The PR test APK was version 2.1-test, version code 379. Manual device verification remains outstanding.

## Released feature scope

- Advanced location category filter, preserving existing status filter, search and sort.
- Personal per-location journal: optional visit dates, notes and 1–5 rating.
- Explorer achievement badges calculated from locally stored app activity.
- Condition report form with local storage and share action.
- Explorer dashboard with counts, badges, recent reports and offline readiness notes.
- Per-location historical timeline with user-entered dates, events and source references.
- Shared Android photo gallery search by caption/uploader, retaining existing Firebase approval/report controls.
- Backup/export includes journal and condition-report records.
- Service worker cache version incremented to refresh the app shell.

## Automated / code checks

- [x] Pull request build completed and uploaded test APK artifact (run 46398998867; artifact 15368907526).
- [x] Test APK points to the matching PR Netlify preview: https://deploy-preview-18--cbrurbex.netlify.app/.
- [x] Inline JavaScript syntax and feature-anchor check passed in CI.
- [x] Netlify deploy preview completed successfully.
- [x] GitHub Pages production deployment succeeded; signed 2.1 release published and version.json reports version code 380.

## Manual functional checks (outstanding post-release verification)

### Filters and dashboard
- [ ] Category choices populate from seed and remotely loaded places.
- [ ] Category filter combines correctly with search, status, tabs and sort.
- [ ] Clear filters resets category and status.
- [ ] Dashboard counts update after saving, journaling and reporting.
- [ ] Achievements unlock at the correct thresholds and persist after restart.

### Personal journal and timeline
- [ ] A place can have a note and rating without recording a visit date.
- [ ] An explicitly entered visit date is recorded once; duplicate saves do not duplicate it.
- [ ] Journal notes remain local to the device.
- [ ] Timeline event, approximate date and source reference save and display correctly.
- [ ] User-entered source URLs open safely; non-URLs display as plain references.
- [ ] Journal and timeline survive app restart and backup/restore.

### Condition reports
- [ ] Each report type can be saved with optional notes.
- [ ] Reports appear in the dashboard and survive restart.
- [ ] Share action works on Android and browser fallback copies or displays the report.
- [ ] UI clearly states reports are local and not yet sent to other users/Firebase.
- [ ] Reports never include coordinates or instructions for entering restricted sites.

### Photo gallery
- [ ] Existing sign-in, upload, approval, report and removal behavior remains unchanged.
- [ ] Search filters loaded photo captions and uploader names.
- [ ] Search clears when a new location gallery opens.
- [ ] Unauthorized users cannot see pending photos.

### Offline / regression
- [ ] App shell and place directory load in airplane mode after an initial online visit.
- [ ] Offline dashboard accurately distinguishes cached content from online-only map tiles and Firebase photos.
- [ ] Native downloaded map area opens offline as supported by the installed map module.
- [ ] Existing map, themes, sign-in, settings, backups and location sharing still work.
- [ ] No crash on rotation, background/resume or process restart.

## Release blockers / known limits

- Condition reports are local/shareable only. A shared Firebase report inbox is not implemented.
- Offline status text is informational. It does not cache external map tiles.
- Real-device testing is required for the native Android WebView and existing Firebase gallery.
- Do not deploy new Firebase rules or enable new shared write paths as part of this preview.
- The 2.1 release is live. Complete the outstanding physical-device checks before promoting further changes or adding new shared Firebase write paths.

## Automated test record

- PR: https://github.com/dominichuddleston4-sys/CBR_URBEX/pull/18 (merged)
- Merge commit: `e148e6359c07b18c47756bb529b714e4f1a61fbb`
- PR test build: run `46398998867`, version `2.1-test`, version code `379`; artifact `15368907526`.
- Stable release build: run `46399291478`, version `2.1`, version code `380`.
- GitHub Pages deploy: run `46399291370`, success.
- Netlify deploy preview #18: success.

## Manual test record

Record device model, Android version, test date, result and evidence for each outstanding manual check. Physical Android device testing has not yet been completed.
