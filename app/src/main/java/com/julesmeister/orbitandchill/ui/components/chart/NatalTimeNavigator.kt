package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.transit.NowButton
import com.julesmeister.orbitandchill.ui.components.transit.TimeNavigatorSlider
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpanButtons
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing
import java.time.LocalDateTime

internal val BirthPurple = Color(0xFF6A1B9A)

/**
 * Birth time navigator for temporarily adjusting the natal chart date/time.
 * Uses shared TimeNavigatorSlider for the slider/markers/labels.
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
    val isCompact = !isTablet

    var expanded by remember { mutableStateOf(false) }
    val isAtOriginal = selectedDateTime == originalBirthDateTime

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        shape = RoundedCornerShape(if (isTablet) 16.dp else 12.dp),
        color = Color(0xFFF3E5F5),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = if (isTablet) 16.dp else 10.dp,
                    vertical = if (expanded) {
                        if (isTablet) 16.dp else 10.dp
                    } else {
                        if (isTablet) 12.dp else 8.dp
                    }
                )
        ) {
            // Header row - always visible
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clickable(role = Role.Button) { expanded = !expanded },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = BirthPurple,
                        modifier = Modifier.size(if (isTablet) 20.dp else 16.dp)
                    )
                    Text(
                        text = if (isTablet) "Birth Time Navigator" else "Birth Navigator",
                        style = if (isTablet) MaterialTheme.typography.titleSmall else MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = BirthPurple
                    )
                    if (!expanded && !isAtOriginal) {
                        Text(
                            text = formatBirthTimeOffset(selectedDateTime, originalBirthDateTime),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Medium,
                            color = BirthPurple
                        )
                    }
                }

                if (expanded) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(if (isTablet) 4.dp else 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        NowButton(onDateTimeChange = onDateTimeChange, accent = BirthPurple, isCompact = isCompact)
                        SaveButton(onSave = onSave, isAtOriginal = isAtOriginal, isCompact = isCompact)
                        ResetButton(onReset = onReset, isAtOriginal = isAtOriginal, isCompact = isCompact)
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
                        .padding(top = if (isTablet) 12.dp else 8.dp),
                    verticalArrangement = Arrangement.spacedBy(if (isTablet) 8.dp else 6.dp)
                ) {
                    // Time span buttons
                    if (isTablet) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = false, accent = BirthPurple)
                        }
                    } else {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = true, accent = BirthPurple)
                        }
                    }

                    // Shared slider + markers + date range labels
                    TimeNavigatorSlider(
                        selectedDateTime = selectedDateTime,
                        onDateTimeChange = onDateTimeChange,
                        selectedTimeSpan = selectedTimeSpan,
                        isTablet = isTablet,
                        accentColor = BirthPurple,
                        secondaryText = { dateTime ->
                            val offset = formatBirthTimeOffset(dateTime, originalBirthDateTime)
                            if (offset != "original") offset else ""
                        }
                    )
                }
            }
        }
    }
}
