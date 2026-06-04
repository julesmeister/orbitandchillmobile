# Play Store Assets

Place graphic assets here before uploading to Play Console.

## Files in this folder

| File | Description | Action Needed |
|------|-------------|---------------|
| `ic_launcher_foreground-source.png` | Source foreground icon (xxxhdpi, 192×192) | Resize to 512×512 PNG for Play Store |
| `ic_launcher-512.webp` | Composed adaptive icon (WebP) | Convert to 512×512 PNG, 32-bit with alpha |

## Required Assets for Play Console

### 1. App Icon (High-Res)
- **Size**: 512 × 512 px
- **Format**: PNG (32-bit, with alpha channel)
- **Source**: Use `ic_launcher_foreground-source.png` and export at 512×512

### 2. Feature Graphic
- **Size**: 1024 × 500 px
- **Format**: PNG (24-bit, no alpha)
- **Status**: TODO — design in Canva/Figma

### 3. Phone Screenshots
- **Minimum**: 2
- **Maximum**: 8
- **Aspect ratio**: 16:9 or 9:16
- **Recommended captures**:
  1. Natal chart with planet dialog open
  2. Transit bi-wheel chart
  3. Moon screen with lunar calendar
  4. Synastry compatibility results
  5. Planetary hours widget on home screen
  6. Persons list with cloud sync indicator
  7. Bazi four pillars display
  8. Settings / account screen

### 4. Tablet Screenshots (optional but recommended)
- **7-inch**: 1024 × 600 or 1920 × 1200
- **10-inch**: 1920 × 1200 or 2560 × 1600

## How to export the 512×512 icon

1. Open `ic_launcher_foreground-source.png` in any image editor
2. Resize canvas to 512 × 512 px (center the foreground)
3. Export as PNG with transparency
4. Save as `ic_launcher-512.png` in this folder
