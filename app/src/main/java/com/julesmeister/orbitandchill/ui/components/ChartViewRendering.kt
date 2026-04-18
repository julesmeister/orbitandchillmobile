package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView

/**
 * Chart View Rendering - Matrix and Natal Chart display
 * Handles switching between Matrix of Destiny and natal chart views
 */

@Composable
fun renderChartView(
    showMatrixView: Boolean,
    person: Person?,
    scrollState: androidx.compose.foundation.ScrollState,
    coroutineScope: kotlinx.coroutines.CoroutineScope,
    matrixGraphicsLayer: androidx.compose.ui.graphics.layer.GraphicsLayer,
    chartGraphicsLayer: androidx.compose.ui.graphics.layer.GraphicsLayer,
    chartData: NatalChartData?,
    selectedTransitDateTime: java.time.LocalDateTime,
    selectedTabIndex: Int,
    selectedAspects: Set<String>,
    showNatalAspects: Boolean,
    showCelestialAspects: Boolean,
    selectedPlanets: Set<String>,
    onPlanetClick: (String) -> Unit,
    onTransitPlanetClick: (GroupedTransitAspects?) -> Unit,
    onTransitAspectClick: (String, String, String) -> Unit,
    onNatalAspectClick: (ChartAspect?) -> Unit
) {
    // Matrix view requires a person (birth date) - skip if in Current Day mode
    if (showMatrixView && person != null) {
        // State for matrix position click
        var scrollToPosition by remember { mutableStateOf<String?>(null) }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .drawWithContent {
                        matrixGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(matrixGraphicsLayer)
                    }
            ) {
                MatrixOfDestinyCanvas(
                    birthDate = person.birthDateTime.toLocalDate(),
                    modifier = Modifier.fillMaxWidth(),
                    onPositionClick = { position ->
                        scrollToPosition = position
                    }
                )
            }

            val matrix = remember(person.birthDateTime.toLocalDate()) {
                com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(
                    person.birthDateTime.toLocalDate()
                )
            }

            MatrixInterpretationList(
                matrix = matrix,
                birthDate = person.birthDateTime.toLocalDate(),
                modifier = Modifier.fillMaxWidth(),
                scrollState = scrollState,
                coroutineScope = coroutineScope,
                scrollToPosition = scrollToPosition,
                onScrollComplete = { scrollToPosition = null }
            )
        }
    } else if (person == null && showMatrixView) {
        // Current Day mode - show placeholder instead of Matrix
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text(
                text = "Matrix of Destiny requires a birth date",
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .drawWithContent {
                    chartGraphicsLayer.record {
                        this@drawWithContent.drawContent()
                    }
                    drawLayer(chartGraphicsLayer)
                },
            horizontalArrangement = Arrangement.Center
        ) {
            ChartCanvasView(
                chartData = chartData,
                selectedTransitDateTime = selectedTransitDateTime,
                onPlanetClick = onPlanetClick,
                onTransitPlanetClick = onTransitPlanetClick,
                onTransitAspectClick = onTransitAspectClick,
                onNatalAspectClick = onNatalAspectClick,
                selectedAspects = selectedAspects,
                showNatalAspects = showNatalAspects,
                showCelestialAspects = showCelestialAspects,
                selectedPlanets = selectedPlanets,
                isTransitView = selectedTabIndex == 3,
                person = person
            )
        }
    }
}
