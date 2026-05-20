package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

@Composable
fun BaziWesternMapping(baziChart: BaziChart) {
    Card(colors = CardDefaults.cardColors(containerColor = OrbitCardBg)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Western Astrology Mapping", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Core Identity", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(text = baziChart.summary.dayMasterInterpretation, style = MaterialTheme.typography.bodyMedium)
            }
            
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Pillar Correspondence", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(text = baziChart.summary.pillarWesternMapping, style = MaterialTheme.typography.bodyMedium)
            }
            
            Text(
                text = "Note: Bazi pillars correspond to Sun, Moon, North Node, and Rising signs in Western astrology.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}