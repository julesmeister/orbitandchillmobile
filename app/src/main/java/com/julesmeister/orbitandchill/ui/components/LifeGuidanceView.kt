package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CombinedInterpretationService

/**
 * Life Guidance View - Shows practical applications across life areas
 * Organized by CATEGORY tabs (Business, Love, Hobbies, etc.) with planets listed inside each
 */
@Composable
fun LifeGuidanceView(
    planets: List<PlanetPosition>
) {
    var selectedCategoryTab by remember { mutableStateOf(0) }
    val categoryTabs = listOf("💼 Business", "❤️ Love", "💰 Money", "🎨 Hobbies", "🏋️ Health")

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Category tabs (split button style)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(48.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            categoryTabs.forEachIndexed { index, title ->
                Surface(
                    onClick = { selectedCategoryTab = index },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(
                        topStart = if (index == 0) 16.dp else 4.dp,
                        bottomStart = if (index == 0) 16.dp else 4.dp,
                        topEnd = if (index == categoryTabs.size - 1) 16.dp else 4.dp,
                        bottomEnd = if (index == categoryTabs.size - 1) 16.dp else 4.dp
                    ),
                    color = if (selectedCategoryTab == index)
                        MaterialTheme.colorScheme.secondaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selectedCategoryTab == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedCategoryTab == index)
                                MaterialTheme.colorScheme.onSecondaryContainer
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Content for selected category
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            when (selectedCategoryTab) {
                0 -> BusinessCategoryView(planets)
                1 -> LoveCategoryView(planets)
                2 -> MoneyCategoryView(planets)
                3 -> HobbiesCategoryView(planets)
                4 -> HealthCategoryView(planets)
            }
        }
    }
}

/**
 * Business Category View - Shows all planets with business guidance
 * NO placement headers - just actionable items with FREQUENCY SCORING!
 */
@Composable
private fun BusinessCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "💼 Business & Career Guidance",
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
                    text = "Suitable Career Fields",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                // Sort by frequency (highest first), then display with stars
                careerFieldFrequency.entries
                    .sortedByDescending { it.value }
                    .forEach { (field, count) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "• $field",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "${"⭐".repeat(count)} ($count)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
            }
        }
    }

    // Show Business Ideas (sorted by frequency - highest first)
    if (businessIdeaFrequency.isNotEmpty()) {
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
                    text = "Business Ideas You'd Excel At",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                // Sort by frequency (highest first), then display with stars
                businessIdeaFrequency.entries
                    .sortedByDescending { it.value }
                    .forEach { (idea, count) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "• $idea",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "${"⭐".repeat(count)} ($count)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
            }
        }
    }

    // Show message if no data
    if (careerFieldFrequency.isEmpty() && businessIdeaFrequency.isEmpty()) {
        Text(
            text = "⏳ Business guidance coming soon for your placements",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
        )
    }
}

/**
 * Love Category View - Shows all planets with love guidance
 * NO placement headers - just actionable items!
 */
@Composable
private fun LoveCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "❤️ Love & Relationship Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    // Collect ALL love-related attributes from ALL placements
    val allLoveStyles = mutableListOf<String>()
    val allRomanticNeeds = mutableListOf<String>()
    val allIdealPartnerTraits = mutableListOf<String>()
    val allDealbreakers = mutableListOf<String>()

    planets.forEach { planet ->
        val attrs = CombinedInterpretationService.getPlacementAttributes(
            planet.name.lowercase(),
            planet.sign.lowercase(),
            planet.house
        )

        if (attrs != null) {
            if (attrs.loveStyle.isNotEmpty()) allLoveStyles.add(attrs.loveStyle)
            allRomanticNeeds.addAll(attrs.romanticNeeds)
            allIdealPartnerTraits.addAll(attrs.idealPartnerTraits)
            allDealbreakers.addAll(attrs.dealbreakers)
        }
    }

    // Show Your Love Style
    if (allLoveStyles.isNotEmpty()) {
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
                    text = "Your Love Style",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                allLoveStyles.forEach { style ->
                    Text(
                        text = "• $style",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }

    // Show Your Romantic Needs
    if (allRomanticNeeds.isNotEmpty()) {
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
                    text = "Your Romantic Needs",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                allRomanticNeeds.distinct().forEach { need ->
                    Text(
                        text = "• $need",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }

    // Show Ideal Partner Traits
    if (allIdealPartnerTraits.isNotEmpty()) {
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
                    text = "Ideal Partner Traits",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                allIdealPartnerTraits.distinct().forEach { trait ->
                    Text(
                        text = "• $trait",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }

    // Show Dealbreakers
    if (allDealbreakers.isNotEmpty()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.errorContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "⚠️ Dealbreakers",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                allDealbreakers.distinct().forEach { dealbreaker ->
                    Text(
                        text = "• $dealbreaker",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }

    // Show message if no data
    if (allLoveStyles.isEmpty() && allRomanticNeeds.isEmpty() &&
        allIdealPartnerTraits.isEmpty() && allDealbreakers.isEmpty()) {
        Text(
            text = "⏳ Love guidance coming soon for your placements",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
        )
    }
}

/**
 * Money Category View - Shows all planets with money guidance
 */
@Composable
private fun MoneyCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "💰 Money & Finances Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    Text(
        text = "⏳ Coming soon - financial guidance for your placements",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
    )
}

/**
 * Hobbies Category View - Shows all planets with hobby guidance
 */
@Composable
private fun HobbiesCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "🎨 Hobbies & Interests Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    Text(
        text = "⏳ Coming soon - hobby suggestions for your placements",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
    )
}

/**
 * Health Category View - Shows all planets with health guidance
 */
@Composable
private fun HealthCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "🏋️ Health & Wellness Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    Text(
        text = "⏳ Coming soon - health guidance for your placements",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
    )
}