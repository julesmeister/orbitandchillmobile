package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
import com.julesmeister.orbitandchill.widget.common.CosmicCardBg
import com.julesmeister.orbitandchill.widget.common.CosmicCardBgLight
import com.julesmeister.orbitandchill.widget.common.CosmicDayRulerBadge
import com.julesmeister.orbitandchill.widget.common.CosmicProgressBar
import com.julesmeister.orbitandchill.widget.common.CosmicSurfaceLight
import com.julesmeister.orbitandchill.widget.common.CosmicTextPrimary
import com.julesmeister.orbitandchill.widget.common.CosmicTextSecondary
import com.julesmeister.orbitandchill.widget.common.CosmicTextTertiary
import com.julesmeister.orbitandchill.widget.common.WidgetDimensions
import com.julesmeister.orbitandchill.widget.common.WidgetSizes
import com.julesmeister.orbitandchill.widget.common.WidgetTier
import com.julesmeister.orbitandchill.widget.common.calculateProgress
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
    val s = WidgetSizes.forTier(WidgetTier.LARGE)

    Column(
        modifier = GlanceModifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        LargeCosmicMainSection(currentHour, hourColor, timeRemaining, hoursData, s)

        Spacer(GlanceModifier.height(s.sectionGap))

        if (extendedHours.isNotEmpty()) {
            LargeCosmicTimeline(extendedHours, extendedHours.indexOfFirst { it.isCurrent }.coerceAtLeast(0), s)
        }

        Spacer(GlanceModifier.height(s.sectionGap))

        LargeCosmicDayInfo(hoursData, hourColor)
    }
}

@Composable
private fun LargeCosmicMainSection(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData,
    s: WidgetDimensions
) {
    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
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
                    style = TextStyle(color = ColorProvider(hourColor), fontSize = s.planetIconFont, fontWeight = FontWeight.Bold)
                )
            }

            Spacer(GlanceModifier.width(s.iconToTextGap))

            Column(modifier = GlanceModifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currentHour.planet,
                        style = TextStyle(
                            color = ColorProvider(CosmicTextPrimary),
                            fontSize = s.planetName,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(GlanceModifier.width(5.dp))
                    Text(
                        text = if (currentHour.isDayHour) "☀ Day" else "☾ Night",
                        style = TextStyle(
                            color = ColorProvider(
                                if (currentHour.isDayHour) Color(0xFFFFD700) else Color(0xFFC0C0C0)
                            ),
                            fontSize = s.dayNightIcon
                        )
                    )
                }
                Spacer(GlanceModifier.height(s.innerGap))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currentHour.timeRange,
                        style = TextStyle(
                            color = ColorProvider(CosmicTextSecondary),
                            fontSize = s.secondaryText
                        )
                    )
                    Spacer(GlanceModifier.width(5.dp))
                    Text(
                        text = "Hour ${currentHour.hour} of 24",
                        style = TextStyle(
                            color = ColorProvider(CosmicTextTertiary),
                            fontSize = s.tertiaryText
                        )
                    )
                }

                Spacer(GlanceModifier.height(s.innerGap + 2.dp))

                CosmicProgressBar(
                    progressFraction = calculateProgress(currentHour),
                    hourColor = hourColor,
                    height = s.progressBarHeight
                )

                Spacer(GlanceModifier.height(s.innerGap))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${hoursData.dayRuler} rules today",
                        style = TextStyle(
                            color = ColorProvider(CosmicTextTertiary),
                            fontSize = s.tertiaryText
                        )
                    )
                }
            }

            Spacer(GlanceModifier.width(8.dp))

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

            Spacer(GlanceModifier.width(6.dp))

            Box(
                modifier = GlanceModifier
                    .size(s.refreshIconSize)
                    .background(CosmicCardBgLight)
                    .cornerRadius(7.dp)
                    .clickable(onClick = actionRunCallback<RefreshWidgetAction>()),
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
}

@Composable
private fun LargeCosmicTimeline(hours: List<PlanetaryHour>, currentHourIndex: Int, s: WidgetDimensions) {
    val midPoint = (hours.size + 1) / 2
    val firstRow = hours.take(midPoint)
    val secondRow = hours.drop(midPoint)

    Box(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(CosmicCardBg)
            .cornerRadius(s.timelineCorner)
            .padding(horizontal = s.timelinePadding, vertical = s.timelinePadding)
    ) {
        Column(modifier = GlanceModifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = GlanceModifier.fillMaxWidth()
            ) {
                firstRow.forEachIndexed { index, hour ->
                    LargeCosmicTimelineGridItem(hour, index, currentHourIndex, s)
                    if (index < firstRow.size - 1) {
                        Spacer(GlanceModifier.width(3.dp))
                    }
                }
            }

            if (secondRow.isNotEmpty()) {
                Spacer(GlanceModifier.height(s.sectionGap))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = GlanceModifier.fillMaxWidth()
                ) {
                    secondRow.forEachIndexed { index, hour ->
                        LargeCosmicTimelineGridItem(hour, index + midPoint, currentHourIndex, s)
                        if (index < secondRow.size - 1) {
                            Spacer(GlanceModifier.width(3.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LargeCosmicTimelineGridItem(hour: PlanetaryHour, index: Int, currentHourIndex: Int, s: WidgetDimensions) {
    val isCurrent = index == currentHourIndex
    val isPast = index < currentHourIndex
    val hourColor = parseColor(hour.color)

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = GlanceModifier
                .size(if (isCurrent) s.timelineDotCurrent else s.timelineDotOther)
                .background(
                    when {
                        isCurrent -> hourColor.copy(alpha = 0.25f)
                        isPast -> CosmicSurfaceLight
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

        Spacer(GlanceModifier.height(s.innerGap))

        Text(
            text = hour.startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
            style = TextStyle(
                color = ColorProvider(if (isCurrent) CosmicTextPrimary else CosmicTextTertiary),
                fontSize = s.timelineTimeFont,
                fontWeight = if (isCurrent) FontWeight.Medium else FontWeight.Normal
            )
        )

        if (isCurrent) {
            Spacer(GlanceModifier.height(s.innerGap))
            CosmicProgressBar(
                progressFraction = calculateProgress(hour),
                hourColor = hourColor,
                height = s.timelineIndicatorHeight,
                cornerRadius = 1.dp
            )
        }
    }
}

@Composable
private fun LargeCosmicDayInfo(hoursData: PlanetaryHoursData, hourColor: Color) {
    CosmicDayRulerBadge(hoursData, hourColor, isCompactWidth = false)
}