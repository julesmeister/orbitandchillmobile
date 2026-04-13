@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.lifestory.LifeStoryService
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Life Story Content - Redesigned with Material 3 timeline design
 *
 * Shows:
 * - Life narrative summary card
 * - Chart sect (day/night) analysis
 * - Eclipse birth indicator (if applicable)
 * - Timeline of life chapters
 * - Natal insights in organized sections
 */
@Composable
fun LifeStoryContent(
    person: Person,
    chartData: NatalChartData
) {
    val lifeStory = remember(person.id, chartData) {
        LifeStoryService.analyzeLifeStory(chartData, person)
    }

    val insights = lifeStory.natalInsights

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Life Story Overview Card
        LifeStoryOverviewCard(
            chartRuler = insights.chartRuler?.rulerDisplayName,
            rulerHouse = insights.chartRuler?.rulerHouse,
            ascendantSign = insights.chartRuler?.ascendantSign,
            dominantElement = insights.elementBalance.dominant,
            narrativeSummary = lifeStory.narrativeSummary
        )

        // Life Role Synthesis Card - The "Avatar" narrative
        LifeRoleCard(lifeRole = lifeStory.lifeRole)

        // Chart Sect Analysis (Day/Night)
        ChartSectCard(
            isDayChart = lifeStory.chartSect.isDayChart,
            mostPositivePlanet = lifeStory.chartSect.mostPositivePlanet,
            mostChallengingPlanet = lifeStory.chartSect.mostChallengingPlanet,
            interpretation = lifeStory.chartSect.interpretation
        )

        lifeStory.eclipseBirth?.let { eclipse ->
            if (eclipse.isEclipseBirth || eclipse.eclipseType.startsWith("Near")) {
                EclipseBirthCard(eclipse = eclipse)
            }
        }

        LifeChaptersTimeline(chapters = lifeStory.lifeChapters)

        // Stelliums Section
        if (insights.stelliums.isNotEmpty()) {
            StelliumsSection(stelliums = insights.stelliums)
        }

        // Core Wound & Purpose
        CorePatternsSection(
            chironWound = insights.chironWound,
            nodePurpose = insights.nodePurpose
        )

        // Elemental Balance
        ElementalBalanceSection(elementBalance = insights.elementBalance)

        // Parental Patterns (if present)
        if (insights.parentalWounds.isNotEmpty()) {
            ParentalPatternsSection(wounds = insights.parentalWounds)
        }

        // Unaspected Planets (if any)
        if (insights.unaspectedPlanets.isNotEmpty()) {
            UnaspectedPlanetsSection(planets = insights.unaspectedPlanets)
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}
