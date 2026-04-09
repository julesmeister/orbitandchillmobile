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
import com.julesmeister.orbitandchill.widget.common.MainPlanetSection
import com.julesmeister.orbitandchill.widget.getSurroundingHours
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

@Composable
fun MediumView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    val surroundingHours = getSurroundingHours(hoursData)

    Column(
        modifier = GlanceModifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        MainPlanetSection(currentHour, hourColor, timeRemaining, false, false)

        if (surroundingHours.isNotEmpty()) {
            Spacer(GlanceModifier.height(10.dp))
            MediumTimeline(surroundingHours, surroundingHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0))
        }

        Spacer(GlanceModifier.height(10.dp))
        DayRulerBadge(hoursData, hourColor, false)
    }
}

@Composable
private fun MediumTimeline(hours: List<PlanetaryHour>, currentHourIndex: Int) {
    // Split into 2 rows for medium size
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
        Column {
            // First row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = GlanceModifier.fillMaxWidth()
            ) {
                firstRow.forEachIndexed { index, hour ->
                    MediumTimelineItem(hour, index, currentHourIndex)
                    if (index < firstRow.size - 1) {
                        Box(
                            modifier = GlanceModifier
                                .width(1.dp)
                                .height(32.dp)
                                .background(Color(0xFFE2E8F0))
                        ) {}
                    }
                }
            }

            // Connector between rows
            if (secondRow.isNotEmpty()) {
                Box(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .height(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = GlanceModifier
                            .width(32.dp)
                            .height(2.dp)
                            .background(Color(0xFFE2E8F0))
                    ) {}
                }

                // Second row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    secondRow.forEachIndexed { index, hour ->
                        MediumTimelineItem(hour, index + midPoint, currentHourIndex)
                        if (index < secondRow.size - 1) {
                            Box(
                                modifier = GlanceModifier
                                    .width(1.dp)
                                    .height(32.dp)
                                    .background(Color(0xFFE2E8F0))
                            ) {}
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MediumTimelineItem(hour: PlanetaryHour, index: Int, currentHourIndex: Int) {
    val isCurrent = index == currentHourIndex
    val hourColor = parseColor(hour.color)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = GlanceModifier.fillMaxWidth()
    ) {
        Box(
            modifier = GlanceModifier
                .size(if (isCurrent) 36.dp else 30.dp)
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

        Text(
            text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
            style = TextStyle(
                color = ColorProvider(if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)),
                fontSize = 10.sp,
                fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
            )
        )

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
