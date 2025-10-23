package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.ui.components.AspectTypeFilterButtons
import com.julesmeister.orbitandchill.ui.components.PlanetFilterButtons
import com.julesmeister.orbitandchill.ui.components.ToneFilterButtons
import com.julesmeister.orbitandchill.ui.components.getAspectTone

/**
 * Filter section for transit aspects
 * Shows planet, aspect type, and tone filters
 */
@Composable
fun TransitFiltersSection(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    selectedTone: String,
    onToneChanged: (String) -> Unit,
    transitAspects: List<TransitAspect>
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Planet filter chips
        Text(
            text = "Filter by Planet",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        PlanetFilterButtons(
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = onPlanetsChanged,
            showGlyphs = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Aspect filter chips
        Text(
            text = "Filter by Aspect",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        AspectTypeFilterButtons(
            selectedAspects = selectedAspects,
            onAspectsChanged = onAspectsChanged
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Tone filter chips
        Text(
            text = "Filter by Tone",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Calculate tone counts
        val toneCounts = mapOf(
            "all" to transitAspects.size,
            "harmonious" to transitAspects.count { getAspectTone(it.aspectType) == "harmonious" },
            "challenging" to transitAspects.count { getAspectTone(it.aspectType) == "challenging" },
            "neutral" to transitAspects.count { getAspectTone(it.aspectType) == "neutral" }
        )

        ToneFilterButtons(
            selectedTone = selectedTone,
            onToneChanged = onToneChanged,
            toneCounts = toneCounts
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}