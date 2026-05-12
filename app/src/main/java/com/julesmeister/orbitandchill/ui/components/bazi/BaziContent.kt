package com.julesmeister.orbitandchill.ui.components.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Element

/**
 * Bazi (Four Pillars) Content Display
 */
@Composable
fun BaziContent(
    baziChart: BaziChart
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Text(
            text = "Four Pillars of Destiny",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        // Day Master Summary
        DayMasterCard(baziChart)

        // Four Pillars Chart
        FourPillarsChart(baziChart)

        // Element Analysis
        ElementAnalysisCard(baziChart)
    }
}

@Composable
private fun DayMasterCard(baziChart: BaziChart) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Day Master",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = baziChart.dayMaster,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = baziChart.dayMasterElement.chinese,
                        style = MaterialTheme.typography.titleLarge,
                        color = baziChart.dayMasterElement.color
                    )
                    Text(
                        text = baziChart.dayMasterElement.name.lowercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
private fun FourPillarsChart(baziChart: BaziChart) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Four Pillars",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            // Column headers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("Year", "Month", "Day", "Hour").forEach { header ->
                    Text(
                        text = header,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Pillar row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                val pillars = listOf(
                    baziChart.yearPillar,
                    baziChart.monthPillar,
                    baziChart.dayPillar,
                    baziChart.hourPillar
                )
                
                pillars.forEach { pillar ->
                    PillarCell(
                        pillar = pillar,
                        isDayMaster = pillar == baziChart.dayPillar,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun PillarCell(
    pillar: com.julesmeister.orbitandchill.data.Pillar,
    isDayMaster: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (isDayMaster) 
                    MaterialTheme.colorScheme.primaryContainer
                else 
                    MaterialTheme.colorScheme.surfaceVariant
            )
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Branch (Earthly Branch) - larger
        Text(
            text = pillar.branch.chinese,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = pillar.branchElement.color
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        // Stem (Heavenly Stem) - smaller
        Text(
            text = pillar.stem.chinese,
            style = MaterialTheme.typography.titleMedium,
            color = pillar.stemElement.color
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        // Element indicator
        Text(
            text = pillar.stemElement.chinese,
            style = MaterialTheme.typography.labelSmall,
            color = pillar.stemElement.color.copy(alpha = 0.8f)
        )
    }
}

@Composable
private fun ElementAnalysisCard(baziChart: BaziChart) {
    val summary = baziChart.summary
    
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Element Analysis",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Text(
                text = "Season: ${summary.season}",
                style = MaterialTheme.typography.bodyMedium
            )
            
            // Element balance bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                summary.elementBalance.forEach { (element, count) ->
                    val weight = (count * 20).coerceIn(5, 100)
                    Box(
                        modifier = Modifier
                            .weight(weight.toFloat())
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(4.dp))
                            .background(element.color)
                    )
                }
            }
            
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                summary.elementBalance.forEach { (element, count) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = element.chinese,
                            style = MaterialTheme.typography.labelMedium,
                            color = element.color,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$count",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            
            // Dominant/Weak elements
            if (summary.dominantElement != null && summary.weakElement != null) {
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Strongest",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${summary.dominantElement!!.chinese} ${summary.dominantElement!!.name}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = summary.dominantElement.color,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Weakest",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${summary.weakElement!!.chinese} ${summary.weakElement!!.name}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = summary.weakElement.color,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}