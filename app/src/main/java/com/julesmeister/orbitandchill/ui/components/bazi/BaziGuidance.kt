package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

@Composable
fun BaziGuidance(baziChart: BaziChart) {
    val summary = baziChart.summary
    val advice = summary.actionableAdvice

    Card(colors = CardDefaults.cardColors(containerColor = OrbitCardBg)) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(text = "Guidance & Advice", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OrbitTonalBadge(
                    text = "Life Stage",
                    icon = Icons.Default.Psychology,
                    color = Color(0xFF6366F1)
                )
                Text(text = summary.lifeStageGuidance, style = MaterialTheme.typography.bodyMedium)
            }

            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)

            OrbitTonalBadge(
                text = "Actionable Advice",
                icon = Icons.Default.AutoAwesome,
                color = Color(0xFFEC4899)
            )

            Surface(
                color = Color(0xFF22C55E).copy(alpha = 0.08f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OrbitTonalBadge(
                        text = "DO",
                        icon = Icons.Default.CheckCircle,
                        color = Color(0xFF22C55E)
                    )
                    Text(text = advice.strength, style = MaterialTheme.typography.bodySmall)
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OrbitTonalBadge(
                        text = "AVOID",
                        icon = Icons.Default.WarningAmber,
                        color = MaterialTheme.colorScheme.error
                    )
                    advice.avoidItems.forEach { item ->
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "\u2022",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(top = 1.dp)
                            )
                            Text(text = item, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OrbitTonalBadge(
                        text = "GROW",
                        icon = Icons.AutoMirrored.Filled.TrendingUp,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(text = advice.develop, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
