package com.julesmeister.orbitandchill.widget.common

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
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

enum class WidgetSizeMode {
    TINY,
    COMPACT,
    MEDIUM,
    WIDE,
    LARGE
}

@Composable
fun EmptyState(sizeMode: WidgetSizeMode) {
    Text(
        text = if (sizeMode == WidgetSizeMode.TINY) "Tap" else "Tap to load",
        style = TextStyle(
            color = ColorProvider(Color(0xFF64748B)),
            fontSize = if (sizeMode == WidgetSizeMode.TINY) 12.sp else 16.sp
        ),
        modifier = GlanceModifier.fillMaxWidth()
    )
}

@Composable
fun ErrorState(sizeMode: WidgetSizeMode) {
    Text(
        text = "—",
        style = TextStyle(
            color = ColorProvider(Color(0xFF64748B)),
            fontSize = if (sizeMode == WidgetSizeMode.TINY) 24.sp else 32.sp
        ),
        modifier = GlanceModifier.fillMaxWidth()
    )
}

@Composable
fun MainPlanetSection(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    isCompactWidth: Boolean,
    isCompactHeight: Boolean
) {
    val planetSymbolSize = if (isCompactWidth) 40.dp else 56.dp
    val planetSymbolFontSize = if (isCompactWidth) 20.sp else 28.sp
    val planetNameFontSize = if (isCompactWidth) 16.sp else 22.sp
    val timeRangeFontSize = if (isCompactWidth) 12.sp else 14.sp
    val countdownFontSize = if (isCompactWidth) 14.sp else 16.sp
    val cornerRadius = if (isCompactWidth) 16.dp else 20.dp
    val padding = if (isCompactWidth) 10.dp else 14.dp

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White)
            .cornerRadius(cornerRadius)
            .padding(padding)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            Box(
                modifier = GlanceModifier
                    .size(planetSymbolSize)
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(if (isCompactWidth) 12.dp else 16.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentHour.symbol,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = planetSymbolFontSize
                    )
                )
            }

            Spacer(GlanceModifier.width(if (isCompactWidth) 8.dp else 14.dp))

            Column(modifier = GlanceModifier.fillMaxWidth()) {
                Text(
                    text = currentHour.planet,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFF1E293B)),
                        fontSize = planetNameFontSize,
                        fontWeight = FontWeight.Bold
                    )
                )
                if (!isCompactHeight) {
                    Spacer(GlanceModifier.height(2.dp))
                    Text(
                        text = currentHour.timeRange,
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF64748B)),
                            fontSize = timeRangeFontSize
                        )
                    )
                }
            }

            Box(
                modifier = GlanceModifier
                    .background(hourColor.copy(alpha = 0.12f))
                    .cornerRadius(if (isCompactWidth) 8.dp else 12.dp)
                    .padding(horizontal = if (isCompactWidth) 8.dp else 12.dp, vertical = if (isCompactWidth) 6.dp else 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = timeRemaining,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = countdownFontSize,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            if (!isCompactWidth) {
                Spacer(GlanceModifier.width(8.dp))
                Box(
                    modifier = GlanceModifier
                        .size(36.dp)
                        .background(Color(0xFFE2E8F0))
                        .cornerRadius(10.dp)
                        .clickable(onClick = actionRunCallback<RefreshWidgetAction>()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "⟳",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF475569)),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = GlanceModifier.padding(bottom = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DayRulerBadge(
    hoursData: PlanetaryHoursData,
    hourColor: Color,
    isCompactWidth: Boolean
) {
    val dateFormat = if (isCompactWidth) "EEE, MMM d" else "EEEE, MMM d"
    val fontSize = if (isCompactWidth) 12.sp else 14.sp
    val padding = if (isCompactWidth) 8.dp else 10.dp
    val horizontalPadding = if (isCompactWidth) 12.dp else 16.dp

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(hourColor.copy(alpha = 0.12f))
            .cornerRadius(if (isCompactWidth) 10.dp else 12.dp)
            .padding(horizontal = horizontalPadding, vertical = padding),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${hoursData.dayRuler} rules ${hoursData.date.format(DateTimeFormatter.ofPattern(dateFormat))}",
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = fontSize,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
fun PlanetTimeline(
    hours: List<PlanetaryHour>,
    currentHourIndex: Int,
    isCompactWidth: Boolean = false,
    isCompactHeight: Boolean = false
) {
    val planetSize = if (isCompactWidth) 28.dp else 36.dp
    val smallPlanetSize = if (isCompactWidth) 22.dp else 28.dp
    val planetFontSize = if (isCompactWidth) 14.sp else 18.sp
    val smallPlanetFontSize = if (isCompactWidth) 12.sp else 14.sp
    val timeFontSize = if (isCompactWidth) 10.sp else 11.sp
    val cornerRadius = if (isCompactWidth) 12.dp else 16.dp
    val padding = if (isCompactWidth) 8.dp else 10.dp

    val displayHours = if (isCompactWidth && hours.size > 3) {
        val currentIdx = currentHourIndex.coerceIn(0, hours.size - 1)
        val start = (currentIdx - 1).coerceAtLeast(0)
        val end = (currentIdx + 1).coerceAtMost(hours.size - 1)
        hours.subList(start, end + 1)
    } else {
        hours
    }

    val adjustedCurrentIndex = displayHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0)

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White)
            .cornerRadius(cornerRadius)
            .padding(horizontal = if (isCompactWidth) 8.dp else 12.dp, vertical = padding)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            displayHours.forEachIndexed { index, hour ->
                val isCurrent = index == adjustedCurrentIndex
                val hourColor = parseColor(hour.color)

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = GlanceModifier
                            .size(if (isCurrent) planetSize else smallPlanetSize)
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
                                color = ColorProvider(
                                    if (isCurrent) hourColor else Color(0xFF94A3B8)
                                ),
                                fontSize = if (isCurrent) planetFontSize else smallPlanetFontSize
                            )
                        )
                    }

                    Spacer(GlanceModifier.height(if (isCompactWidth) 2.dp else 4.dp))

                    Text(
                        text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
                        style = TextStyle(
                            color = ColorProvider(
                                if (isCurrent) Color(0xFF1E293B) else Color(0xFF94A3B8)
                            ),
                            fontSize = timeFontSize,
                            fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
                        )
                    )

                    if (isCurrent && !isCompactHeight) {
                        Spacer(GlanceModifier.height(if (isCompactWidth) 2.dp else 4.dp))
                        Box(
                            modifier = GlanceModifier
                                .width(if (isCompactWidth) 12.dp else 16.dp)
                                .height(4.dp)
                                .background(hourColor)
                                .cornerRadius(2.dp)
                        ) { }
                    }
                }

                if (index < displayHours.size - 1) {
                    Box(
                        modifier = GlanceModifier
                            .width(1.dp)
                            .height(if (isCompactWidth) 16.dp else 20.dp)
                            .background(Color(0xFFE2E8F0))
                    ) { }
                }
            }
        }
    }
}
