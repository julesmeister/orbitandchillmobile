# Google Play Store Submission Checklist

> **Last Updated**: June 4, 2026
> **Status**: Preparing for Submission

---

## 1. Store Listing

### App Details

| Field | Value | Status |
|-------|-------|--------|
| **App Name** | Orbit and Chill | DONE |
| **Package Name** | `com.julesmeister.orbitandchill` | DONE |
| **Default Language** | English (United States) | DONE |
| **App Category** | Lifestyle | TODO: Confirm in Play Console |
| **Tags** | astrology, natal chart, horoscope, moon phases, synastry, bazi | TODO: Add in Play Console |
| **Free or Paid** | Free (with ads + premium subscription) | TODO: Set in Play Console |

### Text Content

| Field | Max Chars | Content | Status |
|-------|-----------|---------|--------|
| **Short Description** | 80 | Your cosmic companion — natal charts, moon magic, synastry, planetary hours, and Bazi. All in one app. | DONE |
| **Full Description** | 4000 | See below | DONE |
| **Contact Email** | — | orbitandchill@gmail.com | DONE |
| **Website** | — | https://orbitandchill.com | DONE |
| **Privacy Policy URL** | — | https://orbitandchill.com/privacy | DONE |

#### Full Description (Draft)

```
Orbit & Chill is your ultimate cosmic companion — a professional-grade astrology app that combines Western Astrology with Bazi (Four Pillars of Destiny) for deep insights into personality, timing, and relationships.

NATAL CHARTS
- Beautiful, interactive SVG natal charts with 15 celestial bodies
- 12 Placidus houses with accurate Ascendant and Midheaven calculations
- 726+ interpretations: aspects, planet-in-sign, planet-in-house, dignities, retrogrades
- Real-time transit overlays with bi-wheel charts
- PDF export for charts and reports

MOON MAGIC
- Live lunar transit tracking with sign, degree, and movement
- Moon phase display with 30-day lunar calendar
- Void-of-Course detection with advance warnings
- Magical correspondences: spells, herbs, and crystals per zodiac sign

SYNASTRY & COMPATIBILITY
- Dual-system analysis: Western Synastry + Bazi Compatibility
- Inter-chart aspect grid with compatibility scoring
- Composite chart analysis with red flags identification
- Overall compatibility summary

PLANETARY HOURS & ELECTIONAL ASTROLOGY
- Current planetary hour with countdown timer
- Home screen widgets in 4 sizes for quick access
- Electional astrology: find auspicious timing for events

BAZI (FOUR PILLARS OF DESTINY)
- Four Pillars display with Day Master analysis
- Hidden Stems with interpretations
- Luck Pillar calculations

QI MEN DUN JIA
- Nine Palaces grid visualization
- Palace interpretations and timing calculations

CLOUD SYNC & ACCOUNT
- Google Sign-In for secure account access
- Cloud sync across devices (premium feature)
- Offline-first architecture

Designed for both beginners and experienced practitioners. Your life, written in the stars.
```

### Graphic Assets

| Asset | Required Size | Status |
|-------|---------------|--------|
| **App Icon (High-Res)** | 512 x 512 px PNG (32-bit, alpha) | TODO: Export from design |
| **Feature Graphic** | 1024 x 500 px PNG (24-bit, no alpha) | TODO: Create |
| **Phone Screenshots** | Min 2 (up to 8), 16:9 or 9:16 | TODO: Capture |
| **7-inch Tablet Screenshots** | Min 0 (up to 8) | TODO: Capture (recommended) |
| **10-inch Tablet Screenshots** | Min 0 (up to 8) | TODO: Capture (recommended) |

**Recommended Screenshots to Capture:**
1. Natal chart with planet dialog open
2. Transit bi-wheel chart
3. Moon screen with lunar calendar
4. Synastry compatibility results
5. Planetary hours widget on home screen
6. Persons list with cloud sync indicator
7. Bazi four pillars display
8. Settings / account screen

---

## 2. Privacy & Data Safety

### Privacy Policy

| Item | Value | Status |
|------|-------|--------|
| **Privacy Policy URL** | https://orbitandchill.com/privacy | DONE |
| **Terms of Service URL** | https://orbitandchill.com/terms | DONE |
| **Contact Email** | orbitandchill@gmail.com | DONE |
| **Last Updated** | December 6, 2024 | DONE |

### Data Safety Form

#### Data Collection Declarations

| Data Type | Collected | Shared | Purpose |
|-----------|-----------|--------|---------|
| **Location (Approximate)** | Yes | No | Astrocartography current location feature |
| **Location (Precise)** | Yes | No | Astrocartography current location feature |
| **Personal Info (Name)** | Yes | No | User account (Google Sign-In) |
| **Personal Info (Email)** | Yes | No | User account (Google Sign-In) |
| **Personal Info (User IDs)** | Yes | No | Account identification and cloud sync |
| **Photos & Videos** | No | No | — |
| **Files & Docs** | Yes | No | PDF export, JSON import/export (local only) |
| **Device/Other IDs (AAID)** | Yes | Yes | AdMob advertising (shared with Google) |
| **App Activity** | No | No | — |
| **Crash Logs** | Yes | Yes | Google Play automatic crash reporting |
| **Diagnostics** | Yes | Yes | Google Play automatic diagnostics |

#### Data Handling

| Question | Answer |
|----------|--------|
| Is data encrypted in transit? | Yes (HTTPS/TLS for all API calls) |
| Can users request data deletion? | Yes (delete account via Settings, or contact support) |
| Is data shared with third parties? | Yes — Google AdMob (AAID for ads), Google Play Billing (transactions) |

#### Third-Party SDKs to Declare

| SDK | Data Collected | Purpose |
|-----|---------------|---------|
| Google AdMob | AAID, device info, ad interactions | Advertising |
| Google Play Billing | Transaction data | In-app purchases |
| Google Play Services Auth | Google account info (via Google) | Authentication |
| Google Play Services Location | Device location | Astrocartography |
| Google Places | Location search queries | Birth place autocomplete |

---

## 3. Content Rating (IARC)

| Question | Answer |
|----------|--------|
| Does the app contain violence? | No |
| Does the app contain sexual content? | No |
| Does the app contain drug/alcohol references? | No |
| Does the app contain horror/fear content? | No |
| Does the app contain gambling? | No |
| Does the app contain user-generated content? | No |
| Does the app allow user interaction (chat)? | No |
| Does the app share user info with third parties? | Yes (AdMob) |
| Does the app allow in-app purchases? | Yes (subscriptions) |
| Does the app contain unrestricted internet access? | Yes |

**Expected Rating**: Everyone (PEGI 3 / ESRB E)

---

## 4. Target Audience & Content

| Question | Answer |
|----------|--------|
| Target age groups | 18+ (not designed for children) |
| Does the app appeal to children? | No |
| Contains ads? | Yes (AdMob) |

---

## 5. Ads Declaration

| Question | Answer |
|----------|--------|
| Does the app contain ads? | Yes |
| Ad SDK | Google AdMob |
| AdMob App ID | `ca-app-pub-7195157301940433~7540302020` |
| Ad types | Banner, Interstitial, Rewarded |

---

## 6. App Signing & Release Build

| Item | Value | Status |
|------|-------|--------|
| **Signing Config** | `signingConfigs.release` in build.gradle.kts | DONE |
| **Keystore** | `app/release-keystore.jks` (RSA 2048, 27yr validity) | DONE |
| **Key Alias** | `orbitandchill` | DONE |
| **Play App Signing** | Opt-in during first upload (Google manages app signing key) | TODO: In Play Console |
| **versionCode** | 1 | DONE |
| **versionName** | 1.0 | DONE |
| **targetSdk** | 36 | DONE |
| **minSdk** | 29 | DONE |
| **Build Command** | `gradlew.bat bundleRelease` | DONE |
| **Output** | `app/build/outputs/bundle/release/app-release.aab` | DONE |

---

## 7. Permissions Summary

| Permission | Justification |
|------------|---------------|
| `INTERNET` | API calls, AdMob, cloud sync |
| `ACCESS_NETWORK_STATE` | Check connectivity before sync |
| `ACCESS_FINE_LOCATION` | Astrocartography current location |
| `ACCESS_COARSE_LOCATION` | Astrocartography approximate location |
| `SET_ALARM` | Planetary hours alarm |
| `RECEIVE_BOOT_COMPLETED` | Widget auto-start on device boot |
| `SCHEDULE_EXACT_ALARM` | Widget exact alarm scheduling |
| `USE_EXACT_ALARM` | Widget exact alarm execution |
| `READ_EXTERNAL_STORAGE` (maxSdk=32) | Legacy JSON import |
| `WRITE_EXTERNAL_STORAGE` (maxSdk=32) | Legacy PDF/JSON export |

---

## 8. CRITICAL — Must Fix Before Submission

### Placeholder Ad Unit IDs

The interstitial and rewarded ad unit IDs in `AdManager.kt` are **placeholders** and MUST be replaced with real IDs from the AdMob console:

| Ad Type | Current Value | Action Needed |
|---------|---------------|---------------|
| **Banner** | `ca-app-pub-7195157301940433/9119987324` | Verify this is real |
| **Interstitial** | `ca-app-pub-7195157301940433/YYYYYYYYYY` | REPLACE with real ID |
| **Rewarded** | `ca-app-pub-7195157301940433/ZZZZZZZZZZ` | REPLACE with real ID |

### Privacy Policy Contact Email

The privacy policy in `docs/PRIVACY_POLICY.md` uses a placeholder email:
- Current: `privacy@orbitandchill.example.com`
- Should be: `orbitandchill@gmail.com` or `privacy@orbitandchill.com`

### Settings Privacy Policy Link

The Privacy Policy row in `SettingsSections.kt` has an empty `onClick` handler (`{}`). It should open `https://orbitandchill.com/privacy` in a browser.

---

## 9. Play Console Steps (Manual)

- [ ] Create app in Play Console
- [ ] Fill in store listing (name, descriptions, category, tags)
- [ ] Upload graphic assets (icon, feature graphic, screenshots)
- [ ] Complete Data Safety form
- [ ] Complete Content Rating questionnaire (IARC)
- [ ] Set target audience (18+)
- [ ] Declare ads
- [ ] Set pricing & distribution (Free, all countries)
- [ ] Upload AAB to internal testing track first
- [ ] Test on at least 1 device
- [ ] Promote to production track
- [ ] Submit for review

---

## 10. Post-Launch

- [ ] Monitor crash reports in Play Console
- [ ] Respond to user reviews
- [ ] Track AdMob revenue
- [ ] Monitor Turso cloud sync health
- [ ] Plan v1.1 features (interpretation completion, solar returns, composite charts)
