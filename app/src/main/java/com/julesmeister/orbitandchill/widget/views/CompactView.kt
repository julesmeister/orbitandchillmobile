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
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.widget.common.DayRulerBadge
import com.julesmeister.orbitandchill.widget.getSurroundingHours
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

@Composable
fun CompactView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    val surroundingHours = getSurroundingHours(hoursData).take(3)

    Column(
        modifier = GlanceModifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        CompactMainSection(currentHour, hourColor, timeRemaining)

        if (surroundingHours.isNotEmpty()) {
            Spacer(GlanceModifier.height(6.dp))
            CompactTimeline(surroundingHours, surroundingHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0))
        }

        Spacer(GlanceModifier.height(6.dp))
        DayRulerBadge(hoursData, hourColor, isCompactWidth = true)
    }
}

@Composable
private fun CompactMainSection(currentHour: PlanetaryHour, hourColor: Color, timeRemaining: String) {
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(Color.White)
            .cornerRadius(14.dp)
            .padding(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            Box(
                modifier = GlanceModifier
                    .size(36.dp)
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(10.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentHour.symbol,
                    style = TextStyle(color = ColorProvider(hourColor), fontSize = 18.sp)
                )
            }

            Spacer(GlanceModifier.width(8.dp))

            Column(modifier = GlanceModifier.fillMaxWidth()) {
                Text(
                    text = currentHour.planet,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF1E293B)),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Box(
                modifier = GlanceModifier
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(8.dp)
                    .padding(horizontal = 8.dp, vertical = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = timeRemaining,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
private fun CompactTimeline(hours: List<PlanetaryHour>, currentHourIndex: Int) {
    val displayHours = if (hours.size > 3) {
        val currentIdx = currentHourIndex.coerceIn(0, hours.size - 1)
        hours.subList(currentIdx.coerceAtLeast(0), (currentIdx + 2).coerceAtMost(hours.size))
    } else hours

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(Color.White)
            .cornerRadius(10.dp)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            displayHours.forEachIndexed { index, hour ->
                val isCurrent = index == displayHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0)
                val hourColor = parseColor(hour.color)

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    Text(
                        text = hour.symbol,
                        style = TextStyle(
                            color = ColorProvider(if (isCurrent) hourColor else Color(0xFF94A3B8)),
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
                        style = TextStyle(
                            color = ColorProvider(if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)),
                            fontSize = 9.sp
                        )
                    )
                }

                if (index < displayHours.size - 1) {
                    Box(
                        modifier = GlanceModifier
                            .width(1.dp)
                            .height(14.dp)
                            .background(Color(0xFFE2E8F0))
                    ) {}
                }
            }
        }
    }
}
