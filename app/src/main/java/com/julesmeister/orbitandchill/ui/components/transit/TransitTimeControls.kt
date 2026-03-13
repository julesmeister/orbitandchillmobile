package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDateTime

/**
 * Time span selector buttons for transit navigation.
 * Responsive: smaller on phone, larger on tablet.
 */
@Composable
internal fun TimeSpanButtons(
    selectedTimeSpan: TimeSpan,
    onTimeSpanChange: (TimeSpan) -> Unit,
    isCompact: Boolean
) {
    val buttonHeight = if (isCompact) 26.dp else 32.dp
    val hPad = if (isCompact) 6.dp else 12.dp
    val vPad = if (isCompact) 2.dp else 6.dp
    val textStyle = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium
    val cornerSize = if (isCompact) 6.dp else 8.dp

    TimeSpan.values().forEach { span ->
        FilledTonalButton(
            onClick = { onTimeSpanChange(span) },
            contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = if (selectedTimeSpan == span)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                contentColor = if (selectedTimeSpan == span)
                    MaterialTheme.colorScheme.onPrimary
                else
                    MaterialTheme.colorScheme.onPrimaryContainer
            ),
            modifier = Modifier.height(buttonHeight),
            shape = RoundedCornerShape(cornerSize)
        ) {
            Text(
                text = span.label,
                style = textStyle,
                fontWeight = if (selectedTimeSpan == span) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

/**
 * "Now" button to jump to current date/time.
 * Responsive: compact on phone.
 */
@Composable
internal fun NowButton(
    onDateTimeChange: (LocalDateTime) -> Unit,
    isCompact: Boolean = false
) {
    val buttonHeight = if (isCompact) 26.dp else 32.dp
    val hPad = if (isCompact) 10.dp else 16.dp
    val vPad = if (isCompact) 2.dp else 6.dp
    val textStyle = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium

    FilledTonalButton(
        onClick = { onDateTimeChange(LocalDateTime.now()) },
        contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
        modifier = Modifier.height(buttonHeight),
        shape = RoundedCornerShape(if (isCompact) 6.dp else 8.dp)
    ) {
        Text(
            text = "Now",
            style = textStyle,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Solar Return navigation buttons (Previous/Current/Next birthday).
 * Responsive: compact on phone.
 */
@Composable
internal fun SolarReturnButtons(
    birthDateTime: LocalDateTime,
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    isCompact: Boolean = false,
    fillWidth: Boolean = false,
    modifier: Modifier = Modifier
) {
    val closestBirthday = remember(selectedDateTime, birthDateTime) {
        getClosestBirthday(birthDateTime, selectedDateTime)
    }

    val buttonHeight = if (isCompact) 26.dp else 32.dp
    val hPad = if (isCompact) 6.dp else 8.dp
    val centerHPad = if (isCompact) 8.dp else 12.dp
    val vPad = if (isCompact) 2.dp else 6.dp
    val textStyle = if (isCompact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium
    val outerCorner = if (isCompact) 6.dp else 8.dp
    val innerCorner = if (isCompact) 3.dp else 4.dp

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Previous Birthday Button
        FilledTonalButton(
            onClick = { onDateTimeChange(closestBirthday.minusYears(1)) },
            contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(buttonHeight),
            shape = RoundedCornerShape(
                topStart = outerCorner, bottomStart = outerCorner,
                topEnd = innerCorner, bottomEnd = innerCorner
            )
        ) {
            Text(text = "◀", style = textStyle, fontWeight = FontWeight.Bold)
        }

        // Solar Return Button (center) - fills remaining width
        FilledTonalButton(
            onClick = { onDateTimeChange(closestBirthday) },
            contentPadding = PaddingValues(horizontal = centerHPad, vertical = vPad),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(buttonHeight).then(if (fillWidth) Modifier.weight(1f) else Modifier),
            shape = RoundedCornerShape(innerCorner)
        ) {
            Text(
                text = if (isCompact && !fillWidth) "SR" else "Solar Return",
                style = textStyle,
                fontWeight = FontWeight.Bold
            )
        }

        // Next Birthday Button
        FilledTonalButton(
            onClick = { onDateTimeChange(closestBirthday.plusYears(1)) },
            contentPadding = PaddingValues(horizontal = hPad, vertical = vPad),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(buttonHeight),
            shape = RoundedCornerShape(
                topStart = innerCorner, bottomStart = innerCorner,
                topEnd = outerCorner, bottomEnd = outerCorner
            )
        ) {
            Text(text = "▶", style = textStyle, fontWeight = FontWeight.Bold)
        }
    }
}
