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
2. The user is an **Admin** and has toggled "Hide Ads" in Settings.
3. The app is in a critical calculation phase where ads might interfere with performance.

### Implementation Details
- **Service**: `com.julesmeister.orbitandchill.service.monetization.AdManager`
- **UI Components**: `com.julesmeister.orbitandchill.ui.components.BannerAdView`
- **Preferences**: `com.julesmeister.orbitandchill.util.UserPreferences` (via `hide_ads` key)
- **Admin Screens**:
  - `PremiumManagementScreen.kt` — grant/revoke user premium
  - `SubscriptionPricingScreen.kt` — list and manage region-based pricing tiers
  - `RegionPricingFormDialog.kt` — add/edit a single region tier (region name, base/extra price, currency, default flag)
  - `AdminAdSettingsDialog.kt` — toggle ad types and test mode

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
Subscription status is stored in `UserPreferences`:
- `subscription_active`: Boolean
- `subscription_expiry`: Long (Unix timestamp)
- `person_count`: Int
- `region_pricing_json`: JSON array of [RegionPricing] objects

### Admin Controls
- **Premium Management**: Grant or revoke premium access for individual users.
- **Subscription Pricing**: Add/edit/delete region-based pricing tiers (continent, country, or custom), with live previews.
- **Ad Settings**: Toggle banner, interstitial, and rewarded ads, plus test mode.

### Region Detection
`detectUserRegion()` in `RegionPricing.kt` uses `Locale.getDefault().country` and a `COUNTRY_TO_CONTINENT` map to resolve the user's continent. If no specific region tier matches, the **default** tier is used.

---

## 3. Administrative Ad Controls

Admins have access to a special "Ad Settings" panel in the Settings screen to:
- Toggle specific ad types (Banner/Interstitial/Reward).
- Set Ad Frequency (default is 15 minutes).
- Toggle **Test Mode** (uses AdMob test unit IDs instead of production IDs).

> [!IMPORTANT]
> **Production Ad Units**: Currently, the production Ad Unit IDs in `AdManager.kt` are placeholders (`xxxxxxxxxxxxxxxx/yyyyyyyyyy`). These MUST be replaced with real IDs from the AdMob console before publishing to the Play Store.
