# Export/Import Persons Guide

## Overview

You can now export and import your persons list to preserve your data before uninstalling the app or to share with other devices.

## How to Export Persons

1. Open the **Persons** tab
2. Tap the **⋮** (three dots) menu in the top-right corner
3. Select **Export Persons**
4. Your persons will be saved to `Downloads/orbit_and_chill_persons_YYYY-MM-DD_HH-MM-SS.json`
5. A toast message will confirm the export

**Example filename**: `orbit_and_chill_persons_2025-10-23_18-45-30.json`

## How to Import Persons

1. Open the **Persons** tab
2. Tap the **⋮** (three dots) menu in the top-right corner
3. Select **Import Persons**
4. A file picker will open - navigate to your exported JSON file
5. Select the file you want to import
6. A toast message will show how many persons were imported

**Note**:
- Duplicates are automatically skipped (based on name + birth date/time)
- Imported persons get new database IDs
- Cached chart data is preserved

## File Format

The export file is a JSON array of persons:

```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "name": "John Doe",
    "birthDateTime": "1990-08-22T23:00:00",
    "birthPlace": "Manila, Philippines",
    "latitude": 14.5995,
    "longitude": 120.9842,
    "timezone": "Asia/Manila",
    "cachedPlanets": "...",
    "cachedHouses": "...",
    "cachedAspects": "...",
    "cachedAscendant": 0.0,
    "cachedMidheaven": 270.0,
    "chartCalculatedAt": 1234567890,
    "selectedTransitDateTime": "2025-10-23T14:30:00",
    "selectedTransitTimeSpan": "ONE_DAY"
  }
]
```

## Before Uninstalling

**IMPORTANT**: Always export your persons before uninstalling:

```bash
# 1. Export persons in the app (Persons tab → ⋮ → Export Persons)
# 2. Verify file exists in Downloads
# 3. NOW you can safely uninstall:
adb uninstall com.julesmeister.orbitandchill
```

## After Reinstalling

1. Install the new APK
2. Open the app
3. Go to Persons tab → ⋮ → Import Persons
4. Your persons will be restored!

## Troubleshooting

### Export Failed
- Check storage permissions (should be granted automatically on Android 10+)
- Make sure you have space in Downloads folder

### Import Failed
- Make sure the export file exists in Downloads
- File must be named `orbit_and_chill_persons_*.json`
- File must be valid JSON

### No Export Files Found
- Check your Downloads folder for `orbit_and_chill_persons_*.json`
- Make sure you exported before trying to import

## Storage Permissions

- **Android 10+** (SDK 29+): No permissions needed, uses scoped storage
- **Android 9 and below**: READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions required

---

**Last Updated**: October 2025
