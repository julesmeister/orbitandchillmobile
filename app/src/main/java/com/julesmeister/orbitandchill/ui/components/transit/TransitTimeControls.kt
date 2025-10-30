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
 * Time span selector buttons for transit navigation
 */
@Composable
internal fun TimeSpanButtons(
    selectedTimeSpan: TimeSpan,
    onTimeSpanChange: (TimeSpan) -> Unit,
    isCompact: Boolean
) {
    TimeSpan.values().forEach { span ->
        FilledTonalButton(
            onClick = { onTimeSpanChange(span) },
            contentPadding = PaddingValues(
                horizontal = if (isCompact) 8.dp else 12.dp,
                vertical = 6.dp
            ),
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
            modifier = Modifier.height(32.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = span.label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (selectedTimeSpan == span) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

/**
 * "Now" button to jump to current date/time
 */
@Composable
internal fun NowButton(onDateTimeChange: (LocalDateTime) -> Unit) {
    FilledTonalButton(
        onClick = { onDateTimeChange(LocalDateTime.now()) },
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
        modifier = Modifier.height(32.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "Now",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Solar Return navigation buttons (Previous/Current/Next birthday)
 */
@Composable
internal fun SolarReturnButtons(
    birthDateTime: LocalDateTime,
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit
) {
    // Calculate closest birthday to current selected date
    val closestBirthday = remember(selectedDateTime, birthDateTime) {
        getClosestBirthday(birthDateTime, selectedDateTime)
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Previous Birthday Button
        FilledTonalButton(
            onClick = {
                val previousBirthday = closestBirthday.minusYears(1)
                onDateTimeChange(previousBirthday)
            },
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(32.dp),
            shape = RoundedCornerShape(
                topStart = 8.dp,
                bottomStart = 8.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            )
        ) {
            Text(
                text = "◀",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }

        // Solar Return Button (center)
        FilledTonalButton(
            onClick = {
                onDateTimeChange(closestBirthday)
            },
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(32.dp),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text(
                text = "Solar Return",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }

        // Next Birthday Button
        FilledTonalButton(
            onClick = {
                val nextBirthday = closestBirthday.plusYears(1)
                onDateTimeChange(nextBirthday)
            },
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.height(32.dp),
            shape = RoundedCornerShape(
                topStart = 4.dp,
                bottomStart = 4.dp,
                topEnd = 8.dp,
                bottomEnd = 8.dp
            )
        ) {
            Text(
                text = "▶",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
