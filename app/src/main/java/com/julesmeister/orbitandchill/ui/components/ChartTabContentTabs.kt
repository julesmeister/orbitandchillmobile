package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.profections.ProfectionsContent
import com.julesmeister.orbitandchill.ui.components.solarreturn.SolarReturnContent
import com.julesmeister.orbitandchill.ui.components.lifestory.LifeStoryContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan

/**
 * Renders the content for a specific tab index.
 * Used by both normal display mode and PDF capture mode.
 */
@Composable
fun TabContentForIndex(
    tabIndex: Int,
    chartData: NatalChartData,
    person: Person?,
    selectedTransitDateTime: java.time.LocalDateTime,
    selectedTimeSpan: TimeSpan,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    qualitiesGraphicsLayer: GraphicsLayer,
    housesGraphicsLayer: GraphicsLayer,
    aspectsGraphicsLayers: List<GraphicsLayer>,
    careerGraphicsLayer: GraphicsLayer? = null,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    onTimeSpanChange: (TimeSpan) -> Unit,
    onHealthForecastClick: () -> Unit,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {},
    onNinePalacesInfoClick: (com.julesmeister.orbitandchill.data.QimenChart) -> Unit = {},
    onMainPalaceInfoClick: () -> Unit = {},
    scrollState: androidx.compose.foundation.ScrollState? = null,
    coroutineScope: kotlinx.coroutines.CoroutineScope? = null,
    captureMode: Boolean = false
) {
    if (captureMode) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (tabIndex != 0) 0f else 1f)
                    .drawWithContent {
                        qualitiesGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(qualitiesGraphicsLayer)
                    }
            ) {
                QualitiesTable(chartData = chartData)
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (tabIndex != 1) 0f else 1f)
                    .drawWithContent {
                        housesGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(housesGraphicsLayer)
                    }
            ) {
                HousesTable(chartData = chartData)
            }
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
                if (person != null) {
                    SolarReturnContent(person = person, chartData = chartData)
                } else {
                    CurrentDayTabPlaceholder("Solar Return requires a person's birth chart")
                }
            }

            6 -> {
                if (person != null) {
                    LifeStoryContent(person = person, chartData = chartData)
                } else {
                    CurrentDayTabPlaceholder("Life Story requires a person's birth chart")
                }
            }

            else -> {
                TabContentForAdvancedIndex(
                    tabIndex = tabIndex,
                    chartData = chartData,
                    person = person,
                    selectedTransitDateTime = selectedTransitDateTime,
                    selectedTimeSpan = selectedTimeSpan,
                    selectedAspects = selectedAspects,
                    showCelestialAspects = showCelestialAspects,
                    careerGraphicsLayer = careerGraphicsLayer,
                    onDateTimeChange = onDateTimeChange,
                    onTimeSpanChange = onTimeSpanChange,
                    onHealthForecastClick = onHealthForecastClick,
                    onPillarsInfoClick = onPillarsInfoClick,
                    onLuckPillarInfoClick = onLuckPillarInfoClick,
                    onHiddenStemInfoClick = onHiddenStemInfoClick,
                    onNinePalacesInfoClick = onNinePalacesInfoClick,
                    onMainPalaceInfoClick = onMainPalaceInfoClick,
                    scrollState = scrollState,
                    coroutineScope = coroutineScope
                )
            }
        }
    }
}
