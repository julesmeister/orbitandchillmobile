package com.julesmeister.orbitandchill.ui.components.lifeguidance

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CombinedInterpretationService

/**
 * Love Category View - Shows all planets with love guidance
 * NO placement headers - just actionable items!
 */
@Composable
internal fun LoveCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "Love & Relationship Guidance",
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
        LoveAttributeCard(
            title = "Your Love Style",
            items = allLoveStyles
        )
    }

    // Show Your Romantic Needs
    if (allRomanticNeeds.isNotEmpty()) {
        LoveAttributeCard(
            title = "Your Romantic Needs",
            items = allRomanticNeeds.distinct()
        )
    }

    // Show Ideal Partner Traits
    if (allIdealPartnerTraits.isNotEmpty()) {
        LoveAttributeCard(
            title = "Ideal Partner Traits",
            items = allIdealPartnerTraits.distinct()
        )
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
                    text = "Dealbreakers",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                allDealbreakers.distinct().forEach { dealbreaker ->
                    Text(
                        text = "\u2022 $dealbreaker",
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
        PlaceholderText("Love guidance coming soon for your placements")
    }
}

/**
 * Reusable card for displaying love attribute lists
 */
@Composable
private fun LoveAttributeCard(
    title: String,
    items: List<String>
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
            items.forEach { item ->
                Text(
                    text = "\u2022 $item",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}
