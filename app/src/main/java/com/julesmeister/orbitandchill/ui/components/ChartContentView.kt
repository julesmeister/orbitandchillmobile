package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chart.*
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import kotlinx.coroutines.launch

/**
 * Main chart content view with tabbed interface
 * Displays natal chart with Qualities, Aspects, and Transits tabs
 * Modularized from 517 lines to ~200 lines
 */
@Composable
fun ChartContentView(
    person: Person,
    paddingValues: PaddingValues,
    chartData: NatalChartData? = null,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onHealthForecastClick: () -> Unit = {},
    captureChartForPdf: Boolean = false,
    onChartCaptured: (
        headerBitmap: android.graphics.Bitmap,
        chartBitmap: android.graphics.Bitmap,
        qualitiesBitmap: android.graphics.Bitmap,
        housesBitmap: android.graphics.Bitmap,
        aspectsBitmaps: List<android.graphics.Bitmap>,
        matrixBitmap: android.graphics.Bitmap?
    ) -> Unit = { _, _, _, _, _, _ -> }
) {
    // ===== STATE MANAGEMENT =====
    var selectedPlanetName by remember { mutableStateOf<String?>(null) }
    val selectedPlanet = chartData?.planets?.find { it.name == selectedPlanetName }
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Dialog states
    var selectedGroupedTransit by remember { mutableStateOf<GroupedTransitAspects?>(null) }
    var selectedTransitAspectInfo by remember { mutableStateOf<Triple<String, String, String>?>(null) }
    var selectedNatalAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Transit time slider state
    var selectedTransitDateTime by remember(person.id) {
        mutableStateOf(person.selectedTransitDateTime ?: java.time.LocalDateTime.now())
    }
    var selectedTimeSpan by remember(person.id) {
        mutableStateOf(
            try {
                TimeSpan.valueOf(person.selectedTransitTimeSpan ?: "ONE_MONTH")
            } catch (e: Exception) {
                TimeSpan.ONE_MONTH
            }
        )
    }

    // Filter states
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }
    var showNatalAspects by remember { mutableStateOf(true) }
    var showCelestialAspects by remember { mutableStateOf(false) }
    var showMatrixView by remember { mutableStateOf(false) }

    // UI states
    var showTabContent by remember { mutableStateOf(true) }
    LaunchedEffect(selectedTabIndex) {
        showTabContent = false
        kotlinx.coroutines.delay(30)
        showTabContent = true
    }

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val showBackToTop by remember {
        derivedStateOf { showMatrixView && scrollState.value > 500 }
    }

    // ===== GRAPHICS LAYERS FOR PDF CAPTURE =====
    val headerGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val chartGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val qualitiesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val housesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val matrixGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

    // Aspects pages - calculate number needed (12 aspects per page)
    val aspectPages = if (chartData != null) {
        val totalAspects = chartData.aspects.size
        (totalAspects + 11) / 12  // Ceiling division
    } else 0

    val aspectsGraphicsLayer0 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer1 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer2 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer3 = androidx.compose.ui.graphics.rememberGraphicsLayer()
    val aspectsGraphicsLayer4 = androidx.compose.ui.graphics.rememberGraphicsLayer()

    val aspectsGraphicsLayers = remember(aspectPages) {
        listOf(
            aspectsGraphicsLayer0,
            aspectsGraphicsLayer1,
            aspectsGraphicsLayer2,
            aspectsGraphicsLayer3,
            aspectsGraphicsLayer4
        ).take(aspectPages)
    }

    // ===== PDF CAPTURE LOGIC =====
    LaunchedEffect(captureChartForPdf) {
        if (captureChartForPdf) {
            ChartPdfCaptureHelper.captureAllChartComponents(
                headerGraphicsLayer = headerGraphicsLayer,
                chartGraphicsLayer = chartGraphicsLayer,
                qualitiesGraphicsLayer = qualitiesGraphicsLayer,
                housesGraphicsLayer = housesGraphicsLayer,
                aspectsGraphicsLayers = aspectsGraphicsLayers,
                matrixGraphicsLayer = matrixGraphicsLayer,
                showMatrixView = showMatrixView,
                onMatrixViewChange = { showMatrixView = it },
                onCaptureComplete = onChartCaptured
            )
        }
    }

    // ===== MAIN UI =====
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    bottom = paddingValues.calculateBottomPadding()
                )
        ) {
            // Header with GraphicsLayer for PDF
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .drawWithContent {
                        headerGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(headerGraphicsLayer)
                    }
            ) {
                ChartHeader(person = person, chartData = chartData)
            }

            // Aspect filter buttons
            if (chartData != null) {
                val celestialPlanets = remember {
                    setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
                }

                val cachedCurrentTransits = if (selectedTabIndex == 3) {
                    remember(selectedTransitDateTime.withSecond(0).withNano(0)) {
                        com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
                    }
                } else {
                    null
                }

                val aspectCounts = remember(chartData, selectedTabIndex, cachedCurrentTransits, showCelestialAspects, showNatalAspects) {
                    val counts = mutableMapOf<String, Int>()

                    if (selectedTabIndex == 3 && cachedCurrentTransits != null) {
                        // Calculate transit aspects to natal planets
                        val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                            cachedCurrentTransits, chartData.planets, chartData.houses
                        )

                        // Filter transit aspects by celestial planets if needed
                        val filteredTransitAspects = if (!showCelestialAspects) {
                            transitAspects.filter { transitAspect ->
                                transitAspect.transitingPlanet.lowercase() !in celestialPlanets &&
                                        transitAspect.natalPlanet.lowercase() !in celestialPlanets
                            }
                        } else {
                            transitAspects
                        }

                        // Group and count transit aspects by aspect type
                        filteredTransitAspects.groupBy { transitAspect -> transitAspect.aspectType.lowercase() }
                            .forEach { (aspect: String, aspectsList: List<com.julesmeister.orbitandchill.data.TransitAspect>) ->
                                counts[aspect] = aspectsList.size
                            }

                        // Add natal aspect counts if enabled
                        if (showNatalAspects) {
                            val filteredNatalAspects = if (!showCelestialAspects) {
                                chartData.aspects.filter { natalAspect ->
                                    natalAspect.planet1.lowercase() !in celestialPlanets &&
                                            natalAspect.planet2.lowercase() !in celestialPlanets
                                }
                            } else {
                                chartData.aspects
                            }

                            filteredNatalAspects.groupBy { natalAspect -> natalAspect.aspect.lowercase() }
                                .forEach { (aspect: String, aspectsList: List<com.julesmeister.orbitandchill.data.ChartAspect>) ->
                                    counts[aspect] = counts.getOrDefault(aspect, 0) + aspectsList.size
                                }
                        }
                    } else {
                        val filteredAspects = if (!showCelestialAspects) {
                            chartData.aspects.filter {
                                it.planet1.lowercase() !in celestialPlanets &&
                                        it.planet2.lowercase() !in celestialPlanets
                            }
                        } else {
                            chartData.aspects
                        }

                        filteredAspects.groupBy { it.aspect.lowercase() }
                            .forEach { (aspect, aspectsList) -> counts[aspect] = aspectsList.size }
                    }
                    counts
                }

                AspectFilterButtons(
                    selectedAspects = selectedAspects,
                    onAspectsChanged = { selectedAspects = it },
                    showNatalAspects = showNatalAspects,
                    onNatalAspectsChanged = { showNatalAspects = it },
                    showCelestialAspects = showCelestialAspects,
                    onCelestialAspectsChanged = { showCelestialAspects = it },
                    showMatrixView = showMatrixView,
                    onMatrixViewChanged = { showMatrixView = it },
                    isTransitView = selectedTabIndex == 3,
                    aspectCounts = aspectCounts
                )
            }

            // Matrix or Natal Chart view
            renderChartView(
                showMatrixView = showMatrixView,
                person = person,
                scrollState = scrollState,
                coroutineScope = coroutineScope,
                matrixGraphicsLayer = matrixGraphicsLayer,
                chartGraphicsLayer = chartGraphicsLayer,
                chartData = chartData,
                selectedTransitDateTime = selectedTransitDateTime,
                selectedTabIndex = selectedTabIndex,
                selectedAspects = selectedAspects,
                showNatalAspects = showNatalAspects,
                showCelestialAspects = showCelestialAspects,
                onPlanetClick = { selectedPlanetName = it },
                onTransitPlanetClick = { selectedGroupedTransit = it },
                onTransitAspectClick = { t, n, a ->
                    selectedTransitAspectInfo = Triple(t, n, a)
                },
                onNatalAspectClick = { selectedNatalAspect = it }
            )

            // Tabs and tab content (hidden when Matrix view active)
            if (chartData != null && !showMatrixView) {
                Spacer(modifier = Modifier.height(16.dp))

                ChartTabSelector(
                    selectedTabIndex = selectedTabIndex,
                    onTabSelected = { selectedTabIndex = it }
                )

                renderTabContent(
                    selectedTabIndex = selectedTabIndex,
                    showTabContent = showTabContent,
                    captureChartForPdf = captureChartForPdf,
                    chartData = chartData,
                    person = person,
                    viewModel = viewModel,
                    selectedTransitDateTime = selectedTransitDateTime,
                    selectedTimeSpan = selectedTimeSpan,
                    selectedAspects = selectedAspects,
                    showCelestialAspects = showCelestialAspects,
                    qualitiesGraphicsLayer = qualitiesGraphicsLayer,
                    housesGraphicsLayer = housesGraphicsLayer,
                    aspectsGraphicsLayers = aspectsGraphicsLayers,
                    onDateTimeChange = { newDateTime ->
                        selectedTransitDateTime = newDateTime
                        viewModel.updateTransitPreferences(newDateTime, selectedTimeSpan.name)
                    },
                    onTimeSpanChange = { newSpan ->
                        selectedTimeSpan = newSpan
                        viewModel.updateTransitPreferences(selectedTransitDateTime, newSpan.name)
                    },
                    onHealthForecastClick = onHealthForecastClick
                )
            }
        }

        // Back to top button
        BackToTopButton(
            visible = showBackToTop,
            onClick = {
                coroutineScope.launch {
                    scrollState.animateScrollTo(0)
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 100.dp, end = 16.dp)
        )
    }

    // All chart dialogs
    ChartDialogsHandler(
        selectedPlanet = selectedPlanet,
        chartData = chartData,
        onPlanetDismiss = { selectedPlanetName = null },
        selectedGroupedTransit = selectedGroupedTransit,
        onGroupedTransitDismiss = { selectedGroupedTransit = null },
        selectedTransitAspectInfo = selectedTransitAspectInfo,
        onTransitAspectDismiss = { selectedTransitAspectInfo = null },
        selectedNatalAspect = selectedNatalAspect,
        onNatalAspectDismiss = { selectedNatalAspect = null }
    )
}

@Composable
private fun renderChartView(
    showMatrixView: Boolean,
    person: Person,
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
    onPlanetClick: (String) -> Unit,
    onTransitPlanetClick: (GroupedTransitAspects?) -> Unit,
    onTransitAspectClick: (String, String, String) -> Unit,
    onNatalAspectClick: (ChartAspect?) -> Unit
) {
    if (showMatrixView) {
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
                    modifier = Modifier.fillMaxWidth()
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
                scrollToPosition = null,
                onScrollComplete = {}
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
                isTransitView = selectedTabIndex == 3,
                person = person
            )
        }
    }
}

@Composable
private fun renderTabContent(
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
        // Qualities tab
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (selectedTabIndex == 0) 1f else 0f)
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

        // Houses tab
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (selectedTabIndex == 1) 1f else 0f)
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

        // Aspects tab
        if (!captureChartForPdf) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(if (selectedTabIndex == 2) 1f else 0f)
            ) {
                if (showTabContent) {
                    AspectsTable(
                        chartData = chartData,
                        showFilters = true,
                        pageIndex = 0,
                        aspectsPerPage = Int.MAX_VALUE
                    )
                }
            }
        } else {
            for (pageIndex in aspectsGraphicsLayers.indices) {
                val layer = aspectsGraphicsLayers[pageIndex]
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

        // Transits tab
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
    }
}
