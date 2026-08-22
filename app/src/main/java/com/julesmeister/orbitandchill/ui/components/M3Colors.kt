package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

// ── Orbit-themed M3 Color Palette ──────────────────────────────────────────────
//
// Shared color constants used across all M3 component files:
//   - M3CardComponents.kt       (OrbitListCard, OrbitDashboardCard)
//   - M3ListRowComponents.kt    (OrbitListRow, OrbitListRowInitial, OrbitListDivider)
//   - M3BadgeSelectorComponents.kt (badges, segmented selector, section label)
//   - M3Colors.kt               (this file)
//   - M3ButtonComponents.kt     (OrbitInfoButton, OrbitTonalActionButton, OrbitIconBox)
//   - M3GradientComponents.kt   (GradientBox, GradientBoxSmall, GradientCard, GradientHeaderCard)
//   - M3SwitchComponents.kt     (OrbitSwitch)

val OrbitOnSurface = Color(0xFF1E293B)
val OrbitOnSurfaceVariant = Color(0xFF64748B)
val OrbitOutline = Color(0xFFE2E8F0)
val OrbitSelectorBg = Color(0xFFE8EDF2)
val OrbitSurfaceBg = Color(0xFFF1F5F9)
val OrbitPrimary = Color(0xFF6366F1)
val OrbitPrimaryContainer = Color(0xFFE0E7FF)
val OrbitCardBg = Color(0xFF5C6BC0).copy(alpha = 0.12f)

val OrbitCardGradientColors = listOf(Color(0xFF5C6BC0).copy(alpha = 0.08f), Color(0xFF5C6BC0).copy(alpha = 0.12f))

val OrbitCardGradientVertical = listOf(
    Color(0xFF6366F1).copy(alpha = 0.06f),
    Color(0xFF5C6BC0).copy(alpha = 0.10f),
    Color(0xFF5C6BC0).copy(alpha = 0.05f)
)

val OrbitCardBorder = Color(0xFF6366F1).copy(alpha = 0.10f)
val OrbitSectionHighlight = Color(0xFF6366F1).copy(alpha = 0.18f)

// ── Dialog Palette ────────────────────────────────────────────────────────
// Dialogs use a cool near-white instead of the warm cream app surface
// (OrbitSurface #FFFBF5), which reads as yellow against dialog scrims.

val OrbitDialogSurface = Color(0xFFFCFCFF)
val OrbitDialogSurfaceElevated = Color(0xFFF6F6FE)
val OrbitDialogFieldBg = Color(0xFFF0F1FA)
val OrbitDialogHeaderBg = Color(0xFFEEF0FE)

// ── Tight Line Heights ─────────────────────────────────────────────────────────
// Use these for title/subtitle pairs in list rows so lines sit closer together
// than Compose defaults (~fontSize + 8sp) without touching.
// Formula: fontSize + 4sp.

val OrbitLineHeight11 = 15.sp   // for 11.sp text
val OrbitLineHeight12 = 16.sp   // for 12.sp text
val OrbitLineHeight13 = 17.sp   // for 13.sp text
val OrbitLineHeight15 = 19.sp   // for 15.sp text
val OrbitLineHeight16 = 20.sp   // for 16.sp text
val OrbitLineHeight18 = 22.sp   // for 18.sp text

/** Convenience: returns a tight lineHeight for the given fontSize (fontSize + 4 sp). */
fun orbitLineHeight(fontSize: TextUnit): TextUnit = (fontSize.value + 4).sp
