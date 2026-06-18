package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chart.ChartBodyContent
import com.julesmeister.orbitandchill.ui.components.chart.ChartDialogsHandler
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.util.UserPreferences
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import java.time.LocalDateTime
import kotlinx.coroutines.launch

private val TABS_HIDING_NAVIGATOR = setOf(3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13)
private val TABS_HIDING_FILTERS = setOf(4, 5, 6, 7, 8, 9, 10, 11, 12, 13)
private val TABS_HIDING_CHART = setOf(4, 5, 6, 7, 8, 9, 10, 11, 12, 13)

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
    isExportingCareerPdf: Boolean = false,
    isExportingCareerImage: Boolean = false,
    onCareerExportComplete: (path: String, isImage: Boolean) -> Unit = { _, _ -> },
    onCareerExportError: (message: String) -> Unit = { _ -> },
    snackbarHostState: androidx.compose.material3.SnackbarHostState? = null
) {
    val prefsContext = androidx.compose.ui.platform.LocalContext.current

    // ===== STATE MANAGEMENT =====
    var selectedPlanetName by remember { mutableStateOf<String?>(null) }
    val selectedPlanet = chartData?.planets?.find { it.name == selectedPlanetName }
    var selectedTabIndex by remember { mutableIntStateOf(AstroPreferences.getChartTabIndex(prefsContext)) }

    LaunchedEffect(selectedTabIndex) { AstroPreferences.saveChartTabIndex(prefsContext, selectedTabIndex) }

    var selectedGroupedTransit by remember { mutableStateOf<GroupedTransitAspects?>(null) }
    var selectedTransitAspectInfo by remember { mutableStateOf<Triple<String, String, String>?>(null) }
    var selectedNatalAspect by remember { mutableStateOf<ChartAspect?>(null) }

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

    var overrideBirthDateTime by remember(rememberKey) {
        mutableStateOf<LocalDateTime?>(null)
    }
    var natalTimeSpan by remember(rememberKey) {
        mutableStateOf(TimeSpan.ONE_MONTH)
    }

    // Filter states (persisted in SharedPreferences)
    var selectedAspects by remember {
        mutableStateOf(UserPreferences.getChartSelectedAspects(prefsContext))
    }
    var showNatalAspects by remember {
        mutableStateOf(UserPreferences.getChartShowNatal(prefsContext))
    }
    var showCelestialAspects by remember {
        mutableStateOf(UserPreferences.getChartShowCelestial(prefsContext))
    }
    var showMatrixView by remember { mutableStateOf(false) }
    var selectedPlanets by remember {
        mutableStateOf(UserPreferences.getChartSelectedPlanets(prefsContext))
    }
    var headerFiltersVisible by remember {
        mutableStateOf(UserPreferences.getChartFiltersVisible(prefsContext))
    }

    // Persist filter state
    LaunchedEffect(selectedAspects) { UserPreferences.saveChartSelectedAspects(prefsContext, selectedAspects) }
    LaunchedEffect(selectedPlanets) { UserPreferences.saveChartSelectedPlanets(prefsContext, selectedPlanets) }
    LaunchedEffect(showCelestialAspects) { UserPreferences.saveChartShowCelestial(prefsContext, showCelestialAspects) }
    LaunchedEffect(showNatalAspects) { UserPreferences.saveChartShowNatal(prefsContext, showNatalAspects) }
    LaunchedEffect(headerFiltersVisible) { UserPreferences.saveChartFiltersVisible(prefsContext, headerFiltersVisible) }

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(selectedTabIndex) {
        selectedPlanetName = null
        selectedGroupedTransit = null
        selectedTransitAspectInfo = null
        selectedNatalAspect = null
        if (selectedTabIndex >= 5) {
            scrollState.animateScrollTo(0)
        }
    }

    // Derived visibility flags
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
        (totalAspects + 11) / 12
    } else 0

    val graphicsLayers = setupPdfCaptureGraphicsLayers(aspectPages)

    ChartPdfCaptureEffect(
        captureChartForPdf = captureChartForPdf,
        graphicsLayers = graphicsLayers,
        showMatrixView = showMatrixView,
        onMatrixViewChange = { showMatrixView = it },
        onCaptureComplete = onChartCaptured
    )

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
    ChartBodyContent(
        paddingValues = paddingValues,
        scrollState = scrollState,
        coroutineScope = coroutineScope,
        person = person,
        chartData = chartData,
        chartSystem = chartSystem,
        onSystemChanged = onSystemChanged,
        showBirthNavigator = showBirthNavigator,
        showAspectFilters = showAspectFilters,
        showChartView = showChartView,
        showMatrixView = showMatrixView,
        showBackToTop = showBackToTop,
        selectedAspects = selectedAspects,
        onAspectsChanged = { selectedAspects = it },
        showNatalAspects = showNatalAspects,
        onNatalAspectsChanged = { showNatalAspects = it },
        showCelestialAspects = showCelestialAspects,
        onCelestialAspectsChanged = { showCelestialAspects = it },
        onMatrixViewChanged = { showMatrixView = it },
        selectedPlanets = selectedPlanets,
        onPlanetsChanged = { selectedPlanets = it },
        headerFiltersVisible = headerFiltersVisible,
        onFiltersVisibilityToggled = { headerFiltersVisible = !headerFiltersVisible },
        snackbarHostState = snackbarHostState,
        overrideBirthDateTime = overrideBirthDateTime,
        onOverrideBirthDateTime = { overrideBirthDateTime = it },
        natalTimeSpan = natalTimeSpan,
        onNatalTimeSpan = { natalTimeSpan = it },
        viewModel = viewModel,
        selectedTabIndex = selectedTabIndex,
        onTabSelected = { selectedTabIndex = it },
        selectedTransitDateTime = selectedTransitDateTime,
        selectedTimeSpan = selectedTimeSpan,
        captureChartForPdf = captureChartForPdf,
        graphicsLayers = graphicsLayers,
        onPlanetClick = { selectedPlanetName = it },
        onTransitPlanetClick = { selectedGroupedTransit = it },
        onTransitAspectClick = { t, n, a -> selectedTransitAspectInfo = Triple(t, n, a) },
        onNatalAspectClick = { selectedNatalAspect = it },
        onDateTimeChange = { dt -> selectedTransitDateTime = dt; viewModel.updateTransitPreferences(dt, selectedTimeSpan.name) },
        onTimeSpanChange = { span -> selectedTimeSpan = span; viewModel.updateTransitPreferences(selectedTransitDateTime, span.name) },
        onHealthForecastClick = onHealthForecastClick,
        onPillarsInfoClick = onPillarsInfoClick,
        onLuckPillarInfoClick = onLuckPillarInfoClick,
        onHiddenStemInfoClick = onHiddenStemInfoClick,
        onNinePalacesInfoClick = onNinePalacesInfoClick,
        onMainPalaceInfoClick = onMainPalaceInfoClick
    )

    // ===== DIALOGS =====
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
