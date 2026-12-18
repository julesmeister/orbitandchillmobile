package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import java.time.LocalDateTime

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
    FIVE_YEARS(1825, "5Y"),
    TEN_YEARS(3650, "10Y"),
    TWENTY_YEARS(7300, "20Y")
}

private val TransitBlue = Color(0xFF1565C0)

/**
 * Time slider for navigating through different transit dates.
 * Now uses shared TimeNavigatorSlider for the slider/markers/labels.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransitTimeSlider(
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    selectedTimeSpan: TimeSpan = TimeSpan.ONE_MONTH,
    onTimeSpanChange: (TimeSpan) -> Unit = {},
    birthDateTime: LocalDateTime? = null
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    val isCompact = !isTablet

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (isTablet) 16.dp else 12.dp),
        color = Color(0xFFE3F2FD),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isTablet) 16.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 8.dp else 6.dp)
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
                        color = TransitBlue
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = false, accent = TransitBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        NowButton(onDateTimeChange, accent = TransitBlue)
                        if (birthDateTime != null) {
                            Spacer(modifier = Modifier.width(4.dp))
                            SolarReturnButtons(
                                birthDateTime = birthDateTime,
                                selectedDateTime = selectedDateTime,
                                onDateTimeChange = onDateTimeChange,
                                accent = TransitBlue
                            )
                        }
                    }
                }
            } else {
                // Phone: Stacked layout with compact buttons
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Row 1: Title + Now button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Transit Navigator",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = TransitBlue
                        )

                        NowButton(onDateTimeChange, accent = TransitBlue, isCompact = true)
                    }

                    // Row 2: Solar Return nav (own row, full width)
                    if (birthDateTime != null) {
                        SolarReturnButtons(
                            birthDateTime = birthDateTime,
                            selectedDateTime = selectedDateTime,
                            onDateTimeChange = onDateTimeChange,
                            accent = TransitBlue,
                            isCompact = true,
                            fillWidth = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Row 3: Time span buttons in a wrapped flow row
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        TimeSpanButtons(selectedTimeSpan, onTimeSpanChange, isCompact = true, accent = TransitBlue)
                    }
                }
            }

            // Shared slider + markers + date range labels
            TimeNavigatorSlider(
                selectedDateTime = selectedDateTime,
                onDateTimeChange = onDateTimeChange,
                selectedTimeSpan = selectedTimeSpan,
                isTablet = isTablet,
                accentColor = TransitBlue,
                secondaryText = { dateTime ->
                    val relative = formatRelativeTime(dateTime)
                    if (relative != "now") relative else ""
                }
            )
        }
    }
}
