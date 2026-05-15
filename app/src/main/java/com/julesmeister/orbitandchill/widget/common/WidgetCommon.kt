package com.julesmeister.orbitandchill.widget.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
import com.julesmeister.orbitandchill.widget.parseColor
import java.time.format.DateTimeFormatter

val CosmicSurface = Color(0xFF0F1729)
val CosmicSurfaceLight = Color(0xFF1A2744)
val CosmicCardBg = Color(0xFF1E2D4A)
val CosmicCardBgLight = Color(0xFF263B5E)
val CosmicTextPrimary = Color(0xFFF1F5F9)
val CosmicTextSecondary = Color(0xFF94A3B8)
val CosmicTextTertiary = Color(0xFF64748B)
val CosmicDivider = Color(0xFF2A3F63)
val CosmicBorder = Color(0xFF334D6E)

enum class WidgetSizeMode {
    TINY,
    COMPACT,
    MEDIUM,
    WIDE,
    LARGE
}

@Composable
fun EmptyState(sizeMode: WidgetSizeMode) {
    val s = WidgetSizes.forTier(
        when (sizeMode) {
            WidgetSizeMode.TINY -> WidgetTier.TINY
            WidgetSizeMode.COMPACT -> WidgetTier.COMPACT
            WidgetSizeMode.WIDE -> WidgetTier.WIDE
            WidgetSizeMode.MEDIUM -> WidgetTier.MEDIUM
            WidgetSizeMode.LARGE -> WidgetTier.LARGE
        }
    )
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(CosmicCardBg)
            .cornerRadius(s.cardCorner)
            .padding(s.cardPadding + 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "☿",
                style = TextStyle(
                    color = ColorProvider(CosmicTextSecondary),
                    fontSize = s.planetIconFont
                )
            )
            Spacer(GlanceModifier.height(s.sectionGap))
            Text(
                text = if (sizeMode == WidgetSizeMode.TINY) "Tap" else "Tap to load planetary hours",
                style = TextStyle(
                    color = ColorProvider(CosmicTextSecondary),
                    fontSize = s.secondaryText
                )
            )
        }
    }
}

@Composable
fun ErrorState(sizeMode: WidgetSizeMode) {
    val s = WidgetSizes.forTier(
        when (sizeMode) {
            WidgetSizeMode.TINY -> WidgetTier.TINY
            WidgetSizeMode.COMPACT -> WidgetTier.COMPACT
            WidgetSizeMode.WIDE -> WidgetTier.WIDE
            WidgetSizeMode.MEDIUM -> WidgetTier.MEDIUM
            WidgetSizeMode.LARGE -> WidgetTier.LARGE
        }
    )
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(CosmicCardBg)
            .cornerRadius(s.cardCorner)
            .padding(s.cardPadding + 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (sizeMode == WidgetSizeMode.TINY) "—" else "Unable to calculate",
                style = TextStyle(
                    color = ColorProvider(CosmicTextSecondary),
                    fontSize = s.planetName
                )
            )
        }
    }
}

@Composable
fun CosmicPlanetCard(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData,
    isCompactWidth: Boolean,
    isCompactHeight: Boolean,
    showRefresh: Boolean = true
) {
    val tier = if (isCompactWidth) WidgetTier.COMPACT else WidgetTier.WIDE
    val s = WidgetSizes.forTier(tier)

    val progressFraction = calculateProgress(currentHour)

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(CosmicCardBg)
            .cornerRadius(s.cardCorner)
            .padding(s.cardPadding)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            Box(
                modifier = GlanceModifier
                    .size(s.planetIconBox)
                    .background(hourColor.copy(alpha = 0.2f))
                    .cornerRadius(s.cardCorner)
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentHour.symbol,
                    style = TextStyle(
                        color = ColorProvider(hourColor),
                        fontSize = s.planetIconFont,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(GlanceModifier.width(s.iconToTextGap))

            Column(modifier = GlanceModifier.fillMaxWidth()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    Column(modifier = GlanceModifier.fillMaxWidth()) {
                        Text(
                            text = currentHour.planet,
                            style = TextStyle(
                                color = ColorProvider(CosmicTextPrimary),
                                fontSize = s.planetName,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        if (!isCompactHeight) {
                            Spacer(GlanceModifier.height(s.innerGap))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (currentHour.isDayHour) "☀" else "☾",
                                    style = TextStyle(
                                        color = ColorProvider(
                                            if (currentHour.isDayHour) Color(0xFFFFD700) else Color(0xFFC0C0C0)
                                        ),
                                        fontSize = s.dayNightIcon
                                    )
                                )
                                Spacer(GlanceModifier.width(4.dp))
                                Text(
                                    text = currentHour.timeRange,
                                    style = TextStyle(
                                        color = ColorProvider(CosmicTextSecondary),
                                        fontSize = s.secondaryText
                                    )
                                )
                                Spacer(GlanceModifier.width(5.dp))
                                Text(
                                    text = "Hour ${currentHour.hour}",
                                    style = TextStyle(
                                        color = ColorProvider(CosmicTextTertiary),
                                        fontSize = s.tertiaryText
                                    )
                                )
                            }
                        }
                    }

                    Box(
                        modifier = GlanceModifier
                            .background(hourColor.copy(alpha = 0.2f))
                            .cornerRadius(s.countdownCorner)
                            .padding(horizontal = s.countdownPaddingH, vertical = s.countdownPaddingV),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = timeRemaining,
                            style = TextStyle(
                                color = ColorProvider(hourColor),
                                fontSize = s.countdownFont,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    if (showRefresh && !isCompactWidth) {
                        Spacer(GlanceModifier.width(6.dp))
                        Box(
                            modifier = GlanceModifier
                                .size(s.refreshIconSize)
                                .background(CosmicCardBgLight)
                                .cornerRadius(7.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "⟳",
                                style = TextStyle(
                                    color = ColorProvider(CosmicTextSecondary),
                                    fontSize = s.refreshIconFont,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }

                if (!isCompactHeight) {
                    Spacer(GlanceModifier.height(s.innerGap + 2.dp))
                    CosmicProgressBar(progressFraction, hourColor, height = s.progressBarHeight)
                }
            }
        }
    }
}

@Composable
fun CosmicProgressBar(
    progressFraction: Float,
    hourColor: Color,
    height: androidx.compose.ui.unit.Dp = 2.dp,
    cornerRadius: androidx.compose.ui.unit.Dp = 1.dp
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = GlanceModifier.fillMaxWidth()
    ) {
        Box(
            modifier = GlanceModifier
                .fillMaxWidth()
                .height(height)
                .background(CosmicSurfaceLight)
                .cornerRadius(cornerRadius),
            contentAlignment = Alignment.Center
        ) {
            if (progressFraction > 0.02f) {
                Row(modifier = GlanceModifier.fillMaxWidth()) {
                    Box(
                        modifier = GlanceModifier
                            .height(height)
                            .background(hourColor)
                            .cornerRadius(cornerRadius)
                    ) {}
                }
            }
        }
    }
}

@Composable
fun CosmicDayRulerBadge(
    hoursData: PlanetaryHoursData,
    hourColor: Color,
    isCompactWidth: Boolean
) {
    val tier = if (isCompactWidth) WidgetTier.COMPACT else WidgetTier.WIDE
    val s = WidgetSizes.forTier(tier)

    val dateFormat = if (isCompactWidth) "EEE, MMM d" else "EEEE, MMM d"

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(CosmicCardBg)
            .cornerRadius(s.dayRulerCorner)
            .padding(horizontal = s.dayRulerPaddingH, vertical = s.dayRulerPaddingV + 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "✦",
                style = TextStyle(
                    color = ColorProvider(hourColor),
                    fontSize = s.dayRulerStarFont
                )
            )
            Spacer(GlanceModifier.width(4.dp))
            Text(
                text = "${hoursData.dayRuler} rules ${hoursData.date.format(DateTimeFormatter.ofPattern(dateFormat))}",
                style = TextStyle(
                    color = ColorProvider(hourColor),
                    fontSize = s.dayRulerFont,
                    fontWeight = FontWeight.Medium
                )
            )
            Spacer(GlanceModifier.width(4.dp))
            Text(
                text = "✦",
                style = TextStyle(
                    color = ColorProvider(hourColor),
                    fontSize = s.dayRulerStarFont
                )
            )
        }
    }
}

@Composable
fun CosmicTimeline(
    hours: List<PlanetaryHour>,
    currentHourIndex: Int,
    isCompactWidth: Boolean = false,
    isCompactHeight: Boolean = false
) {
    val tier = if (isCompactWidth) WidgetTier.COMPACT else WidgetTier.WIDE
    val s = WidgetSizes.forTier(tier)

    val displayHours = if (isCompactWidth && hours.size > 4) {
        val currentIdx = currentHourIndex.coerceIn(0, hours.size - 1)
        val start = (currentIdx - 1).coerceAtLeast(0)
        val end = (currentIdx + 2).coerceAtMost(hours.size - 1)
        hours.subList(start, end + 1)
    } else {
        hours
    }

    val adjustedCurrentIndex = displayHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0)

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(CosmicCardBg)
            .cornerRadius(s.timelineCorner)
            .padding(horizontal = s.timelinePadding, vertical = s.timelinePadding)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            displayHours.forEachIndexed { index, hour ->
                val isCurrent = index == adjustedCurrentIndex
                val isPast = index < adjustedCurrentIndex
                CosmicTimelineDot(hour, isCurrent, isPast, isCompactWidth, isCompactHeight)

                if (index < displayHours.size - 1) {
                    val nextIsPast = (index + 1) < adjustedCurrentIndex
                    CosmicTimelineConnector(isCurrent || nextIsPast, isCompactWidth)
                }
            }
        }
    }
}

@Composable
fun CosmicTimelineDot(
    hour: PlanetaryHour,
    isCurrent: Boolean,
    isPast: Boolean,
    isCompactWidth: Boolean,
    isCompactHeight: Boolean
) {
    val tier = if (isCompactWidth) WidgetTier.COMPACT else WidgetTier.WIDE
    val s = WidgetSizes.forTier(tier)
    val hourColor = parseColor(hour.color)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = GlanceModifier.fillMaxWidth()
    ) {
        Box(
            modifier = GlanceModifier
                .size(if (isCurrent) s.timelineDotCurrent else s.timelineDotOther)
                .background(
                    when {
                        isCurrent -> hourColor.copy(alpha = 0.25f)
                        isPast -> CosmicCardBgLight
                        else -> CosmicSurfaceLight
                    }
                )
                .cornerRadius(if (isCurrent) (s.timelineDotCurrent.value / 3).dp else (s.timelineDotOther.value / 3).dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = hour.symbol,
                style = TextStyle(
                    color = ColorProvider(
                        when {
                            isCurrent -> hourColor
                            isPast -> CosmicTextTertiary
                            else -> CosmicTextSecondary
                        }
                    ),
                    fontSize = if (isCurrent) s.timelineFontCurrent else s.timelineFontOther,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal
                )
            )
        }

        if (!isCompactHeight) {
            Spacer(GlanceModifier.height(s.innerGap))

            Text(
                text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
                style = TextStyle(
                    color = ColorProvider(
                        when {
                            isCurrent -> CosmicTextPrimary
                            isPast -> CosmicTextTertiary
                            else -> CosmicTextSecondary
                        }
                    ),
                    fontSize = s.timelineTimeFont,
                    fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
                )
            )
        }

        if (isCurrent && !isCompactHeight) {
            Spacer(GlanceModifier.height(s.innerGap))
            Box(
                modifier = GlanceModifier
                    .width(s.timelineIndicatorWidth)
                    .height(s.timelineIndicatorHeight)
                    .background(hourColor)
                    .cornerRadius(1.dp)
            ) { }
        }
    }
}

@Composable
fun CosmicTimelineConnector(
    isActive: Boolean,
    isCompactWidth: Boolean
) {
    Box(
        modifier = GlanceModifier
            .height(2.dp)
            .background(
                if (isActive) CosmicCardBgLight else CosmicSurfaceLight
            )
            .cornerRadius(1.dp)
    ) { }
}

fun calculateProgress(currentHour: PlanetaryHour): Float {
    val now = java.time.LocalDateTime.now()
    val totalMinutes = java.time.Duration.between(currentHour.startTime, currentHour.endTime).toMinutes().toFloat()
    val elapsedMinutes = java.time.Duration.between(currentHour.startTime, now).toMinutes().toFloat()
    return if (totalMinutes > 0) (elapsedMinutes / totalMinutes).coerceIn(0f, 1f) else 0f
}