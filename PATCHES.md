# Patches

> Generated from `patches-list.json` — **v1.5.0-dev.2** (`dev`) · **16 patches** across **5 apps** · back to [README](README.md)

---

## Battery Guru (com.paget96.batteryguru)

**Supported versions:** `2.5.1.2`

| Patch | Details |
|---|---|
| **Enable premium** | Unlocks premium features and disables ads. |

---

## Fing (com.overlook.android.fing)

**Supported versions:** `12.13.6`

| Patch | Details |
|---|---|
| **Disable telemetry** | Disables analytics, Crashlytics collection and user profiling. |
| **Enable premium** | Unlocks premium tools and removes the scan limit. |

---

## Madrid Transit Planner & Times (com.oktransportemadrid)

**Supported versions:** `1.51`

| Patch | Details |
|---|---|
| **Disable ad consent** | Skips the Google UMP consent wall: reports consent as not required (canRequestAds=true, privacy options NOT_REQUIRED) so the app goes straight to the web UI. The separate web Funding Choices CMP is not affected. |
| **Disable ads** | Blocks banner, interstitial and app-open ad requests and rendering. Premium is server-verified in Firestore and is not touched; it only removes ads. The app's web layer may still show its own promos. |
| **KnownnPatches backup** | Adds a KnownnPatches section to settings to export and import favourites and recents as a JSON file. |
| **Reduce telemetry** | Stops the ad SDK's native telemetry upload (GMA / DataTransport CCT POST) and nulls the install-referrer payload. Analytics running inside the remote web page (PostHog, GA4, Sentry) are out of scope and cannot be stopped from DEX. |

---

## Smart Launcher (ginlemon.flowerfree)

**Supported versions:** `6.6 build 030`

| Patch | Details |
|---|---|
| **Disable signature check** | Spoofs the certificate hash and disables the anti-tamper System.exit kill switch. |
| **Disable telemetry** | Disables analytics and Crashlytics collection. |
| **Enable premium** | Unlocks premium features. |
| **Hide promotions** | Removes promotion rows, screens and promo push handling. |
| **Remove privacy gate** | Removes the first-run privacy/terms gate and enables the continue action. |

---

## YouCut (com.camerasideas.trimmer)

**Supported versions:** `1.730.1226`

| Patch | Details |
|---|---|
| **Bypass native signature check** | Disables the anti-tamper gate inside libisvideoengine.so that kills the app when the APK is re-signed. |
| **Disable ad consent prompt** | Skips the Google UMP consent wall: reports consent as already obtained and makes the form unavailable. |
| **Disable telemetry** | Disables in-app analytics and Crashlytics collection. Remote Config, FCM, Installations and App Check keep working. |
| **Enable pro** | Unlocks pro features, removes ads and the export watermark, and hides the Enhance and AI Trim entries that cannot work without the cloud backend. |

---
