@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.service.VedicKutaService
import com.julesmeister.orbitandchill.service.KutaCriterion
import com.julesmeister.orbitandchill.service.VedicKutaResult

@Composable
fun VedicKutaContent(person1: Person, person2: Person) {
    val result = remember(person1.id, person2.id) {
        VedicKutaService.calculateKutaMatch(
            person1.birthDateTime, person1.timezone, person1.latitude, person1.longitude,
            person2.birthDateTime, person2.timezone, person2.latitude, person2.longitude
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Score card
        VedicScoreCard(result)

        // Individual criteria
        result.criteria.forEach { criterion ->
            KutaCriterionCard(criterion)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun VedicScoreCard(result: VedicKutaResult) {
    val scoreColor = when {
        result.totalScorePercent >= 80 -> Color(0xFF4CAF50)
        result.totalScorePercent >= 50 -> Color(0xFFFFA726)
        else -> Color(0xFFE53935)
    }
    val label = when {
        result.totalScorePercent >= 80 -> "Excellent Match!"
        result.totalScorePercent >= 65 -> "Good Match"
        result.totalScorePercent >= 50 -> "Average Match"
        else -> "Challenging Match"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier.size(100.dp).clip(CircleShape).background(scoreColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "${result.totalScorePercent}%",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = scoreColor
                    )
                    Text("/ 36", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Vedic Kuta Match", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                Spacer(Modifier.height(4.dp))
                val totalEarned = result.criteria.filter { it.maxPoints > 0 }.sumOf { it.earnedPoints }
                Text("$totalEarned / 36 points", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = scoreColor)
            }
        }
    }
}

@Composable
private fun KutaCriterionCard(criterion: KutaCriterion) {
    val natureColor = when (criterion.nature) {
        VedicEventNature.Good -> Color(0xFF4CAF50)
        VedicEventNature.Bad -> Color(0xFFE53935)
        else -> Color(0xFFFFA726)
    }

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
        onClick = { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(10.dp).clip(CircleShape).background(natureColor)
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(criterion.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        if (criterion.maxPoints > 0) {
                            Text("${criterion.earnedPoints}/${criterion.maxPoints}", style = MaterialTheme.typography.labelSmall, color = natureColor)
                        }
                    }
                }
                Text(criterion.nature.label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = natureColor)
            }

            Spacer(Modifier.height(4.dp))
            Text(criterion.description, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 2)

            if (expanded) {
                Spacer(Modifier.height(8.dp))
                if (criterion.maleInfo.isNotBlank()) {
                    Text("Him: ${criterion.maleInfo}", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
                if (criterion.femaleInfo.isNotBlank()) {
                    Text("Her: ${criterion.femaleInfo}", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }
        }
    }
}
