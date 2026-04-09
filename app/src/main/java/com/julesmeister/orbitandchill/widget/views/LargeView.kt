package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.layout.wrapContentHeight
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.widget.RefreshWidgetAction
import com.julesmeister.orbitandchill.widget.getExtendedHours
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

@Composable
fun LargeView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    val extendedHours = getExtendedHours(hoursData)

    Column(
        modifier = GlanceModifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Main section - compact to fit timeline and date
        LargeMainSection(currentHour, hourColor, timeRemaining, hoursData)

        Spacer(GlanceModifier.height(8.dp))

        // Extended timeline - vertical column for tall widgets
        if (extendedHours.isNotEmpty()) {
            LargeTimelineVertical(extendedHours, extendedHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0))
        }

        Spacer(GlanceModifier.height(8.dp))

        // Day info - compact padding
        LargeDayInfo(hoursData, hourColor)
    }
}

@Composable
private fun LargeMainSection(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    // Compact horizontal layout to save vertical space
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(Color.White)
            .cornerRadius(20.dp)
            .padding(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            // Planet symbol
            Box(
                modifier = GlanceModifier
                    .size(48.dp)
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(14.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentHour.symbol,
                    style = TextStyle(color = ColorProvider(hourColor), fontSize = 24.sp)
                )
            }

            Spacer(GlanceModifier.width(12.dp))

            // Planet info
            Column(modifier = GlanceModifier.fillMaxWidth()) {
                Text(
                    text = currentHour.planet,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF1E293B)),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "${hoursData.dayRuler} - Hour ${currentHour.hour + 1}",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF94A3B8)),
                        fontSize = 12.sp
                    )
                )
            }

            Spacer(GlanceModifier.width(16.dp))

            // Countdown
            Box(
                modifier = GlanceModifier
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(10.dp)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = timeRemaining,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
private fun LargeTimelineVertical(hours: List<PlanetaryHour>, currentHourIndex: Int) {
    // 2-row horizontal grid: items flow left-to-right in 2 rows
    val midPoint = (hours.size + 1) / 2
    val firstRow = hours.take(midPoint)
    val secondRow = hours.drop(midPoint)

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(Color.White)
            .cornerRadius(16.dp)
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Column(modifier = GlanceModifier.fillMaxWidth()) {
            // First row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = GlanceModifier.fillMaxWidth()
            ) {
                firstRow.forEachIndexed { index, hour ->
                    LargeTimelineGridItem(hour, index, currentHourIndex)
                    if (index < firstRow.size - 1) {
                        Spacer(GlanceModifier.width(4.dp))
                    }
                }
            }

            // Second row (if any)
            if (secondRow.isNotEmpty()) {
                Spacer(GlanceModifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    secondRow.forEachIndexed { index, hour ->
                        LargeTimelineGridItem(hour, index + midPoint, currentHourIndex)
                        if (index < secondRow.size - 1) {
                            Spacer(GlanceModifier.width(4.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LargeTimelineGridItem(hour: PlanetaryHour, index: Int, currentHourIndex: Int) {
    val isCurrent = index == currentHourIndex
    val hourColor = parseColor(hour.color)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Symbol
        Box(
            modifier = GlanceModifier
                .size(if (isCurrent) 38.dp else 32.dp)
                .background(
                    if (isCurrent) hourColor.copy(alpha = 0.15f)
                    else Color(0xFFF1F5F9)
                )
                .cornerRadius(if (isCurrent) 10.dp else 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = hour.symbol,
                style = TextStyle(
                    color = ColorProvider(if (isCurrent) hourColor else Color(0xFF94A3B8)),
                    fontSize = if (isCurrent) 18.sp else 14.sp,
                    fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
                )
            )
        }

        Spacer(GlanceModifier.height(4.dp))

        // Time
        Text(
            text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
            style = TextStyle(
                color = ColorProvider(if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)),
                fontSize = 10.sp,
                fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
            )
        )

        // Current indicator
        if (isCurrent) {
            Spacer(GlanceModifier.height(3.dp))
            Box(
                modifier = GlanceModifier
                    .width(16.dp)
                    .height(3.dp)
                    .background(hourColor)
                    .cornerRadius(2.dp)
            ) {}
        }
    }
}

@Composable
private fun LargeDayInfo(hoursData: PlanetaryHoursData, hourColor: Color) {
    // Compact single-line layout
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(hourColor.copy(alpha = 0.12f))
            .cornerRadius(12.dp)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${hoursData.dayRuler} - ${hoursData.date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))}",
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}
