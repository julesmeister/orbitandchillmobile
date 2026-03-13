package com.julesmeister.orbitandchill.ui.components.lifeguidance

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CombinedInterpretationService

/**
 * Business Category View - Shows all planets with business guidance
 * NO placement headers - just actionable items with FREQUENCY SCORING!
 */
@Composable
internal fun BusinessCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "Business & Career Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    // Collect ALL career fields and business ideas with frequency counting
    val careerFieldFrequency = mutableMapOf<String, Int>()
    val businessIdeaFrequency = mutableMapOf<String, Int>()

    planets.forEach { planet ->
        val attrs = CombinedInterpretationService.getPlacementAttributes(
            planet.name.lowercase(),
            planet.sign.lowercase(),
            planet.house
        )

        if (attrs != null) {
            // Count frequency of each career field
            attrs.careerFields.forEach { field ->
                careerFieldFrequency[field] = (careerFieldFrequency[field] ?: 0) + 1
            }
            // Count frequency of each business idea
            attrs.businessIdeas.forEach { idea ->
                businessIdeaFrequency[idea] = (businessIdeaFrequency[idea] ?: 0) + 1
            }
        }
    }

    // Show Career Fields (sorted by frequency - highest first)
    if (careerFieldFrequency.isNotEmpty()) {
        FrequencyScoredCard(
            title = "Suitable Career Fields",
            entries = careerFieldFrequency
        )
    }

    // Show Business Ideas (sorted by frequency - highest first)
    if (businessIdeaFrequency.isNotEmpty()) {
        FrequencyScoredCard(
            title = "Business Ideas You'd Excel At",
            entries = businessIdeaFrequency
        )
    }

    // Show message if no data
    if (careerFieldFrequency.isEmpty() && businessIdeaFrequency.isEmpty()) {
        PlaceholderText("Business guidance coming soon for your placements")
    }
}

/**
 * Reusable card that displays items sorted by frequency with star ratings
 */
@Composable
internal fun FrequencyScoredCard(
    title: String,
    entries: Map<String, Int>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            entries.entries
                .sortedByDescending { it.value }
                .forEach { (item, count) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "\u2022 $item",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "\u2B50".repeat(count) + " ($count)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
        }
    }
}

/**
 * Placeholder text for categories that are coming soon
 */
@Composable
internal fun PlaceholderText(message: String) {
    Text(
        text = message,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
    )
}
