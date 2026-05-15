package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.widget.common.CosmicCardBg
import com.julesmeister.orbitandchill.widget.common.CosmicProgressBar
import com.julesmeister.orbitandchill.widget.common.CosmicTextPrimary
import com.julesmeister.orbitandchill.widget.common.CosmicTextTertiary
import com.julesmeister.orbitandchill.widget.common.WidgetSizes
import com.julesmeister.orbitandchill.widget.common.WidgetTier
import com.julesmeister.orbitandchill.widget.common.calculateProgress

@Composable
fun TinyView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    val s = WidgetSizes.forTier(WidgetTier.TINY)

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(CosmicCardBg)
            .cornerRadius(s.cardCorner)
            .padding(s.cardPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = GlanceModifier
                .fillMaxWidth()
                .background(hourColor.copy(alpha = 0.15f))
                .cornerRadius(s.countdownCorner)
                .padding(vertical = s.innerGap + 2.dp),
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

        Spacer(GlanceModifier.height(s.sectionGap))

        Text(
            text = currentHour.planet,
            style = TextStyle(
                color = ColorProvider(CosmicTextPrimary),
                fontSize = s.planetName,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(GlanceModifier.height(s.innerGap))

        Text(
            text = timeRemaining,
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = s.countdownFont,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(GlanceModifier.height(s.innerGap))

        Text(
            text = if (currentHour.isDayHour) "☀ Day" else "☾ Night",
            style = TextStyle(
                color = ColorProvider(
                    if (currentHour.isDayHour) Color(0xFFFFD700) else Color(0xFFC0C0C0)
                ),
                fontSize = s.dayNightIcon
            )
        )

        Spacer(GlanceModifier.height(s.sectionGap))

        CosmicProgressBar(
            progressFraction = calculateProgress(currentHour),
            hourColor = hourColor,
            height = s.progressBarHeight,
            cornerRadius = 1.dp
        )

        Spacer(GlanceModifier.height(s.sectionGap))

        Box(
            modifier = GlanceModifier
                .background(hourColor.copy(alpha = 0.12f))
                .cornerRadius(s.countdownCorner)
                .padding(horizontal = s.countdownPaddingH, vertical = s.innerGap),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${hoursData.dayRuler.first()} rules",
                style = TextStyle(
                    color = ColorProvider(hourColor),
                    fontSize = s.tertiaryText,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}