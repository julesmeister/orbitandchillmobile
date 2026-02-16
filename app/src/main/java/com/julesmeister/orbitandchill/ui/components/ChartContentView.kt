package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chart.*
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import java.time.LocalDateTime
import kotlinx.coroutines.launch

/**
 * Main chart content view with tabbed interface
 * Displays natal chart with Qualities, Aspects, and Transits tabs
 * Refactored from 519 lines to ~180 lines with modular components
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

    // Birth time navigator state
    var overrideBirthDateTime by remember(person.id) {
        mutableStateOf<LocalDateTime?>(null)
    }
    var natalTimeSpan by remember(person.id) {
        mutableStateOf(TimeSpan.ONE_MONTH)
    }

    // Filter states
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }
    var showNatalAspects by remember { mutableStateOf(true) }
    var showCelestialAspects by remember { mutableStateOf(false) }
    var showMatrixView by remember { mutableStateOf(false) }
    var selectedPlanets by remember {
        mutableStateOf(setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"))
    }

    // UI states
    var showTabContent by remember { mutableStateOf(true) }
    LaunchedEffect(selectedTabIndex) {
        showTabContent = false
        kotlinx.coroutines.delay(30)
        showTabContent = true

        // Clear all chart dialog state when switching tabs to prevent dialog conflicts
        // This ensures QualitiesTable/HousesTable/AspectsTable dialogs work independently
        selectedPlanetName = null
        selectedGroupedTransit = null
        selectedTransitAspectInfo = null
        selectedNatalAspect = null
    }

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val showBackToTop by remember {
        derivedStateOf { showMatrixView && scrollState.value > 500 }
    }

    // ===== GRAPHICS LAYERS FOR PDF CAPTURE =====
    val aspectPages = if (chartData != null) {
        val totalAspects = chartData.aspects.size
        (totalAspects + 11) / 12  // Ceiling division
    } else 0

    val graphicsLayers = setupPdfCaptureGraphicsLayers(aspectPages)

    // ===== PDF CAPTURE LOGIC =====
    ChartPdfCaptureEffect(
        captureChartForPdf = captureChartForPdf,
        graphicsLayers = graphicsLayers,
        showMatrixView = showMatrixView,
        onMatrixViewChange = { showMatrixView = it },
        onCaptureComplete = onChartCaptured
    )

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
                        graphicsLayers.headerGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(graphicsLayers.headerGraphicsLayer)
                    }
            ) {
                ChartHeader(person = person, chartData = chartData)
            }

            // Birth time navigator (shown on all tabs except Transits which has its own navigator)
            if (chartData != null && selectedTabIndex != 3) {
                Spacer(modifier = Modifier.height(8.dp))
                NatalTimeNavigator(
                    selectedDateTime = overrideBirthDateTime ?: person.birthDateTime,
                    originalBirthDateTime = person.birthDateTime,
                    onDateTimeChange = { newDateTime ->
                        overrideBirthDateTime = newDateTime
                        viewModel.calculateChartWithDateTime(newDateTime)
                    },
                    onReset = {
                        overrideBirthDateTime = null
                        viewModel.resetChart()
                    },
                    onSave = {
                        val dateTimeToSave = overrideBirthDateTime ?: return@NatalTimeNavigator
                        viewModel.updateBirthDateTime(dateTimeToSave)
                        overrideBirthDateTime = null
                    },
                    selectedTimeSpan = natalTimeSpan,
                    onTimeSpanChange = { natalTimeSpan = it }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Aspect filter buttons - pulled closer to header with negative margin
            if (chartData != null) {
                val aspectCounts = calculateAspectCounts(
                    chartData = chartData,
                    selectedTabIndex = selectedTabIndex,
                    selectedTransitDateTime = selectedTransitDateTime,
                    showCelestialAspects = showCelestialAspects,
                    showNatalAspects = showNatalAspects
                )

                Box(modifier = Modifier.padding(top = 4.dp)) {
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
                        aspectCounts = aspectCounts,
                        hideNonMatrixFilters = showMatrixView,
                        selectedPlanets = selectedPlanets,
                        onPlanetsChanged = { selectedPlanets = it }
                    )
                }
            }

            // Matrix or Natal Chart view
            renderChartView(
                showMatrixView = showMatrixView,
                person = person,
                scrollState = scrollState,
                coroutineScope = coroutineScope,
                matrixGraphicsLayer = graphicsLayers.matrixGraphicsLayer,
                chartGraphicsLayer = graphicsLayers.chartGraphicsLayer,
                chartData = chartData,
                selectedTransitDateTime = selectedTransitDateTime,
                selectedTabIndex = selectedTabIndex,
                selectedAspects = selectedAspects,
                showNatalAspects = showNatalAspects,
                showCelestialAspects = showCelestialAspects,
                selectedPlanets = selectedPlanets,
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
                    qualitiesGraphicsLayer = graphicsLayers.qualitiesGraphicsLayer,
                    housesGraphicsLayer = graphicsLayers.housesGraphicsLayer,
                    aspectsGraphicsLayers = graphicsLayers.aspectsGraphicsLayers,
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

/**
 * Calculate aspect counts for filter buttons
 */
@Composable
private fun calculateAspectCounts(
    chartData: NatalChartData,
    selectedTabIndex: Int,
    selectedTransitDateTime: java.time.LocalDateTime,
    showCelestialAspects: Boolean,
    showNatalAspects: Boolean
): Map<String, Int> {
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

    return remember(chartData, selectedTabIndex, cachedCurrentTransits, showCelestialAspects, showNatalAspects) {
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
}
