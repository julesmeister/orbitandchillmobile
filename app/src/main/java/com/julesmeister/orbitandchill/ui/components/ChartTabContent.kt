package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.MatrixInterpretationList
import com.julesmeister.orbitandchill.ui.components.MatrixOfDestinyCanvas
import com.julesmeister.orbitandchill.ui.components.profections.ProfectionsContent
import com.julesmeister.orbitandchill.ui.components.career.CareerContent
import com.julesmeister.orbitandchill.ui.components.lifestory.LifeStoryContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignCalculationService
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.ui.components.humandesign.HumanDesignContent
import com.julesmeister.orbitandchill.ui.components.astrocartography.AstrocartographyContent
import com.julesmeister.orbitandchill.ui.components.bazi.BaziContent
import com.julesmeister.orbitandchill.ui.components.qimen.QimenContent
import com.julesmeister.orbitandchill.service.BaziCalculationService
import com.julesmeister.orbitandchill.service.QimenCalculationService
import kotlinx.coroutines.CoroutineScope

/**
 * Chart Tab Content - Tabbed interface for Qualities, Houses, Aspects, Transits
 * Conditionally renders only active tabs to prevent click-through issues
 */

@Composable
fun renderTabContent(
    selectedTabIndex: Int,
    captureChartForPdf: Boolean,
    chartData: NatalChartData,
    person: Person?,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel,
    selectedTransitDateTime: java.time.LocalDateTime,
    selectedTimeSpan: TimeSpan,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    qualitiesGraphicsLayer: androidx.compose.ui.graphics.layer.GraphicsLayer,
    housesGraphicsLayer: androidx.compose.ui.graphics.layer.GraphicsLayer,
    aspectsGraphicsLayers: List<androidx.compose.ui.graphics.layer.GraphicsLayer>,
    careerGraphicsLayer: GraphicsLayer? = null,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    onTimeSpanChange: (TimeSpan) -> Unit,
    onHealthForecastClick: () -> Unit,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {},
    onNinePalacesInfoClick: () -> Unit = {},
    scrollState: ScrollState? = null,
    coroutineScope: CoroutineScope? = null
) {
    // PDF capture mode bypasses animation — render all capturable tabs at once
    if (captureChartForPdf) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Qualities (always captured)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (selectedTabIndex != 0) 0f else 1f)
                    .drawWithContent {
                        qualitiesGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(qualitiesGraphicsLayer)
                    }
            ) {
                QualitiesTable(chartData = chartData)
            }
            // Houses (always captured)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (selectedTabIndex != 1) 0f else 1f)
                    .drawWithContent {
                        housesGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(housesGraphicsLayer)
                    }
            ) {
                HousesTable(chartData = chartData)
            }
            // Aspects pages (always captured)
            aspectsGraphicsLayers.forEachIndexed { pageIndex, layer ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(0f)
                        .drawWithContent {
                            layer.record {
                                this@drawWithContent.drawContent()
                            }
                            drawLayer(layer)
                        }
                ) {
                    AspectsTable(
                        chartData = chartData,
                        showFilters = false,
                        pageIndex = pageIndex,
                        aspectsPerPage = 12
                    )
                }
            }
        }
        return
    }

    // Crossfade for smooth animated tab transitions
    Crossfade(
        targetState = selectedTabIndex,
        animationSpec = tween(durationMillis = 200),
        label = "tabContent"
    ) { tabIndex ->
        Box(modifier = Modifier.fillMaxWidth()) {
            when (tabIndex) {
                0 -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawWithContent {
                                qualitiesGraphicsLayer.record {
                                    this@drawWithContent.drawContent()
                                }
                                drawLayer(qualitiesGraphicsLayer)
                            }
                    ) {
                        QualitiesTable(chartData = chartData)
                    }
                }

                1 -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawWithContent {
                                housesGraphicsLayer.record {
                                    this@drawWithContent.drawContent()
                                }
                                drawLayer(housesGraphicsLayer)
                            }
                    ) {
                        HousesTable(chartData = chartData)
                    }
                }

                2 -> {
                    AspectsTable(
                        chartData = chartData,
                        showFilters = true,
                        pageIndex = 0,
                        aspectsPerPage = Int.MAX_VALUE
                    )
                }

                3 -> {
                    if (person != null) {
                        TransitsContent(
                            person = person,
                            chartData = chartData,
                            selectedDateTime = selectedTransitDateTime,
                            onDateTimeChange = onDateTimeChange,
                            selectedTimeSpan = selectedTimeSpan,
                            onTimeSpanChange = onTimeSpanChange,
                            externalSelectedAspects = selectedAspects,
                            showCelestialAspects = showCelestialAspects,
                            onHealthForecastClick = onHealthForecastClick
                        )
                    } else {
                        CurrentDayTabPlaceholder("Transits require a person's birth chart")
                    }
                }

                4 -> {
                    if (person != null) {
                        ProfectionsContent(person = person, chartData = chartData)
                    } else {
                        CurrentDayTabPlaceholder("Profections require a person's birth chart")
                    }
                }

                5 -> {
                    // Life Story - redesigned with timeline design
                    if (person != null) {
                        LifeStoryContent(person = person, chartData = chartData)
                    } else {
                        CurrentDayTabPlaceholder("Life Story requires a person's birth chart")
                    }
                }

                6 -> {
                    // Career content with capture support
                    if (person != null) {
                        // Uses SubcomposeLayout to measure and render at full intrinsic height for capture
                        if (careerGraphicsLayer != null) {
                            androidx.compose.ui.layout.SubcomposeLayout(
                                modifier = Modifier.fillMaxWidth()
                            ) { constraints ->
                                // Use a reasonable max height for both display and capture
                                // This prevents verticalScroll from seeing infinite constraints
                                val maxContentHeight = 10000 // Reasonable max for career content

                                // Subcompose for display (bounded height)
                                val displayMeasurables = subcompose("display") {
                                    CareerContent(person = person, chartData = chartData)
                                }
                                val safeConstraints = constraints.copy(
                                    maxHeight = if (constraints.maxHeight == Constraints.Infinity) maxContentHeight else constraints.maxHeight
                                )
                                val displayPlaceables = displayMeasurables.map { it.measure(safeConstraints) }
                                val displayHeight = displayPlaceables.sumOf { it.height }

                                // Subcompose for capture (also bounded to prevent scroll issues)
                                val captureMeasurables = subcompose("capture") {
                                    Box(
                                        modifier = Modifier
                                            .drawWithContent {
                                                careerGraphicsLayer.record {
                                                    this@drawWithContent.drawContent()
                                                }
                                            }
                                    ) {
                                        CareerContent(person = person, chartData = chartData)
                                    }
                                }
                                captureMeasurables.forEach { it.measure(safeConstraints) }

                                val layoutWidth = constraints.maxWidth.coerceAtMost(0xFFFFFF)
                                layout(layoutWidth, displayHeight) {
                                    var y = 0
                                    displayPlaceables.forEach { placeable ->
                                        placeable.placeRelative(0, y)
                                        y += placeable.height
                                    }
                                    // Don't place capture placeables - they're only for graphics layer recording
                                }
                            }
                        } else {
                            // Normal display mode
                            Box(modifier = Modifier.fillMaxWidth()) {
                                CareerContent(person = person, chartData = chartData)
                            }
                        }
                    } else {
                        CurrentDayTabPlaceholder("Career Analysis requires a person's birth chart")
                    }
                }

                7 -> {
                    // Love content - similar structure to Career
                    if (person != null) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            com.julesmeister.orbitandchill.ui.components.love.LoveContent(
                                person = person,
                                chartData = chartData
                            )
                        }
                    } else {
                        CurrentDayTabPlaceholder("Love Analysis requires a person's birth chart")
                    }
                }

                8 -> {
                    if (person != null && scrollState != null && coroutineScope != null) {
                        val birthDate = person.birthDateTime.toLocalDate()
                        val matrix = remember(birthDate) {
                            com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(birthDate)
                        }
                        var scrollToPosition by remember { mutableStateOf<String?>(null) }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(24.dp)
                        ) {
                            MatrixOfDestinyCanvas(
                                birthDate = birthDate,
                                modifier = Modifier.fillMaxWidth(),
                                onPositionClick = { position -> scrollToPosition = position }
                            )

                            MatrixInterpretationList(
                                matrix = matrix,
                                birthDate = birthDate,
                                modifier = Modifier.fillMaxWidth(),
                                scrollState = scrollState,
                                coroutineScope = coroutineScope,
                                scrollToPosition = scrollToPosition,
                                onScrollComplete = { scrollToPosition = null }
                            )
                        }
                    } else if (person == null) {
                        CurrentDayTabPlaceholder("Matrix of Destiny requires a person's birth chart")
                    }
                }

                9 -> {
                    if (person != null) {
                        val hdChart = remember(chartData, person.id) {
                            HumanDesignCalculationService.calculateChart(person, chartData)
                        }
                        Box(modifier = Modifier.fillMaxWidth()) {
                            HumanDesignContent(hdChart)
                        }
                    } else {
                        CurrentDayTabPlaceholder("Human Design requires a person's birth chart")
                    }
                }

                10 -> {
                    // Astrocartography content
                    if (person != null) {
                        AstrocartographyContent(
                            chartData = chartData,
                            birthLat = person.latitude,
                            birthLng = person.longitude,
                            birthPlace = person.birthPlace,
                            birthDateTime = person.birthDateTime,
                            birthTimezone = person.timezone
                        )
                    } else {
                        CurrentDayTabPlaceholder("Astrocartography requires a person's birth chart")
                    }
                }

                11 -> {
                    if (person != null) {
                        val currentAge = java.time.Period.between(person.birthDateTime.toLocalDate(), java.time.LocalDate.now()).years
                        val baziChart = remember(person.birthDateTime, person.timezone) {
                            BaziCalculationService.calculateChart(
                                person.birthDateTime,
                                person.timezone,
                                currentAge
                            )
                        }
                        Box(modifier = Modifier.fillMaxWidth()) {
                            BaziContent(baziChart, currentAge = currentAge, onPillarsInfoClick = onPillarsInfoClick, onLuckPillarInfoClick = onLuckPillarInfoClick, onHiddenStemInfoClick = onHiddenStemInfoClick)
                        }
                    } else {
                        CurrentDayTabPlaceholder("Bazi requires a person's birth chart")
                    }
                }

                12 -> {
                    if (person != null) {
                        val qimenChart = remember(person.birthDateTime, person.timezone) {
                            QimenCalculationService.calculateChart(
                                person.birthDateTime,
                                person.timezone
                            )
                        }
                        Box(modifier = Modifier.fillMaxWidth()) {
                            QimenContent(qimenChart, person.birthDateTime, person.timezone, onNinePalacesInfoClick)
                        }
                    } else {
                        CurrentDayTabPlaceholder("Qimen requires a person's birth chart")
                    }
                }
            }
        }
    }
}

/**
 * Placeholder shown when Current Day Chart mode is active and user tries to access
 * tabs that require person-specific data (Transits, Career, Love, etc.)
 */
@Composable
private fun CurrentDayTabPlaceholder(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                )
                Text(
                    text = "Person Chart Required",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Select a person to access this feature.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
