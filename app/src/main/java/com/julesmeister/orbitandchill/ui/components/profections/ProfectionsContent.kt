package com.julesmeister.orbitandchill.ui.components.profections

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.ProfectionsService
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Main Profections tab content.
 * Shows the current annual profection with Time Lord, year progress,
 * 12-year timeline, house interpretation, lucky correspondences, and guidance.
 */
@Composable
fun ProfectionsContent(
    person: Person,
    chartData: NatalChartData
) {
    val profection = remember(person.id, chartData.ascendant) {
        ProfectionsService.calculateProfection(
            ascendantLongitude = chartData.ascendant,
            birthDateTime = person.birthDateTime,
            chartData = chartData
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        CurrentYearCard(profection)
        YearProgressCard(profection)
        TimeLordCard(profection)
        PastPatternCard(profection)
        TimeLordPlacementCard(profection)
        SectCard(profection)
        PlanetsInProfectedHouseCard(profection)
        TimelineCard(profection)
        InterpretationCard(profection)
        LuckyCorrespondencesCard(profection)
        AdviceCard(profection)
        AlignmentEffectsCard(profection)
        AvoidanceCard(profection)

        Spacer(modifier = Modifier.height(8.dp))
    }
}
