package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import java.time.Duration
import java.time.LocalDateTime
import kotlin.math.abs

/**
 * Save button for birth time navigator. Responsive sizing.
 */
@Composable
internal fun SaveButton(
    onSave: () -> Unit,
    isAtOriginal: Boolean,
    isCompact: Boolean = false
) {
    val buttonHeight = if (isCompact) 26.dp else 32.dp
    val hPad = if (isCompact) 10.dp else 16.dp
    val vPad = if (isCompact) 2.dp else 6.dp
    val textStyle = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium

    FilledTonalButton(
        onClick = onSave,
        enabled = !isAtOriginal,
        contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = BirthPurple,
            contentColor = Color.White
        ),
        modifier = Modifier.height(buttonHeight),
        shape = RoundedCornerShape(if (isCompact) 6.dp else 8.dp)
    ) {
        Text(text = "Save", style = textStyle, fontWeight = FontWeight.Bold)
    }
}

/**
 * Reset button for birth time navigator. Responsive sizing.
 */
@Composable
internal fun ResetButton(
    onReset: () -> Unit,
    isAtOriginal: Boolean,
    isCompact: Boolean = false
) {
    val buttonHeight = if (isCompact) 26.dp else 32.dp
    val hPad = if (isCompact) 10.dp else 16.dp
    val vPad = if (isCompact) 2.dp else 6.dp
    val textStyle = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium

    FilledTonalButton(
        onClick = onReset,
        enabled = !isAtOriginal,
        contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = OrbitWhite,
            contentColor = BirthPurple
        ),
        border = if (isAtOriginal) null else BorderStroke(1.dp, BirthPurple.copy(alpha = 0.45f)),
        modifier = Modifier.height(buttonHeight),
        shape = RoundedCornerShape(if (isCompact) 6.dp else 8.dp)
    ) {
        Text(text = "Reset", style = textStyle, fontWeight = FontWeight.Bold)
    }
}

/**
 * Format the offset between the current birth time and the original birth time
 * as a human-readable string (e.g., "+2h 30m", "-3d", "+1mo").
 */
internal fun formatBirthTimeOffset(current: LocalDateTime, original: LocalDateTime): String {
    val duration = Duration.between(original, current)
    val totalMinutes = abs(duration.toMinutes())
    val sign = if (duration.isNegative) "-" else "+"

    return when {
        totalMinutes == 0L -> "original"
        totalMinutes < 60 -> "${sign}${totalMinutes}m"
        totalMinutes < 1440 -> {
            val hours = totalMinutes / 60
            val mins = totalMinutes % 60
            if (mins > 0) "${sign}${hours}h ${mins}m" else "${sign}${hours}h"
        }
        totalMinutes < 43200 -> "${sign}${totalMinutes / 1440}d"
        totalMinutes < 525600 -> {
            val months = totalMinutes / 43200
            "${sign}${months}mo"
        }
        else -> {
            val years = totalMinutes / 525600
            "${sign}${years}y"
        }
    }
}
