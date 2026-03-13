package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.profections.ProfectionsContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan

/**
 * Chart Tab Content - Tabbed interface for Qualities, Houses, Aspects, Transits
 * Conditionally renders only active tabs to prevent click-through issues
 */

@Composable
fun renderTabContent(
    selectedTabIndex: Int,
    showTabContent: Boolean,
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
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    onTimeSpanChange: (TimeSpan) -> Unit,
    onHealthForecastClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        // Conditionally render tabs to prevent click-through issues
        // Only the active tab OR all tabs during PDF capture exist in composition

        when {
            // Qualities tab (index 0)
            selectedTabIndex == 0 || captureChartForPdf -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (captureChartForPdf && selectedTabIndex != 0) 0f else 1f)
                        .drawWithContent {
                            qualitiesGraphicsLayer.record {
                                this@drawWithContent.drawContent()
                            }
                            drawLayer(qualitiesGraphicsLayer)
                        }
                ) {
                    if (showTabContent || captureChartForPdf) {
                        QualitiesTable(chartData = chartData)
                    }
                }
            }
        }

        when {
            // Houses tab (index 1)
            selectedTabIndex == 1 || captureChartForPdf -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (captureChartForPdf && selectedTabIndex != 1) 0f else 1f)
                        .drawWithContent {
                            housesGraphicsLayer.record {
                                this@drawWithContent.drawContent()
                            }
                            drawLayer(housesGraphicsLayer)
                        }
                ) {
                    if (showTabContent || captureChartForPdf) {
                        HousesTable(chartData = chartData)
                    }
                }
            }
        }

        // Aspects tab (index 2)
        when {
            selectedTabIndex == 2 && !captureChartForPdf -> {
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (showTabContent) {
                        AspectsTable(
                            chartData = chartData,
                            showFilters = true,
                            pageIndex = 0,
                            aspectsPerPage = Int.MAX_VALUE
                        )
                    }
                }
            }
            captureChartForPdf -> {
                // PDF capture mode: render multiple pages of aspects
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
        }

        // Transits tab (index 3)
        if (selectedTabIndex == 3 && showTabContent) {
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

        // Profections tab (index 4)
        if (selectedTabIndex == 4 && showTabContent) {
            ProfectionsContent(person = person, chartData = chartData)
        }
    }
}
