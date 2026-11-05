package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedItem

@Composable
fun BaziWesternMapping(baziChart: BaziChart) {
    AccentSectionCard(label = "Western Astrology Mapping", accent = OrbitAccent.Sky) {
        MappingItem(title = "Core Identity", text = baziChart.summary.dayMasterInterpretation, tint = OrbitAccent.Indigo)
        MappingItem(title = "Pillar Correspondence", text = baziChart.summary.pillarWesternMapping, tint = OrbitAccent.Sky)
        Text(
            text = "Note: Bazi pillars correspond to Sun, Moon, North Node, and Rising signs in Western astrology.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun MappingItem(title: String, text: String, tint: Color) {
    TintedItem(tint = tint) {
        Text(text = title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = tint)
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}