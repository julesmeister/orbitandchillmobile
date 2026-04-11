package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.MatrixInterpretationList
import com.julesmeister.orbitandchill.ui.components.MatrixOfDestinyCanvas
import com.julesmeister.orbitandchill.ui.components.profections.ProfectionsContent
import com.julesmeister.orbitandchill.ui.components.career.CareerContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.service.NatalInsightsService
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignCalculationService
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.ui.components.humandesign.HumanDesignContent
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
    person: Person,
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
                }

                4 -> {
                    ProfectionsContent(person = person, chartData = chartData)
                }

                5 -> {
                    val insights = remember(chartData) {
                        NatalInsightsService.generateInsights(chartData)
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        NatalInsightsContent(insights)
                    }
                }

                6 -> {
                    // Use intrinsic height when capturing to ensure full content is composed
                    val captureModifier = if (careerGraphicsLayer != null) {
                        Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(unbounded = true) // Allow content to expand fully
                            .drawWithContent {
                                careerGraphicsLayer.record {
                                    this@drawWithContent.drawContent()
                                }
                                drawLayer(careerGraphicsLayer)
                            }
                    } else {
                        Modifier.fillMaxWidth()
                    }

                    Box(modifier = captureModifier) {
                        CareerContent(person = person, chartData = chartData)
                    }
                }

                7 -> {
                    if (scrollState != null && coroutineScope != null) {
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
                    }
                }

                8 -> {
                    val hdChart = remember(chartData, person.id) {
                        HumanDesignCalculationService.calculateChart(person, chartData)
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HumanDesignContent(hdChart)
                    }
                }
            }
        }
    }
}
