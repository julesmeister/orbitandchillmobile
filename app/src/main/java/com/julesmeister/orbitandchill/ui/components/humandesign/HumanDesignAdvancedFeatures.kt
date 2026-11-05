package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.calculateCircuitry
import com.julesmeister.orbitandchill.service.humandesign.calculateHangingGates
import com.julesmeister.orbitandchill.service.humandesign.calculateIncarnationCross
import com.julesmeister.orbitandchill.service.humandesign.calculateVariables

// ═════════════════════════════════════════════════════════════════════════════
// ADVANCED HUMAN DESIGN FEATURES
// Incarnation Cross, Variables, Circuitry, Hanging Gates, Gate Interpretations
// ═════════════════════════════════════════════════════════════════════════════

@Composable
internal fun AdvancedFeaturesSection(chart: HumanDesignChart) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Gate Activation Heatmap
        CategoryHeader("Energy Overview", Color(0xFF0891B2))
        HumanDesignHeatmapCard(chart.allActivatedGates)

        // Life Purpose (Incarnation Cross)
        CategoryHeader("Life Purpose", Color(0xFF8B5CF6))
        val incarnationCross = calculateIncarnationCross(
            personalitySunGate = chart.personalityGates.firstOrNull { it.planet == "Sun" }?.gate ?: 1,
            personalitySunLine = chart.personalityGates.firstOrNull { it.planet == "Sun" }?.line ?: 1,
            personalityEarthGate = chart.personalityGates.firstOrNull { it.planet == "Earth" }?.gate ?: 1,
            personalityEarthLine = chart.personalityGates.firstOrNull { it.planet == "Earth" }?.line ?: 1,
            designSunGate = chart.designGates.firstOrNull { it.planet == "Sun" }?.gate ?: 1,
            designSunLine = chart.designGates.firstOrNull { it.planet == "Sun" }?.line ?: 1,
            designEarthGate = chart.designGates.firstOrNull { it.planet == "Earth" }?.gate ?: 1,
            designEarthLine = chart.designGates.firstOrNull { it.planet == "Earth" }?.line ?: 1
        )
        IncarnationCrossCard(incarnationCross)

        // Variables (4 Arrows)
        CategoryHeader("Variables", Color(0xFFEC4899))
        val variables = calculateVariables(
            sunGate = chart.personalityGates.firstOrNull { it.planet == "Sun" }?.gate ?: 1,
            sunLine = chart.personalityGates.firstOrNull { it.planet == "Sun" }?.line ?: 1,
            earthGate = chart.personalityGates.firstOrNull { it.planet == "Earth" }?.gate ?: 1,
            earthLine = chart.personalityGates.firstOrNull { it.planet == "Earth" }?.line ?: 1
        )
        VariablesCard(variables)

        // Circuitry
        CategoryHeader("Circuitry", Color(0xFF0891B2))
        val circuitry = calculateCircuitry(chart.definedChannels)
        CircuitryCard(circuitry)

        // Hanging Gates (if present)
        val hangingGates = calculateHangingGates(chart.allActivatedGates, chart.definedChannels)
        if (hangingGates.isNotEmpty()) {
            CategoryHeader("Hanging Gates", Color(0xFFB45309))
            HangingGatesCard(hangingGates)
        }

        // Gate Interpretations
        CategoryHeader("Gate Meanings", Color(0xFF6366F1))
        GateInterpretationsCard(chart.personalityGates, chart.designGates)

        Spacer(modifier = Modifier.height(8.dp))
    }
}
