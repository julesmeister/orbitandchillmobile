# Play Console Form Answers

> Copy-paste ready answers for every form field in Google Play Console.
> Open https://play.google.com/console and start a new app.

---

## 1. App Creation

| Field | Answer |
|-------|--------|
| App name | Orbit and Chill |
| Default language | English (United States) |
| App or Game | App |
| Free or Paid | Free |
| Contact email | orbitandchill@gmail.com |
| Developer Program Policies | ✓ Acknowledge |
| US export laws | ✓ Acknowledge |
| Play App Signing Terms | ✓ Accept |

---

## 2. Store Listing → App Details

| Field | Answer |
|-------|--------|
| App name | Orbit and Chill |
| Short description (80 char max) | Your cosmic companion — natal charts, moon magic, synastry, planetary hours, and Bazi. |
| Full description (4000 char max) | See `PLAY_STORE_CHECKLIST.md` §1 → "Full Description (Draft)" |

---

## 3. Store Listing → Graphic Assets

Upload to `docs/playstore-assets/` first, then to Play Console:

| Asset | File to upload |
|-------|---------------|
| App icon (512×512 PNG) | `ic_launcher-512.png` (need to export) |
| Feature graphic (1024×500) | TODO — create |
| Phone screenshots | TODO — capture |

---

## 4. Store Listing → Categorization

| Field | Answer |
|-------|--------|
| Category | Lifestyle |
| Tags | astrology, horoscope, natal chart, moon phases, compatibility, bazi, four pillars, lunar calendar, planets, birth chart |

---

## 5. Store Listing → Contact Details

| Field | Answer |
|-------|--------|
| Email | orbitandchill@gmail.com |
| Website | https://orbitandchill.com |
| Phone | (leave blank) |

---

## 6. Store Listing → Privacy Policy

| Field | Answer |
|-------|--------|
| Privacy policy URL | https://orbitandchill.com/privacy |

---

## 7. Main Store Listing → App Access

| Field | Answer |
|-------|--------|
| Is your app restricted to specific users? | No |
| Does your app require login? | No (login is optional, for cloud sync only) |
| Do you provide instructions for testers? | N/A |

---

## 8. Content Rating (IARC Questionnaire)

| Question | Answer |
|----------|--------|
| Violence | No |
| Sexual content | No |
| Drugs/Alcohol | No |
| Horror/Fear | No |
| Gambling | No |
| User-generated content | No |
| User interaction (chat/messaging) | No |
| Shares user info with third parties | Yes |
| In-app purchases | Yes |
| Unrestricted internet access | Yes |

**Expected rating**: Everyone

---

## 9. Target Audience

| Field | Answer |
|-------|--------|
| Target age groups | 18+ |
| App appeals to children | No |

---

## 10. Ads

| Field | Answer |
|-------|--------|
| Contains ads | Yes |
| Ad SDK | Google AdMob |

---

## 11. Data Safety Form

### Data collection and sharing

| Data type | Collected | Shared | Purpose |
|-----------|-----------|--------|---------|
| Location (approximate) | Yes | No | App functionality (astrocartography) |
| Location (precise) | Yes | No | App functionality (astrocartography) |
| Personal info — Name | Yes | No | Account management |
| Personal info — Email | Yes | No | Account management |
| Personal info — User IDs | Yes | No | Account management, cloud sync |
| Files and docs | Yes | No | App functionality (PDF export, JSON import/export) |
| Device or other IDs (AAID) | Yes | Yes | Advertising |
| App activity | No | — | — |
| Web browsing | No | — | — |
| In-app search | No | — | — |
| Crash logs | Yes | Yes | App functionality |
| Diagnostics | Yes | Yes | App functionality |
| Photos and videos | No | — | — |
| Audio files | No | — | — |
| Calendar | No | — | — |
| Contacts | No | — | — |
| Health and fitness | No | — | — |
| Financial info | No | — | — |
| Messages | No | — | — |
| Game content | No | — | — |
| Voice or sound recordings | No | — | — |

### Data handling

| Question | Answer |
|----------|--------|
| Is all of the user data collected by your app encrypted in transit? | Yes |
| Do you provide a way for users to request that their data is deleted? | Yes |

### Data sharing

| Third party | Data shared | Purpose |
|-------------|-------------|---------|
| Google (AdMob) | Device or other IDs (AAID) | Advertising |
| Google (Play Billing) | Transaction data | In-app purchases |

### Data retention

- Birth profile data: retained until user deletes profile or uninstalls app
- Account data: retained until user deletes account
- Cloud-synced data (premium): retained until user deletes account

---

## 12. App Signing (first upload)

| Field | Answer |
|-------|--------|
| Use Google Play App Signing? | **Yes** (recommended) — Google generates and manages the app signing key |
| Upload key | Upload the AAB signed with your local keystore (`app/release-keystore.jks`); Play will verify it matches |

---

## 13. Pricing & Distribution

| Field | Answer |
|-------|--------|
| Free | Yes |
| Countries | All available |
| Contains ads | Yes |
| In-app purchases | Yes (subscriptions) |

---

## 14. App Content → Ads

| Field | Answer |
|-------|--------|
| Contains ads | Yes |

---

## 15. App Content → COVID-19 apps

| Field | Answer |
|-------|--------|
| COVID-19 contact tracing or status app? | No |

---

## 16. App Content → Data safety

Already covered in §11.

---

## 17. App Content → Government apps

| Field | Answer |
|-------|--------|
| Government app? | No |

---

## 18. App Content → Health apps

| Field | Answer |
|-------|--------|
| Health app? | No |

---

## 19. App Content → Location data

| Question | Answer |
|----------|--------|
| Does the app collect location data? | Yes |
| Is location data required or optional? | Optional (user can deny) |
| Is location data shared with third parties? | No |
| Purpose? | App functionality (astrocartography) |

---

## 20. Financial features

| Field | Answer |
|-------|--------|
| Does the app allow users to purchase real-world goods/services? | No (only digital subscriptions) |
| In-app subscriptions? | Yes (premium tier) |

---

## 21. Release → Production

| Field | Answer |
|-------|--------|
| Release type | Production |
| Version code | 1 |
| Version name | 1.0 |
| App bundle | Upload `app/build/outputs/bundle/release/app-release.aab` |
| Release notes | Initial release — natal charts, moon magic, synastry, planetary hours, Bazi, and home screen widgets. |

---

## 22. Review summary (for Google's review team)

```
Orbit and Chill is an astrology and metaphysics app combining Western
astrology with Bazi (Four Pillars of Destiny). Core features include:
- Natal chart generation with 15 celestial bodies
- Lunar tracking with phase calendar and void-of-course detection
- Synastry and compatibility analysis
- Planetary hours and electional astrology
- Home screen widgets (4 sizes)
- Bazi (Four Pillars) and Qi Men Dun Jia modules

The app uses Google Sign-In for optional account creation, AdMob for
ads, and Google Play Billing for premium subscriptions. Birth profile
data is stored locally by default; cloud sync is an optional premium
feature. The app does not contain user-generated content, chat, or
social features. No location data is shared with third parties.

For testing, any birth date/time/location will generate a chart. No
login is required to test the core features. To test premium features
and cloud sync, sign in with any Google account — the server will
create a free-tier account by default.
```

---

## Quick Reference

- **App name**: Orbit and Chill
- **Package**: com.julesmeister.orbitandchill
- **Privacy Policy**: https://orbitandchill.com/privacy
- **Contact**: orbitandchill@gmail.com
- **Website**: https://orbitandchill.com
- **AdMob App ID**: ca-app-pub-7195157301940433~7540302020
- **Target audience**: 18+
- **Category**: Lifestyle
