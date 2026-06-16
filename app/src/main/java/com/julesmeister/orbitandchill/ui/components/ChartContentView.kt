package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import com.julesmeister.orbitandchill.ui.components.FILTER_PLANET_DATA
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chart.*
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import java.time.LocalDateTime
import kotlinx.coroutines.launch

// Pre-allocated constant sets — avoids creating new Sets on every recomposition frame
private val TABS_HIDING_NAVIGATOR = setOf(3, 5, 6, 7, 8, 9, 10, 11, 12, 13) // Transits, Life Story, Career, Love, Matrix, Human Design, Astrocartography, Bazi, Qimen, Vedic Life
private val TABS_HIDING_FILTERS = setOf(5, 6, 7, 8, 9, 10, 11, 12, 13)       // Life Story, Career, Love, Matrix, Human Design, Astrocartography, Bazi, Qimen, Vedic Life
private val TABS_HIDING_CHART = setOf(5, 6, 7, 8, 9, 10, 11, 12, 13)          // Life Story, Career, Love, Matrix, Human Design, Astrocartography, Bazi, Qimen, Vedic Life

/**
 * Main chart content view with tabbed interface
 * Displays natal chart with Qualities, Aspects, and Transits tabs
 * Refactored from 519 lines to ~180 lines with modular components
 */
@Composable
fun ChartContentView(
    person: Person?,
    paddingValues: PaddingValues,
    chartData: NatalChartData? = null,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    chartSystem: ChartSystemType = ChartSystemType.PLACIDUS,
    onSystemChanged: ((ChartSystemType) -> Unit)? = null,
    onHealthForecastClick: () -> Unit = {},
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {},
    onNinePalacesInfoClick: (com.julesmeister.orbitandchill.data.QimenChart) -> Unit = {},
    onMainPalaceInfoClick: () -> Unit = {},
    captureChartForPdf: Boolean = false,
    onChartCaptured: (
        headerBitmap: android.graphics.Bitmap,
        chartBitmap: android.graphics.Bitmap,
        qualitiesBitmap: android.graphics.Bitmap,
        housesBitmap: android.graphics.Bitmap,
        aspectsBitmaps: List<android.graphics.Bitmap>,
        matrixBitmap: android.graphics.Bitmap?
    ) -> Unit = { _, _, _, _, _, _ -> },
    // Career export
    isExportingCareerPdf: Boolean = false,
    isExportingCareerImage: Boolean = false,
    onCareerExportComplete: (path: String, isImage: Boolean) -> Unit = { _, _ -> },
    onCareerExportError: (message: String) -> Unit = { _ -> },
    snackbarHostState: androidx.compose.material3.SnackbarHostState? = null
) {
    // Context for SharedPreferences access
    val prefsContext = androidx.compose.ui.platform.LocalContext.current

    // ===== STATE MANAGEMENT =====
    var selectedPlanetName by remember { mutableStateOf<String?>(null) }
    val selectedPlanet = chartData?.planets?.find { it.name == selectedPlanetName }
    var selectedTabIndex by remember { mutableIntStateOf(AstroPreferences.getChartTabIndex(prefsContext)) }

    // Persist tab index
    LaunchedEffect(selectedTabIndex) { AstroPreferences.saveChartTabIndex(prefsContext, selectedTabIndex) }

    // Dialog states
    var selectedGroupedTransit by remember { mutableStateOf<GroupedTransitAspects?>(null) }
    var selectedTransitAspectInfo by remember { mutableStateOf<Triple<String, String, String>?>(null) }
    var selectedNatalAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Transit time slider state - use person ID if available, otherwise use chart data hash
    val rememberKey = person?.id ?: chartData?.hashCode() ?: 0
    var selectedTransitDateTime by remember(rememberKey) {
        mutableStateOf(person?.selectedTransitDateTime ?: java.time.LocalDateTime.now())
    }
    var selectedTimeSpan by remember(rememberKey) {
        mutableStateOf(
            try {
                TimeSpan.valueOf(person?.selectedTransitTimeSpan ?: "ONE_MONTH")
            } catch (e: Exception) {
                TimeSpan.ONE_MONTH
            }
        )
    }

    // Birth time navigator state - only relevant when person is not null
    var overrideBirthDateTime by remember(rememberKey) {
        mutableStateOf<LocalDateTime?>(null)
    }
    var natalTimeSpan by remember(rememberKey) {
        mutableStateOf(TimeSpan.ONE_MONTH)
    }

    // Filter states (persisted in SharedPreferences)
    var selectedAspects by remember {
        mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getChartSelectedAspects(prefsContext))
    }
    var showNatalAspects by remember {
        mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getChartShowNatal(prefsContext))
    }
    var showCelestialAspects by remember {
        mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getChartShowCelestial(prefsContext))
    }
    var showMatrixView by remember { mutableStateOf(false) }
    var selectedPlanets by remember {
        mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getChartSelectedPlanets(prefsContext))
    }
    var headerFiltersVisible by remember { mutableStateOf(true) }

    // Remember what was cleared so the Clear All chip can toggle into Restore
    var lastClearedAspects by remember { mutableStateOf<Set<String>?>(null) }

    // Persist filter state whenever it changes
    LaunchedEffect(selectedAspects) {
        com.julesmeister.orbitandchill.util.UserPreferences.saveChartSelectedAspects(prefsContext, selectedAspects)
    }
    LaunchedEffect(selectedPlanets) {
        com.julesmeister.orbitandchill.util.UserPreferences.saveChartSelectedPlanets(prefsContext, selectedPlanets)
    }
    LaunchedEffect(showCelestialAspects) {
        com.julesmeister.orbitandchill.util.UserPreferences.saveChartShowCelestial(prefsContext, showCelestialAspects)
    }
    LaunchedEffect(showNatalAspects) {
        com.julesmeister.orbitandchill.util.UserPreferences.saveChartShowNatal(prefsContext, showNatalAspects)
    }

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()

    // Clear dialog state when switching tabs to prevent dialog conflicts
    LaunchedEffect(selectedTabIndex) {
        selectedPlanetName = null
        selectedGroupedTransit = null
        selectedTransitAspectInfo = null
        selectedNatalAspect = null
        // Auto-scroll to top when switching to tabs that hide the chart (Bazi, Qimen, etc.)
        if (selectedTabIndex >= 5) {
            scrollState.animateScrollTo(0)
        }
    }

    // Pre-compute visibility flags with derivedStateOf to avoid recomposition churn
    // Birth navigator only shows when person is not null (not in current day mode)
    val showBirthNavigator by remember {
        derivedStateOf { person != null && chartData != null && selectedTabIndex !in TABS_HIDING_NAVIGATOR }
    }
    val showAspectFilters by remember {
        derivedStateOf { chartData != null && selectedTabIndex !in TABS_HIDING_FILTERS }
    }
    val showChartView by remember {
        derivedStateOf { selectedTabIndex !in TABS_HIDING_CHART }
    }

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

    // Career export effect - handles both PDF and Image export (only when person is available)
    if (chartData != null && person != null) {
        com.julesmeister.orbitandchill.ui.components.career.CareerExportEffect(
            isExportingPdf = isExportingCareerPdf,
            isExportingImage = isExportingCareerImage,
            person = person,
            chartData = chartData,
            selectedTabIndex = selectedTabIndex,
            onTabChange = { selectedTabIndex = it },
            onExportComplete = onCareerExportComplete,
            onExportError = onCareerExportError,
            careerGraphicsLayer = graphicsLayers.careerGraphicsLayer
        )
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
                        graphicsLayers.headerGraphicsLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(graphicsLayers.headerGraphicsLayer)
                    }
            ) {
                ChartHeader(person = person, chartData = chartData, chartSystem = chartSystem, onSystemChanged = onSystemChanged)
            }

            BannerAdView()

            // Birth time navigator (animated slide in/out)
            if (person != null) {
                AnimatedVisibility(
                    visible = showBirthNavigator,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column {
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
                }
            }

            // Aspect filter buttons (animated slide in/out)
            AnimatedVisibility(
                visible = showAspectFilters,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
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
                            onAspectsChanged = { newAspects ->
                                val previouslySelected = selectedAspects
                                val isRestoring = newAspects == lastClearedAspects && previouslySelected.isEmpty()
                                if (newAspects.isEmpty() && previouslySelected.isNotEmpty()) {
                                    // Clear All: remember what was cleared and show snackbar
                                    lastClearedAspects = previouslySelected
                                    val count = previouslySelected.size
                                    snackbarHostState?.let { host ->
                                        coroutineScope.launch {
                                            val result = host.showSnackbar(
                                                message = "Cleared $count aspect ${if (count == 1) "line" else "lines"}",
                                                actionLabel = "Restore",
                                                duration = androidx.compose.material3.SnackbarDuration.Short
                                            )
                                            if (result == androidx.compose.material3.SnackbarResult.ActionPerformed) {
                                                val toRestore = lastClearedAspects
                                                if (toRestore != null) {
                                                    selectedAspects = toRestore
                                                    lastClearedAspects = null
                                                }
                                            }
                                        }
                                    }
                                } else if (isRestoring) {
                                    lastClearedAspects = null
                                }
                                selectedAspects = newAspects
                            },
                            showNatalAspects = showNatalAspects,
                            onNatalAspectsChanged = { showNatalAspects = it },
                            showCelestialAspects = showCelestialAspects,
                            onCelestialAspectsChanged = { showCelestialAspects = it },
                            showMatrixView = showMatrixView,
                            onMatrixViewChanged = { showMatrixView = it },
                            isTransitView = selectedTabIndex == 3,
                            aspectCounts = aspectCounts,
                            hideNonMatrixFilters = showMatrixView,
                            restoreAspects = lastClearedAspects,
                            selectedPlanets = selectedPlanets,
                            onPlanetsChanged = { selectedPlanets = it },
                            filtersVisible = headerFiltersVisible,
                            onFiltersVisibilityChanged = { headerFiltersVisible = !headerFiltersVisible }
                        )
                    }
                }
            }

            // Chart view (animated slide in/out)
            AnimatedVisibility(
                visible = showChartView,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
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
            }

            // Tabs and tab content (hidden when Matrix view active)
            if (chartData != null && !showMatrixView) {
                Spacer(modifier = Modifier.height(16.dp))

                ChartTabSelector(
                    selectedTabIndex = selectedTabIndex,
                    onTabSelected = { selectedTabIndex = it }
                )

                renderTabContent(
                    selectedTabIndex = selectedTabIndex,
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
                    careerGraphicsLayer = graphicsLayers.careerGraphicsLayer,
                    onDateTimeChange = { newDateTime ->
                        selectedTransitDateTime = newDateTime
                        viewModel.updateTransitPreferences(newDateTime, selectedTimeSpan.name)
                    },
                    onTimeSpanChange = { newSpan ->
                        selectedTimeSpan = newSpan
                        viewModel.updateTransitPreferences(selectedTransitDateTime, newSpan.name)
                    },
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
