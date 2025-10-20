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
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.foundation.layout.FlowRow
import java.time.Duration
import java.time.temporal.ChronoUnit
import kotlin.math.abs

/**
 * Formats a relative time string (e.g., "2 days ago", "in 5 hours")
 */
private fun formatRelativeTime(dateTime: java.time.LocalDateTime): String {
    val now = java.time.LocalDateTime.now()
    val duration = Duration.between(now, dateTime)
    val seconds = duration.seconds
    val isPast = seconds < 0
    val absSeconds = abs(seconds)

    val prefix = if (isPast) "" else "in "
    val suffix = if (isPast) " ago" else ""

    return when {
        absSeconds < 60 -> "now"
        absSeconds < 3600 -> {
            val minutes = absSeconds / 60
            "$prefix${minutes}m$suffix"
        }
        absSeconds < 86400 -> {
            val hours = absSeconds / 3600
            "$prefix${hours}h$suffix"
        }
        absSeconds < 2592000 -> { // 30 days
            val days = absSeconds / 86400
            "$prefix${days}d$suffix"
        }
        absSeconds < 31536000 -> { // 365 days
            val months = absSeconds / 2592000
            "$prefix${months}mo$suffix"
        }
        else -> {
            val years = absSeconds / 31536000
            "$prefix${years}y$suffix"
        }
    }
}

/**
 * Time span options for the transit time navigator
 * Covers short-term (hours) to very long-term (decades) for outer planet transits
 */
enum class TimeSpan(val days: Int, val label: String) {
    ONE_DAY(1, "24H"),
    ONE_WEEK(7, "1W"),
    ONE_MONTH(30, "1M"),
    THREE_MONTHS(90, "3M"),
    SIX_MONTHS(180, "6M"),
    ONE_YEAR(365, "1Y"),
    FIVE_YEARS(1825, "5Y"),   // ~365 * 5
    TEN_YEARS(3650, "10Y"),   // ~365 * 10
    TWENTY_YEARS(7300, "20Y") // ~365 * 20
}

/**
 * Time slider for navigating through different transit dates
 * Styled like an audio recording timeline with markers
 * Responsive design for tablet and phone
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransitTimeSlider(
    selectedDateTime: java.time.LocalDateTime,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    selectedTimeSpan: TimeSpan = TimeSpan.ONE_MONTH,
    onTimeSpanChange: (TimeSpan) -> Unit = {}
) {
    val isDarkMode = false  // Force light mode
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Calculate date range centered on selected date/time
    val halfSpan = (selectedTimeSpan.days / 2).toLong()
    val minDate = selectedDateTime.minusDays(halfSpan)
    val maxDate = selectedDateTime.plusDays(halfSpan)

    // For 24H mode, use hours instead of days for precision
    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()

    // Current offset is always at the center (half of total units)
    val centerOffset = totalUnits / 2f

    // Date formatter with AM/PM
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy h:mm a")
    val relativeTime = formatRelativeTime(selectedDateTime)

    // Track current slider position (starts at center, moves during drag)
    var sliderPosition by remember { mutableFloatStateOf(centerOffset) }

    // Reset slider to center when selectedDateTime changes externally (e.g., from Now button)
    LaunchedEffect(selectedDateTime, centerOffset) {
        sliderPosition = centerOffset
    }

    // Preview date/time while dragging
    val previewDateTime = remember(sliderPosition) {
        val offsetFromCenter = sliderPosition - centerOffset
        if (isHourMode) {
            selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
        } else {
            selectedDateTime.plusDays(offsetFromCenter.toLong())
        }
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = androidx.compose.ui.graphics.Color(0xFFE3F2FD),  // Light blue - consistent on all devices
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header - Responsive layout
            if (isTablet) {
                // Tablet: Single row layout
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Transit Time Navigator",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = androidx.compose.ui.graphics.Color(0xFF1565C0)  // Dark blue for light background
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = false)

                        Spacer(modifier = Modifier.width(8.dp))

                        NowButton(onDateTimeChange)
                    }
                }
            } else {
                // Phone: Stacked layout
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Transit Navigator",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = androidx.compose.ui.graphics.Color(0xFF1565C0)  // Dark blue for light background
                        )

                        NowButton(onDateTimeChange)
                    }

                    // Time span buttons in a wrapped flow row for phone
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = true)
                    }
                }
            }

            // Selected date/time display with relative time
            // Show preview while dragging, otherwise show selected
            val displayDateTime = if (sliderPosition != centerOffset) previewDateTime else selectedDateTime
            val displayRelativeTime = formatRelativeTime(displayDateTime)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = displayDateTime.format(dateFormatter),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )

                if (displayRelativeTime != "now") {
                    Text(
                        text = displayRelativeTime,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Normal,
                        color = androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.7f)
                    )
                }
            }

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
                    // Draw markers - more markers for larger screens
                    val markerCount = if (isTablet) 24 else 12
                    for (i in 0..markerCount) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .fillMaxHeight()
                                .background(
                                    color = if (i == markerCount / 2) {
                                        // Middle marker (selected time) - highlighted
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.3f)
                                    }
                                )
                        )
                    }
                }

                // Slider on top of markers - moves during drag, snaps to center on release
                Slider(
                    value = sliderPosition,
                    onValueChange = { newValue ->
                        // Update slider position while dragging
                        sliderPosition = newValue
                    },
                    onValueChangeFinished = {
                        // When user releases, update the actual date/time and reset slider to center
                        val offsetFromCenter = sliderPosition - centerOffset
                        val newDateTime = if (isHourMode) {
                            selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
                        } else {
                            selectedDateTime.plusDays(offsetFromCenter.toLong())
                        }
                        onDateTimeChange(newDateTime)
                        sliderPosition = centerOffset // Snap back to center
                    },
                    valueRange = 0f..totalUnits,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.primary,
                        activeTrackColor = MaterialTheme.colorScheme.primary,
                        inactiveTrackColor = androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.2f)
                    )
                )
            }

            // Date range labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = minDate.format(java.time.format.DateTimeFormatter.ofPattern(if (isTablet) "MMM dd, h:mm a" else "MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.7f)
                )
                Text(
                    text = "Selected",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = maxDate.format(java.time.format.DateTimeFormatter.ofPattern(if (isTablet) "MMM dd, h:mm a" else "MMM dd")),
                    style = MaterialTheme.typography.labelSmall,
                    color = androidx.compose.ui.graphics.Color(0xFF1565C0).copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
private fun TimeSpanButtons(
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

@Composable
private fun NowButton(onDateTimeChange: (java.time.LocalDateTime) -> Unit) {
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