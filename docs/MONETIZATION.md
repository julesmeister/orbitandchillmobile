# Monetization & Ad System

This document outlines the monetization strategy, ad implementation, and subscription logic for Orbit & Chill Mobile.

## 1. Ad Strategy (Google AdMob)

The app uses Google AdMob for showing ads. 

### Ad Types
- **Banner Ads**: Small ads displayed at the bottom of the Persons, Moon, and Chart screens.
- **Interstitial Ads**: Full-screen ads shown during major transitions (e.g., when generating a new chart).
- **Rewarded Ads**: (Planned) Ads that users can watch to gain 24-hour premium access.

### Ad Control Logic
Ads are controlled by the `AdManager` service. 
Ads are **HIDDEN** if:
1. The user has an active **Premium Subscription**.
2. The admin has toggled "Hide Ads" in **Admin Panel > Global Settings**.
3. The app is in a critical calculation phase where ads might interfere with performance.

### Implementation Details
- **Service**: `com.julesmeister.orbitandchill.service.monetization.AdManager`
- **UI Components**: `com.julesmeister.orbitandchill.ui.components.BannerAdView`
- **Local Cache**: `com.julesmeister.orbitandchill.util.UserPreferences`
- **Remote Persistence**: `com.julesmeister.orbitandchill.data.turso.AppConfigRepositoryTurso` (Turso `app_config` table)
- **Admin Screens**:
  - `PremiumManagementScreen.kt` — grant/revoke user premium
  - `SubscriptionPricingScreen.kt` — list and manage region-based pricing tiers (Turso-backed)
  - `RegionPricingFormDialog.kt` — add/edit a single region tier (region name, base/extra price, currency, default flag)
  - `AdminAdSettingsDialog.kt` — toggle ad types and test mode (Turso-backed)
  - `AdminGlobalSettingsDialog.kt` — toggle Hide Ads, export visibility globally (Turso-backed)

---

## 2. Subscription & Premium Features

Premium status is managed via local preferences and verified against the Turso remote database (when connected).

### Premium Benefits
- No advertisements.
- Cloud synchronization of all persons and charts.
- PDF and Image export for charts and career reports.
- Unlimited person profiles.

### Pricing Logic (Region-Based)
Pricing is calculated per-region (continent or country) based on the number of persons:
- Each region has its own **Base Price** (includes 1 person) and **Additional Person Price**.
- Each region has its own **Currency** (ISO 4217 code).
- One tier is marked as **Default** and used when the user's region does not match any specific tier.

The app detects the user's region from the device locale (`Locale.getDefault().country`), falling back to the continent or the default tier.

Admins configure tiers via **Settings > Admin Panel > Subscription Pricing**.

Example configuration:
| Region | Base | Extra | Currency |
|--------|------|-------|----------|
| Global Default | 100 | 50 | PHP |
| United States | 2 | 1 | USD |
| Europe | 2 | 1 | EUR |
| Asia | 90 | 45 | PHP |

### Persistence
All settings are persisted remotely in the Turso `app_config` table and cached locally in `UserPreferences`:

| Setting | Turso Key | Type |
|---------|-----------|------|
| Region pricing tiers | `pricing_json` | JSON array of `RegionPricing` |
| Hide Ads globally | `hide_ads` | Boolean |
| Hide Export Chart PDF | `hide_export_pdf` | Boolean |
| Hide Export Career PDF | `hide_export_career_pdf` | Boolean |
| Hide Export Career Image | `hide_export_career_image` | Boolean |
| Banner Ads enabled | `ad_banner_enabled` | Boolean |
| Interstitial Ads enabled | `ad_interstitial_enabled` | Boolean |
| Reward Ads enabled | `ad_reward_enabled` | Boolean |
| Ad Frequency | `ad_frequency_minutes` | Integer |
| Test Mode | `ad_test_mode` | Boolean |

**Write path**: Admin screens → `AppConfigViewModel` → `AppConfigRepositoryTurso` (Turso) + `UserPreferences` (SharedPreferences cache).  
**Read path**: All components read from `UserPreferences` (local cache). Turso is the source of truth across devices.

### Admin Controls
- **Premium Management**: Grant or revoke premium access for individual users.
- **Subscription Pricing**: Add/edit/delete region-based pricing tiers (continent, country, or custom), with live previews.
- **Ad Settings**: Toggle banner, interstitial, and rewarded ads, plus test mode.
- **Global Settings**: Toggle Hide Ads, export visibility (chart PDF, career PDF, career image) globally.

### Region Detection
`detectUserRegion()` in `RegionPricing.kt` uses `Locale.getDefault().country` and a `COUNTRY_TO_CONTINENT` map to resolve the user's continent. If no specific region tier matches, the **default** tier is used.

---

## 3. Administrative Controls

Admins access controls via **Settings > Admin Panel**:

### Ad Settings
- Toggle specific ad types (Banner/Interstitial/Reward).
- Set Ad Frequency (default is 15 minutes).
- Toggle **Test Mode** (uses AdMob test unit IDs instead of production IDs).

### Global Settings
- **Hide Ads**: Globally remove all ads for every device.
- **Hide Export Chart PDF**: Remove chart PDF export from menus.
- **Hide Export Career PDF**: Remove career PDF export from menus.
- **Hide Export Career Image**: Remove career image export from menus.

These settings used to be per-device user toggles in the user-facing Preferences section. They were moved to the admin panel and persisted in Turso so changes affect all devices.

### Architecture

```
Admin Screen (writes)
    │
    ├──▶ AppConfigViewModel
    │       │
    │       ├──▶ AppConfigRepositoryTurso (Turso app_config table) ──▶ all devices
    │       │
    │       └──▶ UserPreferences (SharedPreferences cache) ──▶ current device reads
    │
    └──▶ AdManager / Components (reads from SharedPreferences)
```

When an admin saves a setting:
1. Turso is updated (source of truth)
2. SharedPreferences is updated immediately (local cache)
3. Other devices pick up the Turso value when the admin next opens any admin screen (triggers a load-from-Turso sync to SharedPreferences)

> [!IMPORTANT]
> **Production Ad Units**: Currently, the production Ad Unit IDs in `AdManager.kt` are placeholders (`xxxxxxxxxxxxxxxx/yyyyyyyyyy`). These MUST be replaced with real IDs from the AdMob console before publishing to the Play Store.
