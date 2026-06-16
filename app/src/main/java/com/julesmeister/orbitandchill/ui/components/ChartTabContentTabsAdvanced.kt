package com.julesmeister.orbitandchill.ui.components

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
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.career.CareerContent
import com.julesmeister.orbitandchill.ui.components.lifestory.LifeStoryContent
import com.julesmeister.orbitandchill.ui.components.profections.ProfectionsContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.ui.components.humandesign.HumanDesignContent
import com.julesmeister.orbitandchill.ui.components.astrocartography.AstrocartographyContent
import com.julesmeister.orbitandchill.ui.components.bazi.BaziContent
import com.julesmeister.orbitandchill.ui.components.qimen.QimenContent
import com.julesmeister.orbitandchill.service.BaziCalculationService
import com.julesmeister.orbitandchill.service.QimenCalculationService
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignCalculationService
import com.julesmeister.orbitandchill.service.MatrixCalculationService
import com.julesmeister.orbitandchill.ui.components.love.LoveContent
import com.julesmeister.orbitandchill.ui.components.vedic.VedicLifeContent
import kotlinx.coroutines.CoroutineScope

/**
 * Renders tabs 6-12: Career, Love, Matrix, Human Design, Astrocartography, Bazi, Qimen
 */
@Composable
fun TabContentForAdvancedIndex(
    tabIndex: Int,
    chartData: NatalChartData,
    person: Person?,
    selectedTransitDateTime: java.time.LocalDateTime,
    selectedTimeSpan: TimeSpan,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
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
    coroutineScope: kotlinx.coroutines.CoroutineScope? = null
) {
    when (tabIndex) {
        6 -> {
            if (person != null) {
                if (careerGraphicsLayer != null) {
                    androidx.compose.ui.layout.SubcomposeLayout(
                        modifier = Modifier.fillMaxWidth()
                    ) { constraints ->
                        val maxContentHeight = 10000

                        val displayMeasurables = subcompose("display") {
                            CareerContent(person = person, chartData = chartData)
                        }
                        val safeConstraints = constraints.copy(
                            maxHeight = if (constraints.maxHeight == Constraints.Infinity) maxContentHeight else constraints.maxHeight
                        )
                        val displayPlaceables = displayMeasurables.map { it.measure(safeConstraints) }
                        val displayHeight = displayPlaceables.sumOf { it.height }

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
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        CareerContent(person = person, chartData = chartData)
                    }
                }
            } else {
                CurrentDayTabPlaceholder("Career Analysis requires a person's birth chart")
            }
        }

        7 -> {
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
                    com.julesmeister.orbitandchill.service.humandesign.HumanDesignCalculationService.calculateChart(person, chartData)
                }
                Box(modifier = Modifier.fillMaxWidth()) {
                    com.julesmeister.orbitandchill.ui.components.humandesign.HumanDesignContent(hdChart)
                }
            } else {
                CurrentDayTabPlaceholder("Human Design requires a person's birth chart")
            }
        }

        10 -> {
            if (person != null) {
                com.julesmeister.orbitandchill.ui.components.astrocartography.AstrocartographyContent(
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
                    com.julesmeister.orbitandchill.service.BaziCalculationService.calculateChart(
                        person.birthDateTime,
                        person.timezone,
                        currentAge
                    )
                }
                Box(modifier = Modifier.fillMaxWidth()) {
                    com.julesmeister.orbitandchill.ui.components.bazi.BaziContent(
                        baziChart,
                        currentAge = currentAge,
                        onPillarsInfoClick = onPillarsInfoClick,
                        onLuckPillarInfoClick = onLuckPillarInfoClick,
                        onHiddenStemInfoClick = onHiddenStemInfoClick
                    )
                }
            } else {
                CurrentDayTabPlaceholder("Bazi requires a person's birth chart")
            }
        }

        12 -> {
            if (person != null) {
                val qimenChart = remember(person.birthDateTime, person.timezone) {
                    com.julesmeister.orbitandchill.service.QimenCalculationService.calculateChart(
                        person.birthDateTime,
                        person.timezone
                    )
                }
                Box(modifier = Modifier.fillMaxWidth()) {
                    com.julesmeister.orbitandchill.ui.components.qimen.QimenContent(qimenChart, person.timezone, { onNinePalacesInfoClick(qimenChart) }, onMainPalaceInfoClick)
                }
            } else {
                CurrentDayTabPlaceholder("Qimen requires a person's birth chart")
            }
        }

        13 -> {
            if (person != null) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    VedicLifeContent(person = person, chartData = chartData)
                }
            } else {
                CurrentDayTabPlaceholder("Vedic Life requires a person's birth chart")
            }
        }
    }
}
