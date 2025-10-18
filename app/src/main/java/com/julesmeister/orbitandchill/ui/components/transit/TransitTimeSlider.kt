package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Time span options for the transit time navigator
 */
enum class TimeSpan(val days: Int, val label: String) {
    ONE_DAY(1, "24H"),
    ONE_MONTH(30, "1M"),
    THREE_MONTHS(90, "3M"),
    ONE_YEAR(365, "1Y")
}

/**
 * Time slider for navigating through different transit dates
 * Styled like an audio recording timeline with markers
 */
@Composable
fun TransitTimeSlider(
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit
) {
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()
    var selectedTimeSpan by remember { mutableStateOf(TimeSpan.ONE_MONTH) }

    // Date range: X days before to X days after current time
    val now = java.time.LocalDateTime.now()
    val minDate = now.minusDays((selectedTimeSpan.days / 2).toLong())
    val maxDate = now.plusDays((selectedTimeSpan.days / 2).toLong())

    // For 24H mode, use hours instead of days for precision
    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()

    val currentOffset = if (isHourMode) {
        // Calculate hours between minDate and selectedDateTime
        java.time.Duration.between(minDate, selectedDateTime).toMinutes() / 60f
    } else {
        // Calculate days between minDate and selectedDateTime
        java.time.Duration.between(minDate, selectedDateTime).toDays().toFloat()
    }

    // Date formatter
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Transit Time Navigator",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Time span selector buttons
                    TimeSpan.values().forEach { span ->
                        FilledTonalButton(
                            onClick = {
                                selectedTimeSpan = span
                                // Reset to center when changing span
                                onDateTimeChange(java.time.LocalDateTime.now())
                            },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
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

                    Spacer(modifier = Modifier.width(8.dp))

                    // Reset to now button
                    FilledTonalButton(
                        onClick = { onDateTimeChange(java.time.LocalDateTime.now()) },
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
            }

            // Selected date/time display
            Text(
                text = selectedDateTime.format(dateFormatter),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )

            // Slider with timeline markers
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Timeline markers (vertical lines)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Draw markers every 5 days
                    for (i in 0..12) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .fillMaxHeight()
                                .background(
                                    color = if (i == 6) {
                                        // Middle marker (today) - highlighted
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.3f)
                                    }
                                )
                        )
                    }
                }

                // Slider on top of markers
                Slider(
                    value = currentOffset,
                    onValueChange = { newValue ->
                        val newDateTime = if (isHourMode) {
                            // Add hours for 24H mode
                            minDate.plusMinutes((newValue * 60).toLong())
                        } else {
                            // Add days for other modes
                            minDate.plusDays(newValue.toLong())
                        }
                        onDateTimeChange(newDateTime)
                    },
                    valueRange = 0f..totalUnits,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.primary,
                        activeTrackColor = MaterialTheme.colorScheme.primary,
                        inactiveTrackColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.2f)
                    )
                )
            }

            // Date range labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = minDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
                Text(
                    text = "Today",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = maxDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
            }
        }
    }
}
