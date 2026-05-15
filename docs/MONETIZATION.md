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

---

## 2. Subscription & Premium Features

Premium status is managed via local preferences and verified against the Turso remote database (when connected).

### Premium Benefits
- No advertisements.
- Cloud synchronization of all persons and charts.
- PDF and Image export for charts and career reports.
- Unlimited person profiles.

### Pricing Logic
Pricing is calculated based on the number of persons the user wants to manage:
- **Base Price**: 100 PHP (includes 1 person).
- **Additional Persons**: +50 PHP per person.

Example:
- 1 Person = 100 PHP
- 5 Persons = 100 + (4 * 50) = 300 PHP

### Persistence
Subscription status is stored in `UserPreferences`:
- `subscription_active`: Boolean
- `subscription_expiry`: Long (Unix timestamp)
- `person_count`: Int

---

## 3. Administrative Ad Controls

Admins have access to a special "Ad Settings" panel in the Settings screen to:
- Toggle specific ad types (Banner/Interstitial/Reward).
- Set Ad Frequency (default is 15 minutes).
- Toggle **Test Mode** (uses AdMob test unit IDs instead of production IDs).

> [!IMPORTANT]
> **Production Ad Units**: Currently, the production Ad Unit IDs in `AdManager.kt` are placeholders (`xxxxxxxxxxxxxxxx/yyyyyyyyyy`). These MUST be replaced with real IDs from the AdMob console before publishing to the Play Store.
