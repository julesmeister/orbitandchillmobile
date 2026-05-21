package com.julesmeister.orbitandchill.ui.components

import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

// ── M3 Switch ─────────────────────────────────────────────────────────────────

/**
 * Standard Orbit-themed Switch component.
 * Uses OrbitPrimary for the checked state and follows the M3 design system.
 *
 * Used primarily in Settings and toggle-based configuration screens.
 *
 * @param checked Whether the switch is on
 * @param onCheckedChange Callback when the switch state changes
 * @param modifier Modifier for the switch
 * @param enabled Whether the switch is interactive
 */
@Composable
fun OrbitSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedThumbColor = Color.White,
            checkedTrackColor = OrbitPrimary,
            checkedBorderColor = OrbitPrimary,
            uncheckedThumbColor = Color.White,
            uncheckedTrackColor = OrbitOutline.copy(alpha = 0.5f),
            uncheckedBorderColor = OrbitOutline,
        )
    )
}
