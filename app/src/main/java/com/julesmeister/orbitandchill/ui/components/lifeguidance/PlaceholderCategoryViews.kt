package com.julesmeister.orbitandchill.ui.components.lifeguidance

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Money Category View - Shows all planets with money guidance
 */
@Composable
internal fun MoneyCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "Money & Finances Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    PlaceholderText("Coming soon - financial guidance for your placements")
}

/**
 * Hobbies Category View - Shows all planets with hobby guidance
 */
@Composable
internal fun HobbiesCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "Hobbies & Interests Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    PlaceholderText("Coming soon - hobby suggestions for your placements")
}

/**
 * Health Category View - Shows all planets with health guidance
 */
@Composable
internal fun HealthCategoryView(planets: List<PlanetPosition>) {
    Text(
        text = "Health & Wellness Guidance",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    PlaceholderText("Coming soon - health guidance for your placements")
}
