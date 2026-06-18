package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.BackToTopButton
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.ChartHeader
import com.julesmeister.orbitandchill.ui.components.PdfCaptureGraphicsLayers
import com.julesmeister.orbitandchill.ui.components.calculateAspectCounts
import com.julesmeister.orbitandchill.ui.components.renderChartView
import com.julesmeister.orbitandchill.ui.components.renderTabContent
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import java.time.LocalDateTime
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ChartBodyContent(
    // Layout
    paddingValues: PaddingValues,
    scrollState: ScrollState,
    coroutineScope: CoroutineScope,
    // Person / Data
    person: Person?,
    chartData: NatalChartData?,
    chartSystem: ChartSystemType,
    onSystemChanged: ((ChartSystemType) -> Unit)?,
    // Visibility flags
    showBirthNavigator: Boolean,
    showAspectFilters: Boolean,
    showChartView: Boolean,
    showMatrixView: Boolean,
    showBackToTop: Boolean,
    // Filter state
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showNatalAspects: Boolean,
    onNatalAspectsChanged: (Boolean) -> Unit,
    showCelestialAspects: Boolean,
    onCelestialAspectsChanged: (Boolean) -> Unit,
    onMatrixViewChanged: (Boolean) -> Unit,
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit,
    headerFiltersVisible: Boolean,
    onFiltersVisibilityToggled: () -> Unit,
    snackbarHostState: androidx.compose.material3.SnackbarHostState?,
    // Birth time navigator
    overrideBirthDateTime: LocalDateTime?,
    onOverrideBirthDateTime: (LocalDateTime?) -> Unit,
    natalTimeSpan: TimeSpan,
    onNatalTimeSpan: (TimeSpan) -> Unit,
    viewModel: ChartViewModel,
    // Transit / Tabs
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    selectedTransitDateTime: LocalDateTime,
    selectedTimeSpan: TimeSpan,
    captureChartForPdf: Boolean,
    // Graphics layers
    graphicsLayers: PdfCaptureGraphicsLayers,
    // Callbacks
    onPlanetClick: (String) -> Unit,
    onTransitPlanetClick: (GroupedTransitAspects) -> Unit,
    onTransitAspectClick: (transitPlanet: String, natalPlanet: String, aspect: String) -> Unit,
    onNatalAspectClick: (ChartAspect) -> Unit,
    onDateTimeChange: (LocalDateTime) -> Unit,
    onTimeSpanChange: (TimeSpan) -> Unit,
    onHealthForecastClick: () -> Unit,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit,
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit,
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit,
    onNinePalacesInfoClick: (com.julesmeister.orbitandchill.data.QimenChart) -> Unit,
    onMainPalaceInfoClick: () -> Unit
) {
    var lastClearedAspects by remember { mutableStateOf<Set<String>?>(null) }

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
                ChartHeader(
                    person = person,
                    chartData = chartData,
                    chartSystem = chartSystem,
                    onSystemChanged = onSystemChanged
                )
            }

            BannerAdView()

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
                                onOverrideBirthDateTime(newDateTime)
                                viewModel.calculateChartWithDateTime(newDateTime)
                            },
                            onReset = {
                                onOverrideBirthDateTime(null)
                                viewModel.resetChart()
                            },
                            onSave = {
                                val dateTimeToSave = overrideBirthDateTime ?: return@NatalTimeNavigator
                                viewModel.updateBirthDateTime(dateTimeToSave)
                                onOverrideBirthDateTime(null)
                            },
                            selectedTimeSpan = natalTimeSpan,
                            onTimeSpanChange = { onNatalTimeSpan(it) }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }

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
                                                    onAspectsChanged(toRestore)
                                                    lastClearedAspects = null
                                                }
                                            }
                                        }
                                    }
                                } else if (isRestoring) {
                                    lastClearedAspects = null
                                }
                                onAspectsChanged(newAspects)
                            },
                            showNatalAspects = showNatalAspects,
                            onNatalAspectsChanged = { onNatalAspectsChanged(it) },
                            showCelestialAspects = showCelestialAspects,
                            onCelestialAspectsChanged = { onCelestialAspectsChanged(it) },
                            showMatrixView = showMatrixView,
                            onMatrixViewChanged = { onMatrixViewChanged(it) },
                            isTransitView = selectedTabIndex == 3,
                            aspectCounts = aspectCounts,
                            hideNonMatrixFilters = showMatrixView,
                            restoreAspects = lastClearedAspects,
                            selectedPlanets = selectedPlanets,
                            onPlanetsChanged = { onPlanetsChanged(it) },
                            filtersVisible = headerFiltersVisible,
                            onFiltersVisibilityChanged = { onFiltersVisibilityToggled() }
                        )
                    }
                }
            }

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
                    onPlanetClick = { onPlanetClick(it) },
                    onTransitPlanetClick = { it?.let { tp -> onTransitPlanetClick(tp) } },
                    onTransitAspectClick = { t, n, a -> onTransitAspectClick(t, n, a) },
                    onNatalAspectClick = { it?.let { na -> onNatalAspectClick(na) } }
                )
            }

            if (chartData != null && !showMatrixView) {
                Spacer(modifier = Modifier.height(16.dp))

                ChartTabSelector(
                    selectedTabIndex = selectedTabIndex,
                    onTabSelected = { onTabSelected(it) }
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
                    onDateTimeChange = { onDateTimeChange(it) },
                    onTimeSpanChange = { onTimeSpanChange(it) },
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
}
