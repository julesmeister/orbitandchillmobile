package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDateTime

/**
 * Shared slider + timeline markers + date range labels used by both
 * TransitTimeSlider and NatalTimeNavigator.
 *
 * @param selectedDateTime The currently selected date/time (center of range)
 * @param onDateTimeChange Callback when user finishes dragging the slider
 * @param selectedTimeSpan The active TimeSpan controlling range
 * @param isTablet Whether the device is a tablet
 * @param accentColor The accent color for markers and labels
 * @param secondaryText Optional secondary text shown beside the date (e.g. relative time or offset)
 */
@Composable
fun TimeNavigatorSlider(
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    selectedTimeSpan: TimeSpan,
    isTablet: Boolean,
    accentColor: Color,
    secondaryText: ((LocalDateTime) -> String)? = null
) {
    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()
    val centerOffset = totalUnits / 2f

    val halfSpan = (selectedTimeSpan.days / 2).toLong()
    val minDate = selectedDateTime.minusDays(halfSpan)
    val maxDate = selectedDateTime.plusDays(halfSpan)

    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy h:mm a")

    var sliderPosition by remember { mutableFloatStateOf(centerOffset) }

    LaunchedEffect(selectedDateTime, centerOffset) {
        sliderPosition = centerOffset
    }

    val previewDateTime = remember(sliderPosition) {
        val offsetFromCenter = sliderPosition - centerOffset
        if (isHourMode) {
            selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
        } else {
            selectedDateTime.plusDays(offsetFromCenter.toLong())
        }
    }

    val displayDateTime = if (sliderPosition != centerOffset) previewDateTime else selectedDateTime

    // Date display
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = displayDateTime.format(dateFormatter),
            style = if (isTablet) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary
        )

        secondaryText?.let { getSecondary ->
            val text = getSecondary(displayDateTime)
            if (text.isNotEmpty()) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Normal,
                    color = accentColor.copy(alpha = 0.7f)
                )
            }
        }
    }

    // Slider with timeline markers
    Box(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isTablet) 40.dp else 32.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val markerCount = if (isTablet) 24 else 12
            for (i in 0..markerCount) {
                Box(
                    modifier = Modifier
                        .width(if (isTablet) 2.dp else 1.dp)
                        .fillMaxHeight()
                        .background(
                            color = if (i == markerCount / 2) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                accentColor.copy(alpha = 0.3f)
                            }
                        )
                )
            }
        }

        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            onValueChangeFinished = {
                val offsetFromCenter = sliderPosition - centerOffset
                val newDateTime = if (isHourMode) {
                    selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
                } else {
                    selectedDateTime.plusDays(offsetFromCenter.toLong())
                }
                onDateTimeChange(newDateTime)
                sliderPosition = centerOffset
            },
            valueRange = 0f..totalUnits,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = if (isTablet) 8.dp else 4.dp),
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTrackColor = accentColor.copy(alpha = 0.2f)
            )
        )
    }

    // Date range labels
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val rangePattern = if (isTablet) "MMM dd, h:mm a" else "MMM dd"
        Text(
            text = minDate.format(java.time.format.DateTimeFormatter.ofPattern(rangePattern)),
            style = MaterialTheme.typography.labelSmall,
            color = accentColor.copy(alpha = 0.7f)
        )
        Text(
            text = "Selected",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = maxDate.format(java.time.format.DateTimeFormatter.ofPattern(rangePattern)),
            style = MaterialTheme.typography.labelSmall,
            color = accentColor.copy(alpha = 0.7f)
        )
    }
}

/**
 * Compact slider for embedding inside cards (e.g. Qimen timing analysis)
 * Stripped down: single-line date display, smaller slider, minimal markers.
 */
@Composable
fun CompactTimeNavigatorSlider(
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    selectedTimeSpan: TimeSpan,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    showDateLabel: Boolean = true
) {
    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()
    val centerOffset = totalUnits / 2f

    val halfSpan = (selectedTimeSpan.days / 2).toLong()
    val minDate = selectedDateTime.minusDays(halfSpan)
    val maxDate = selectedDateTime.plusDays(halfSpan)

    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM dd, h:mm a")

    var sliderPosition by remember { mutableFloatStateOf(centerOffset) }

    LaunchedEffect(selectedDateTime, centerOffset) {
        sliderPosition = centerOffset
    }

    val previewDateTime = remember(sliderPosition) {
        val offsetFromCenter = sliderPosition - centerOffset
        if (isHourMode) {
            selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
        } else {
            selectedDateTime.plusDays(offsetFromCenter.toLong())
        }
    }

    val displayDateTime = if (sliderPosition != centerOffset) previewDateTime else selectedDateTime

    if (showDateLabel) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = displayDateTime.format(dateFormatter),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                color = accentColor
            )
        }
    }

    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().height(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            for (i in 0..8) {
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(
                            color = if (i == 4) accentColor else accentColor.copy(alpha = 0.2f)
                        )
                )
            }
        }

        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            onValueChangeFinished = {
                val offsetFromCenter = sliderPosition - centerOffset
                val newDateTime = if (isHourMode) {
                    selectedDateTime.plusMinutes((offsetFromCenter * 60).toLong())
                } else {
                    selectedDateTime.plusDays(offsetFromCenter.toLong())
                }
                onDateTimeChange(newDateTime)
                sliderPosition = centerOffset
            },
            valueRange = 0f..totalUnits,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = accentColor,
                activeTrackColor = accentColor,
                inactiveTrackColor = accentColor.copy(alpha = 0.15f)
            )
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = minDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
            style = MaterialTheme.typography.labelSmall,
            color = accentColor.copy(alpha = 0.6f)
        )
        Text(
            text = maxDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd")),
            style = MaterialTheme.typography.labelSmall,
            color = accentColor.copy(alpha = 0.6f)
        )
    }
}
