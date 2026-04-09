package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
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
import com.julesmeister.orbitandchill.widget.getSurroundingHours
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

@Composable
fun WideView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    val surroundingHours = getSurroundingHours(hoursData).take(4)  // Limit to 4 to prevent wrapping

    // Compact wide layout for 3 layers height (165dp)
    Column(
        modifier = GlanceModifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Main info - compact
        CompactMainSection(currentHour, hourColor, timeRemaining)

        Spacer(GlanceModifier.height(6.dp))

        // Timeline - single row, compact
        if (surroundingHours.isNotEmpty()) {
            CompactWideTimeline(surroundingHours, surroundingHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0))
        }

        Spacer(GlanceModifier.height(6.dp))

        // Day info - compact single line
        CompactDayInfo(hoursData, hourColor)
    }
}

@Composable
private fun CompactMainSection(currentHour: PlanetaryHour, hourColor: Color, timeRemaining: String) {
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White)
            .cornerRadius(16.dp)
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            // Planet symbol
            Box(
                modifier = GlanceModifier
                    .size(44.dp)
                    .background(hourColor.copy(alpha = 0.15f))
                    .cornerRadius(12.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentHour.symbol,
                    style = TextStyle(color = ColorProvider(hourColor), fontSize = 22.sp)
                )
            }

            Spacer(GlanceModifier.width(12.dp))

            // Planet info
            Column {
                Text(
                    text = currentHour.planet,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF1E293B)),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(GlanceModifier.height(2.dp))
                Text(
                    text = currentHour.timeRange,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF64748B)),
                        fontSize = 12.sp
                    )
                )
            }

            Spacer(GlanceModifier.width(12.dp))

            // Countdown
            Box(
                modifier = GlanceModifier
                    .background(hourColor.copy(alpha = 0.15f))
                    .cornerRadius(10.dp)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = timeRemaining,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
private fun CompactWideTimeline(hours: List<PlanetaryHour>, currentHourIndex: Int) {
    // Compact single row timeline
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White)
            .cornerRadius(12.dp)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            hours.forEachIndexed { index, hour ->
                CompactTimelineItem(hour, index, currentHourIndex)
                if (index < hours.size - 1) {
                    Spacer(GlanceModifier.width(4.dp))
                }
            }
        }
    }
}

@Composable
private fun CompactTimelineItem(hour: PlanetaryHour, index: Int, currentHourIndex: Int) {
    val isCurrent = index == currentHourIndex
    val hourColor = parseColor(hour.color)

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = GlanceModifier
                .size(if (isCurrent) 32.dp else 28.dp)
                .background(
                    if (isCurrent) hourColor.copy(alpha = 0.15f)
                    else Color(0xFFF1F5F9)
                )
                .cornerRadius(if (isCurrent) 8.dp else 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = hour.symbol,
                style = TextStyle(
                    color = ColorProvider(if (isCurrent) hourColor else Color(0xFF94A3B8)),
                    fontSize = if (isCurrent) 14.sp else 12.sp,
                    fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
                )
            )
        }

        Spacer(GlanceModifier.height(2.dp))

        Text(
            text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
            style = TextStyle(
                color = ColorProvider(if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)),
                fontSize = 9.sp,
                fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
            )
        )

        if (isCurrent) {
            Spacer(GlanceModifier.height(2.dp))
            Box(
                modifier = GlanceModifier
                    .width(12.dp)
                    .height(2.dp)
                    .background(hourColor)
                    .cornerRadius(1.dp)
            ) {}
        }
    }
}

@Composable
private fun CompactDayInfo(hoursData: PlanetaryHoursData, hourColor: Color) {
    // Compact single line day info
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(hourColor.copy(alpha = 0.12f))
            .cornerRadius(12.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${hoursData.dayRuler} - ${hoursData.date.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))}",
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}
