## Canberra Explorer 2.2 — prepared test build (not released)

**Status:** Automated build and preview deployment passed. Manual Android acceptance checks remain pending. PR #19 is open; production 2.1 remains live.

- **Pull request:** https://github.com/dominichuddleston4-sys/CBR_URBEX/pull/19
- **Latest PR commit:** `9e36704e16b6e2d460784512aed7967d2258b15f`
- **Automated build:** [GitHub Actions run 46403720061](https://github.com/dominichuddleston4-sys/CBR_URBEX/actions/runs/46403720061) — **success**. JavaScript validation, signing-key preparation, signed test APK build and artifact upload passed. Production release publication and GitHub Pages publication were correctly skipped for the PR build.
- **Test APK artifact:** `canberra-explorer-test-apk`, artifact ID `15370937749`; [download from Actions run](https://github.com/dominichuddleston4-sys/CBR_URBEX/actions/runs/46403720061). SHA-256: `74dab647349f97ce16b34c65cfc03b9add8e0ab8e9c383fc0b14f8eeebf1150d`. Expires 14 December 2026.
- **Preview website:** https://deploy-preview-19--cbrurbex.netlify.app/ — Netlify reported the PR preview ready.
- **Version metadata:** `version.json` is prepared as versionCode 381 / versionName 2.2.
- **Release workflow:** corrected to use the version metadata for the APK version and GitHub release tag, replacing the old fixed `v0.2.0` tag.
- **Production status:** no merge, latest-release APK publication or production website deployment has been performed for 2.2. The live 2.1 release remains unchanged.

### Included in the 2.2 preview
- Clustered map pins, selectable category layers and historical map mode.
- Multi-stop trip planner (up to 10 mapped stops); Google Maps hand-off and straight-line distance estimates.
- Private custom collections.
- Field kit with tap-to-request GPS, device compass, opt-in Open-Meteo weather and a local safety checklist.
- Private before/current/after photo studio and comparisons.
- Personal source-backed research checks, local watchlist and local condition-report count.
- Exportable offline field pack; map tiles are not included.
- Local community suggestions for manual admin review; no automatic publication or Firebase writes.
- Backup/restore and data clearing extended for new local records.

### Remaining release gate
Physical Android testing is not recorded. The detailed feature checklist is in [the 2.2 test plan](docs/CANBERRA_EXPLORER_2_2_TEST_PLAN.md). GPS/compass permission behaviour, weather disclosure, photo storage, offline exports, backup/restore, clearing personal data, upgrade/sign-in and general UI behaviour must be tested on a phone before treating the release as accepted. Do not represent the automated build as proof that these runtime features work.
