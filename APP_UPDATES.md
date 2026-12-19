## Security and interface upgrade prepared: v4.3 — 20 December 2026

- Removes the hard-coded local Admin Panel password. The panel is now shown and unlocked only when the installed Android app confirms the verified owner account; the local prompt was never a secure authorization boundary.
- Makes the owner Admin Panel easier to find and use, with a direct Open Admin Panel label, clearer device-ban instructions, scrollable admin content and larger mobile controls.
- Synchronizes device-ban state to each matching registered profile in the same Firestore batch as the central deviceBans record. New profiles start with deviceBanned=false; owner-only rules prevent users changing that field themselves.
- Extends Firebase Storage authorization to reject uploads, downloads and pending-photo access for profiles marked deviceBanned, while retaining approved-photo metadata checks and owner/moderator moderation access. This uses the profile mirror so the Storage rule stays within Firebase's two-document cross-service lookup limit.
- Bumps Android/PWA metadata to versionName 4.3 and versionCode 446; advances the service-worker shell cache to v55.
- Status: prepared on a review branch. Firebase Firestore and Storage emulator validation, Android build, CodeQL, rule deployment, signed release and real-device testing are required before publication.

## Auto-update, performance and map expansion prepared: v4.2 — 14 December 2026

- Advances Android/PWA release metadata to versionName 4.2 and versionCode 445; advances the service-worker shell cache to v54.
- Enables the signed Android release workflow to run automatically when release-bearing changes reach main; installed Android apps already check version.json on resume, download newer signed-release APKs from the trusted GitHub Releases path, and leave final installation approval to Android.
- Keeps the PWA service worker refreshing the app shell and places data when online, while retaining cached content for offline use.
- Adds two source-documented abandoned/heritage map entries: Rock Valley Homestead stabilised ruin (public daily viewing) and the Glenburn/Burbong Heritage Ruins Trail (public trailhead pin representing the signed trail network, not individual ruin coordinates).
- Improves WASH AWAY / Drains with a live search across public surface-asset names, suburbs and asset types; search filtering works with the existing surface-channel, green-pin, yellow-water and red-research layer controls, and live counts reflect active visible layers.
- Retains all existing location entries and pin positions; no underground stormwater alignments, drain entrances, access points or private-site coordinates are added.
- Status: prepared on a review branch. CI, signed APK build, public website deployment and real-device testing are required before publication.

## Maintenance & reliability update prepared: v4.1 — 14 December 2026

- Bumps Android/PWA release metadata to versionName 4.1 and versionCode 444.
- Advances the service-worker shell cache to v53 so installed web apps fetch the updated app shell.
- Prevents overlapping GitHub Pages deployments from cancelling an in-progress deployment; the deployment job now has a 20-minute ceiling for clearer failure reporting.
- Prevents newer pushes from cancelling an in-progress Android build/release workflow, reducing the chance of an APK publish being interrupted mid-run.
- Adds CI validation that the release metadata, HTML release marker and service-worker cache version remain aligned.
- Adds automatic Android APK update checks on app resume and automatically downloads a newer trusted GitHub release once detected; Android still asks the user to approve installation. Duplicate downloads are prevented, and the app remains usable if the update service is unavailable.
- Preserves all existing locations, map pins, categories, filters, Drains data/safety boundaries, settings, Explorer tools and offline cache strategy.
- Status: prepared on a review branch. Pull-request checks and deployment verification are required; no public release or APK has been published by this change.

## 4.0 expansion prepared: abandoned heritage stops + Drains tools — 14 December 2026

- Promoted seven existing, source-documented public heritage ruin records into the Abandoned Places category: Bobeyan Homestead Ruins, Lone Pine Homestead Ruins, Tin Dish School, Palmerville, The Valley Ruin and both Crinigan's Hut entries. Added the newly documented Former Flints Homestead Site as a public trailhead-reference pin (not an exact ruin coordinate). Their notes retain public-track / park-only guidance; no coordinates were invented for remote or sensitive sites.
- Added Drains map layer controls for ACT Government surface channels, green representative pins, yellow public surface-water pins and red unverified district research groups.
- Added feature totals, show-all, fit-to-features and reset-view map tools to make the Drains map easier to explore.
- Underground routes, entrances, access points and exact coordinates from private KML material remain excluded.
- These additions are included in the existing 4.0 performance branch and remain unpublished pending automated checks and device testing.

## Performance update prepared: v4.0 — 14 December 2026

- Caches the combined place directory in memory and invalidates it only when new places are loaded or personal additions change, reducing repeated array allocations during search, filtering and map refreshes.
- Avoids recalculating dashboard statistics on every search keystroke; list rendering uses cached saved-place and research-verification lookups for the current render.
- Uses a dedicated Leaflet marker layer so map refreshes clear one layer rather than removing markers individually.
- Debounces map zoom redraws and search input rendering to reduce repeated work while the user is interacting.
- Enables off-screen location-card rendering containment to reduce work on long lists, especially on mobile devices.
- Preserves existing map styles, pins, filters, settings, saved data, Explorer tools and offline shell behaviour.
- Version metadata: versionCode 443, versionName 4.0; PWA service-worker cache v52.
- Status: prepared for review; CI checks, deployment and Android/iPhone real-device performance tests are required before publication.

## WASH AWAY map update: v3.9 — 14 December 2026

- Retains all existing named entries in the Drains directory.
- Adds red district-level reference pins that group named entries by broad Canberra area, so names can be seen on the map without inventing exact locations.
- Red pins are explicitly labelled unverified area references, not individual drain positions.
- Existing green ACT Government surface open-drain assets and yellow verified public surface-water assets remain unchanged.
- Does not publish underground KML linework, drain entrances, access points or guessed coordinates.
- Version metadata: versionCode 442, versionName 3.9; PWA service-worker cache v51.
- Status: prepared for review; automated builds, deployment and real-device checks are required before publication.

## WASH AWAY release prepared: v3.8 — 14 December 2026

- Expanded the Drains map from a limited north-Canberra suburb query to the territory-wide ACT Government Open Drain Assets layer.
- Added paged loading for the public open-drain, floodway and spillway dataset, with representative green map pins and green surface-channel lines.
- Expanded the public surface-water overlay to ACT Government wetlands, urban ponds and bioretention areas; verified surface features use yellow pins.
- Reserved red pins for unverified submissions. Existing broad district references remain contextual only.
- Excluded stormwater pipes, culverts, manholes, sumps, headwalls and underground access information from the public map.
- Added source and coverage caveats: ACT Government data may omit privately managed, other-directorate and Federal Government assets; map tiles and live data require internet access.
- Version metadata: versionCode 441, versionName 3.8; PWA service-worker cache v50.
- Status: prepared on branch wash-away-3-8; automated builds and real-device testing are required before publication.

# Canberra Explorer — App Update Log

## Security release prepared: v3.7 — 13 December 2026

- Android WebView now disables local-file/content access, mixed HTTP content, third-party cookies and automatic JavaScript windows; Safe Browsing is enabled where supported.
- WebView top-level navigation is restricted to the trusted HTTPS app path; external HTTPS links open outside the app and non-HTTPS navigation is blocked.
- Removed the embedded third-party map iframe fallback and added a restrictive frame/object/base-URI Content Security Policy.
- Firestore profile display names and shared-photo base64 payloads receive stricter validation; the Firestore rules compile in the Firebase Emulator CI check.
- Pull-request builds now use unsigned debug APKs; Android signing secrets are only used for trusted pushes to main.
- Release publishing is isolated in a separate job with write access; the build/test job uses read-only repository access.
- Added weekly Dependabot updates for Gradle and GitHub Actions, plus scheduled CodeQL analysis for Java/Android and JavaScript.
- Version metadata: versionCode 440, versionName 3.7; PWA service-worker cache v49.
- Firebase rule deployment and real-device sign-in, gallery, map and admin tests remain outstanding; CI validation alone is not a complete security certification.

## Security hardening — 13 December 2026

- Hardened the Android WebView: disabled local-file/content access, blocked mixed HTTP content, enabled Safe Browsing where supported, disabled third-party cookies and automatic JavaScript window opening.
- Restricted in-WebView navigation to the official HTTPS app path; non-HTTPS links are blocked and external HTTPS links open outside the app.
- Tightened Firestore profile validation so display names must be strings of at most 80 characters.
- Tightened shared-photo metadata validation to reject empty or non-base64 image payloads.
- Existing Firebase authentication, verified-owner admin checks and signed-in data access rules remain in place.
- Physical device testing and Firebase Emulator rule tests remain required before calling the security changes fully verified.

## Prepared release: v3.6 — 12 December 2026

- Added clear keyboard-focus outlines to interactive controls.
- Increased navigation and button touch targets for easier use on phones.
- Set form controls to a mobile-friendly text size to reduce accidental browser zoom.
- Added reduced-motion support for users who prefer less animation.
- Bumped the PWA service-worker cache to v48 so installed web-app copies can fetch the refreshed shell.
- Retained existing maps, research leads, Drains safety notices and navigation behaviour.
- Version metadata: versionCode 439, versionName 3.6.
- Physical Android and iPhone testing is still required after deployment.

## Maintenance verification — 13 December 2026

- Audited all 169 location records: names, area descriptions, status and notes are present; no duplicate names were found.
- Checked stored map coordinates: coordinate pairs are complete, numeric and within the Canberra/ACT validation bounds.
- Confirmed the PWA service-worker cache is v48 and corrected the v3.6 release note above.
- The embedded JavaScript validation, signed Android release build, debug APK build and GitHub Pages deployment all passed on the current main commit.
- This is a repository/data consistency check, not a substitute for hands-on testing on Android and iPhone devices.

## Next release: v3.1.5 — 9 December 2026

- Removed the visible Leaflet branding from the main and Drains map attribution corners.
- Kept the required basemap credits for OpenTopoMap, OpenStreetMap and SRTM visible.
- Retained map controls, tiles, markers and drain safety warnings.
- Bumped the PWA service-worker cache to v46 and version metadata to 3.1.5 (versionCode 437).


## Next release: v3.1.4 — 9 December 2026

- Replaced the Drains tab's standard street basemap with an OpenTopoMap terrain layer to give it a Hema-inspired topographic look, including terrain shading and contour detail.
- Styled the broad district markers in forest green with a light sand-coloured outline.
- Clearly labels the layer as Hema-inspired; it does not use Hema's proprietary map data or imply endorsement.
- Retained broad district-only markers, safety warnings and no underground routes or access points.
- Includes visible OpenTopoMap, OpenStreetMap and SRTM attribution; map tiles require internet access.
- Version metadata: versionCode 436, versionName 3.1.4; service-worker cache v45.


## Current release: v3.1.3 — 9 December 2026

**Status:** Prepared to publish after automated website and signed-APK workflows pass. Physical Android-device testing is still required.

- **Version metadata:** versionCode **435**, versionName **3.1.3**.
- Added an interactive street map directly inside the **Drains** tab.
- The map shows four broad district reference markers: North / Belconnen, East / Majura, Central / Inner Canberra and South / Tuggeranong.
- Markers are deliberately general area references only; no underground alignments, entry points, manholes or access routes are shown.
- Added safety text to the map and marker popups. Map tiles require an internet connection.
- Bumped the service-worker cache from v43 to v44 so installed PWA users fetch the new map view.

## Current release: v3.1.2 — 9 December 2026

**Status:** Prepared to publish after website and signed APK workflows pass. Physical Android-device testing is still required.

- **Version metadata:** versionCode **434**, versionName **3.1.2**.
- Moved the underground stormwater schematic directly below the category tabs so it is immediately visible when **Drains** is selected.
- Added an explicit hidden-state toggle and deferred scroll until the view is displayed.
- Bumped the service-worker cache from v42 to v43 so installed PWA users receive the corrected page rather than a stale cached copy.
- Retained the four broad district panels and prominent danger warning; no underground access points or routes are shown.

## Next release: v3.1 — 9 December 2026

- Selecting **Drains** opens a dedicated underground stormwater overview screen.
- Added a dark, schematic district index for North/Belconnen, East/Majura, Central/Inner Canberra and South/Tuggeranong.
- The graphic is clearly labelled schematic and not to scale; it does not claim to show actual pipe alignments, connections, depths or access points.
- Added prominent stormwater danger warnings and guidance to remain on public ground.
- The existing drain research list remains available below the overview. The normal Canberra map returns when another tab is selected.
- Version metadata: versionCode **432**, versionName **3.1**.


## Current release: v3.1.1 — 9 December 2026

**Status:** Prepared to publish after automated website and signed-APK workflows pass. Physical Android-device testing is still required.

- **Version metadata:** versionCode **433**, versionName **3.1.1**.
- Fixed the Drains tab so selecting it scrolls the underground stormwater overview into view instead of leaving it above the current screen position.
- Made tab selection resilient when triggered from alternate navigation controls.
- Kept the overview schematic-only: broad districts, no pipe alignments, access points, entrances or underground routes.
- Retained the prominent warning not to enter stormwater drains.

## Upcoming release: v3.1 — 9 December 2026

- Added a dedicated **Abandoned Places** tab with its own map filter.
- Categorised the existing Yarralumla Brickworks, former Mugga Lane Zoo and brickworks cottages records in the abandoned-site tab.
- Added one broad Majura-area historical ammunition-bunker research marker for the three bunker entries in the supplied KML. Individual bunker positions, entrances and access details are deliberately omitted.
- The existing Belconnen mine-adit lead remains general-area only. The old sewage-works entry was not imported because the KML says the site is now a lake.
- Unverified sites remain research leads; no access or safety claim is made.



## Current release: v3.0.1 — 9 December 2026

**Status:** Drain map update prepared for automated build and deployment. Physical Android/device testing has not been performed.

- **Version metadata:** versionCode **431**, versionName **3.0.1**.
- **APK URL:** https://github.com/dominichuddleston4-sys/CBR_URBEX/releases/latest/download/app-release.apk

### Included in v3.0.1

- Drains tab now shows map markers for all 34 Canberra/ACT drain research entries.
- Markers use broad suburb/area reference points only because verified drain coordinates are not available in the public dataset.
- Drain markers are grouped by area; tapping a group shows the names included in that area.
- Selecting Drains automatically fits the map to the drain research areas.
- All Leads and other tabs retain their normal map filtering.
- No underground access points, routes, or exact drain alignments are shown.

### Testing

Automated workflow checks are required before publication. Physical installation and runtime behaviour still require user testing on an Android device.

---

## Previous release: v3.0 — 9 December 2026

- Added a Drains tab for drain research leads.
- Added a Possible Spots tab for future research candidates.
- Added category-based map filtering for Drains.
- Existing drain records remained research leads without verified coordinates.

This is the running release record for the Canberra Explorer Android app and PWA in the [CBR_URBEX GitHub repository](https://github.com/dominichuddleston4-sys/CBR_URBEX).
