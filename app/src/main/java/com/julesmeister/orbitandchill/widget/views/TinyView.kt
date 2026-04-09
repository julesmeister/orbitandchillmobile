package com.julesmeister.orbitandchill.widget.views

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour

@Composable
fun TinyView(currentHour: PlanetaryHour, hourColor: Color, timeRemaining: String) {
    Column(
        modifier = GlanceModifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = currentHour.symbol,
            style = TextStyle(
                color = ColorProvider(hourColor),
                fontSize = 32.sp
            )
        )
        Text(
            text = timeRemaining,
            style = TextStyle(
                color = ColorProvider(Color(0xFF64748B)),
                fontSize = 11.sp
            )
        )
    }
}
