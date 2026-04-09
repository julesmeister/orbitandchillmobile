package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData

@Composable
fun TinyView(
    currentHour: PlanetaryHour,
    hourColor: Color,
    timeRemaining: String,
    hoursData: PlanetaryHoursData
) {
    // Optimized for 89x109dp (1x2 cells) - Samsung One UI fixed size
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Planet symbol (most prominent)
        Text(
            text = currentHour.symbol,
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(GlanceModifier.height(2.dp))

        // Planet name
        Text(
            text = currentHour.planet,
            style = TextStyle(
                color = ColorProvider(Color(0xFF1E293B)),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        )

        Spacer(GlanceModifier.height(2.dp))

        // Time remaining
        Text(
            text = timeRemaining,
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(GlanceModifier.height(4.dp))

        // Day ruler indicator (compact badge)
        Box(
            modifier = GlanceModifier
                .background(hourColor.copy(alpha = 0.15f))
                .padding(horizontal = 6.dp, vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${hoursData.dayRuler.first()} rules",
                style = TextStyle(
                    color = ColorProvider(hourColor),
                    fontSize = 8.sp
                )
            )
        }
    }
}
