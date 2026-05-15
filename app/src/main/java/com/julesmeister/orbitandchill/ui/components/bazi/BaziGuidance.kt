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
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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

@Composable
fun BaziGuidance(baziChart: BaziChart) {
    val summary = baziChart.summary
    val advice = com.julesmeister.orbitandchill.service.bazi.BaziInterpretations.getActionableAdvice(baziChart.dayMasterElement, summary.dominantElement, summary.weakElement)
    val strengthText = advice.substringAfter("USE YOUR STRENGTH: ").substringBefore(" $")
    val avoidRaw = advice.substringAfter("AVOID: ").substringBefore(" $")
    val avoidItems = avoidRaw.split(",").map { it.trim() }.filter { it.isNotBlank() }
    val developText = advice.substringAfter("DEVELOP: ")

    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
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

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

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
                    Text(text = strengthText, style = MaterialTheme.typography.bodySmall)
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
                    avoidItems.forEach { item ->
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "\u2022",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(top = 1.dp)
                            )
                            Text(text = item.replaceFirstChar { it.uppercaseChar() }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                        icon = Icons.Default.TrendingUp,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(text = developText, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
