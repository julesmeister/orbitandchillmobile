package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.transit.NowButton
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpanButtons
import java.time.LocalDateTime

/**
 * Birth time navigator for temporarily adjusting the natal chart date/time.
 * Based on TransitTimeSlider but customized for birth time exploration.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NatalTimeNavigator(
    selectedDateTime: LocalDateTime,
    originalBirthDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    onReset: () -> Unit,
    onSave: () -> Unit = {},
    selectedTimeSpan: TimeSpan = TimeSpan.ONE_MONTH,
    onTimeSpanChange: (TimeSpan) -> Unit = {}
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    var expanded by remember { mutableStateOf(false) }

    val isHourMode = selectedTimeSpan == TimeSpan.ONE_DAY
    val totalUnits = if (isHourMode) 24f else selectedTimeSpan.days.toFloat()
    val centerOffset = totalUnits / 2f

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

    val isAtOriginal = selectedDateTime == originalBirthDateTime
    val halfSpan = (selectedTimeSpan.days / 2).toLong()
    val minDate = selectedDateTime.minusDays(halfSpan)
    val maxDate = selectedDateTime.plusDays(halfSpan)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = if (isTablet) 16.dp else 12.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF3E5F5),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = if (expanded) 16.dp else 12.dp)
        ) {
            // Header row - always visible, with toggle + Save/Reset buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.clickable { expanded = !expanded },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = Color(0xFF6A1B9A),
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Birth Time Navigator",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6A1B9A)
                    )
                    // Show current offset as a compact summary when collapsed
                    if (!expanded && !isAtOriginal) {
                        Text(
                            text = formatBirthTimeOffset(selectedDateTime, originalBirthDateTime),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF6A1B9A).copy(alpha = 0.7f)
                        )
                    }
                }

                if (expanded) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        NowButton(onDateTimeChange = onDateTimeChange)
                        SaveButton(onSave = onSave, isAtOriginal = isAtOriginal)
                        ResetButton(onReset = onReset, isAtOriginal = isAtOriginal)
                    }
                }
            }

            // Expandable content
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Time span buttons
                    if (isTablet) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = false)
                        }
                    } else {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = true)
                        }
                    }

                    // Date display with offset from original
                    val displayDateTime = if (sliderPosition != centerOffset) previewDateTime else selectedDateTime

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

                        if (!isAtOriginal || sliderPosition != centerOffset) {
                            val offsetText = formatBirthTimeOffset(displayDateTime, originalBirthDateTime)
                            Text(
                                text = offsetText,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFF6A1B9A).copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Slider with timeline markers
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            val markerCount = if (isTablet) 24 else 12
                            for (i in 0..markerCount) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .fillMaxHeight()
                                        .background(
                                            color = if (i == markerCount / 2) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                Color(0xFF6A1B9A).copy(alpha = 0.3f)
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
                                .padding(top = 8.dp),
                            colors = SliderDefaults.colors(
                                thumbColor = MaterialTheme.colorScheme.primary,
                                activeTrackColor = MaterialTheme.colorScheme.primary,
                                inactiveTrackColor = Color(0xFF6A1B9A).copy(alpha = 0.2f)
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
                            color = Color(0xFF6A1B9A).copy(alpha = 0.7f)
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
                            color = Color(0xFF6A1B9A).copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }
}
