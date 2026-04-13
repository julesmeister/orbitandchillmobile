@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.layout.*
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
 * - Life Role Synthesis (avatar narrative)
 * - Angular Planets analysis
 * - House Ruler Derivations (house connections)
 * - Fate vs Fortune houses
 * - Essential Dignities (traditional planetary strength)
 * - House Ruler Predictions (travel, marriage, death timing)
 * - Enhanced Eclipse birth indicator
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

        // NEW: Angular Planets Analysis - Most visible/prominent planets
        AngularPlanetsCard(angularPlanets = lifeStory.angularPlanets)

        // NEW: House Ruler Derivations - How houses connect through rulers
        if (lifeStory.houseRulerDerivations.isNotEmpty()) {
            HouseRulerDerivationsCard(derivations = lifeStory.houseRulerDerivations)
        }

        // NEW: Fate vs Fortune Houses Analysis
        FateFortuneHousesCard(fateFortune = lifeStory.fateFortuneHouses)

        // NEW: Unique Chart Placements - What makes you distinctive (includes energy concentrations/stelliums)
        UniquePlacementsCard(uniquePlacements = lifeStory.uniquePlacements)

        // NEW: Philosophy/Fate Orientation - Your relationship with fate
        PhilosophyOrientationCard(philosophy = lifeStory.philosophyOrientation)

        // NEW: Essential Dignities - Traditional planetary strength assessment
        EssentialDignitiesCard(essentialDignities = lifeStory.essentialDignities)

        // NEW: House Ruler Predictions - Classical "Ruler of X in Y" interpretations
        HouseRulerPredictionsCard(predictions = lifeStory.houseRulerPredictions)

        // NEW: Enhanced 2nd Saturn Return (for ages 55-62)
        EnhancedSaturnReturnCard(enhancedChapters = lifeStory.enhancedChapters)

        // NEW: Memoir/Storytelling Potential (for all ages with potential)
        MemoirPotentialCard(enhancedChapters = lifeStory.enhancedChapters)

        // Enhanced Eclipse Birth Card (replaces old EclipseBirthCard)
        lifeStory.eclipseBirth?.let { eclipse ->
            if (eclipse.isEclipseBirth || eclipse.eclipseType.startsWith("Near")) {
                EnhancedEclipseBirthCard(eclipse = eclipse)
            }
        }

        // Timeline with Life Chapters only (ruler predictions now shown in cards above)
        LifeChaptersTimeline(
            chapters = lifeStory.lifeChapters,
            rulerEvents = emptyList()
        )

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
