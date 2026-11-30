# Canberra Explorer 2.1 — Test Plan

Status: **PREVIEW / NOT RELEASED**  
Target: Android app and PWA. The PR APK must load the matching Netlify deploy preview.

## Implemented preview scope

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

- [ ] Pull request build completes and uploads a test APK artifact.
- [ ] Test APK points to the matching PR Netlify preview, not the stable website.
- [ ] Inline JavaScript syntax check passes.
- [ ] Netlify deploy preview completes.
- [ ] Existing GitHub Pages production site and stable APK remain unchanged.

## Manual functional checks (required before release)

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
- Do not merge to main or replace the latest stable APK until the automated build and required device checks pass.

## Test record

Record build commit, APK version, device model, Android version, test date, result and evidence for each manual check.
