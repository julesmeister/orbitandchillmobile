package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.ui.components.chart.AspectFilterButtons
import com.julesmeister.orbitandchill.ui.components.chart.ChartTabSelector
import com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView
import kotlinx.coroutines.delay

/**
 * Main chart content view with tabbed interface
 * Displays natal chart with Qualities, Aspects, and Transits tabs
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
        aspectsBitmaps: List<android.graphics.Bitmap>
    ) -> Unit = { _, _, _, _, _ -> }
) {

    var selectedPlanetName by remember { mutableStateOf<String?>(null) }
    val selectedPlanet = chartData?.planets?.find { it.name == selectedPlanetName }
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Transit grouped aspects selection state
    var selectedGroupedTransit by remember { mutableStateOf<com.julesmeister.orbitandchill.data.GroupedTransitAspects?>(null) }

    // Selected transit aspect from clicking aspect line
    var selectedTransitAspectInfo by remember { mutableStateOf<Triple<String, String, String>?>(null) } // (transitPlanet, natalPlanet, aspectType)

    // Selected natal aspect from clicking aspect line
    var selectedNatalAspect by remember { mutableStateOf<com.julesmeister.orbitandchill.data.ChartAspect?>(null) }

    // Transit time slider state - load from persisted values or default to current time
    var selectedTransitDateTime by remember(person.id) {
        mutableStateOf(person.selectedTransitDateTime ?: java.time.LocalDateTime.now())
    }

    // Transit time span state - load from persisted value or default to ONE_MONTH
    var selectedTimeSpan by remember(person.id) {
        mutableStateOf(
            try {
                com.julesmeister.orbitandchill.ui.components.transit.TimeSpan.valueOf(
                    person.selectedTransitTimeSpan ?: "ONE_MONTH"
                )
            } catch (e: Exception) {
                com.julesmeister.orbitandchill.ui.components.transit.TimeSpan.ONE_MONTH
            }
        )
    }

    // Aspect filter state - all aspects enabled by default
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Natal aspects visibility - enabled by default, only used in transit view
    var showNatalAspects by remember { mutableStateOf(true) }

    // Celestial aspects visibility - disabled by default (Lilith, Chiron, Nodes, etc.)
    var showCelestialAspects by remember { mutableStateOf(false) }

    // Matrix view toggle - shows Matrix of Destiny instead of natal chart
    var showMatrixView by remember { mutableStateOf(false) }

    // Progressive loading state - show tab content only (removed header/chart animations for performance)
    var showTabContent by remember { mutableStateOf(true) }

    // Re-trigger tab content animation when switching tabs
    LaunchedEffect(selectedTabIndex) {
        showTabContent = false
        delay(30) // Quick animation for tab switches
        showTabContent = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            )
    ) {
        // Header - no animation for better scroll performance
        // Capture header with graphics layer for PDF export
        val headerGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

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
            // Celestial planet names - extracted once for reuse
            val celestialPlanets = remember {
                setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
            }

            // LAZY LOAD: Only calculate transits when on Transits tab (selectedTabIndex == 3)
            // This saves expensive calculations on Qualities, Houses, and Aspects tabs
            val cachedCurrentTransits = if (selectedTabIndex == 3) {
                remember(selectedTransitDateTime.withSecond(0).withNano(0)) {
                    com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
                }
            } else {
                null  // Don't calculate if not needed
            }

            // LAZY LOAD: Only calculate transit aspects when on Transits tab
            val cachedTransitAspects = if (selectedTabIndex == 3 && cachedCurrentTransits != null) {
                remember(cachedCurrentTransits, chartData.planets.hashCode(), chartData.houses.hashCode(), showCelestialAspects) {
                    // Filter planets based on celestial aspects setting
                    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")
                    val filteredPlanets = if (showCelestialAspects) {
                        chartData.planets
                    } else {
                        chartData.planets.filter { mainPlanets.contains(it.name.lowercase()) }
                    }

                    // Calculate only transit-to-natal aspects (no T2T)
                    com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                        transits = cachedCurrentTransits,
                        natalPlanets = filteredPlanets,
                        houses = chartData.houses
                    )
                }
            } else {
                emptyList()  // Empty list if not on Transits tab
            }

            // Calculate aspect counts with optimized logic - reuses cached transit aspects
            val aspectCounts = remember(chartData.aspects.hashCode(), selectedTabIndex, cachedTransitAspects.hashCode(), showCelestialAspects) {
                val counts = mutableMapOf<String, Int>()

                if (selectedTabIndex == 3) {
                    // Transit view - use cached transit aspects
                    cachedTransitAspects.groupingBy { it.aspectType.lowercase() }
                        .eachCount()
                        .forEach { (type, count) -> counts[type] = count }
                } else {
                    // Natal chart view - count natal aspects with optimized filtering
                    chartData.aspects
                        .filter { aspect ->
                            showCelestialAspects ||
                            !(celestialPlanets.contains(aspect.planet1.lowercase()) ||
                              celestialPlanets.contains(aspect.planet2.lowercase()))
                        }
                        .groupingBy { it.aspect.lowercase() }
                        .eachCount()
                        .forEach { (type, count) -> counts[type] = count }
                }
                counts
            }

            // Aspect filter buttons - no animation for better scroll performance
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

        // Chart visualization - using Canvas renderer only
        val chartGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

        // Graphics layers for capturing tab content
        val qualitiesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()
        val housesGraphicsLayer = androidx.compose.ui.graphics.rememberGraphicsLayer()

        // Calculate how many aspect pages we need
        val aspectPages = if (chartData != null) {
            calculateAspectPages(chartData, aspectsPerPage = 12)
        } else 1

        // Create graphics layers for each aspect page
        // Note: We create up to 5 layers (supporting up to 60 aspects = 5 pages)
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

        LaunchedEffect(captureChartForPdf) {
            if (captureChartForPdf) {
                // Give UI time to render all tabs
                delay(100)

                val headerBitmap = headerGraphicsLayer.toImageBitmap().asAndroidBitmap()
                val chartBitmap = chartGraphicsLayer.toImageBitmap().asAndroidBitmap()
                val qualitiesBitmap = qualitiesGraphicsLayer.toImageBitmap().asAndroidBitmap()
                val housesBitmap = housesGraphicsLayer.toImageBitmap().asAndroidBitmap()

                // Capture all aspect pages
                val aspectsBitmaps = aspectsGraphicsLayers.map { layer ->
                    layer.toImageBitmap().asAndroidBitmap()
                }

                onChartCaptured(headerBitmap, chartBitmap, qualitiesBitmap, housesBitmap, aspectsBitmaps)
            }
        }

        // Show Matrix of Destiny or Natal Chart based on toggle
        if (showMatrixView) {
            // Matrix of Destiny view
            MatrixOfDestinyCanvas(
                birthDate = person.birthDateTime.toLocalDate(),
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            // Normal natal chart view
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
                    onPlanetClick = { planetName -> selectedPlanetName = planetName },
                    onTransitPlanetClick = { groupedTransit -> selectedGroupedTransit = groupedTransit },
                    onTransitAspectClick = { transitPlanet, natalPlanet, aspectType ->
                        selectedTransitAspectInfo = Triple(transitPlanet, natalPlanet, aspectType)
                    },
                    onNatalAspectClick = { aspect -> selectedNatalAspect = aspect },
                    selectedAspects = selectedAspects,
                    showNatalAspects = showNatalAspects,
                    showCelestialAspects = showCelestialAspects,
                    isTransitView = selectedTabIndex == 3,
                    person = person
                )
            }
        }

        // Tabs and content
        if (chartData != null) {
            Spacer(modifier = Modifier.height(16.dp))

            // Tab selector - no animation for better scroll performance
            ChartTabSelector(
                selectedTabIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )

            // Render tabs - always render Qualities, Houses, and Aspects for PDF capture
            // Use Box overlay approach to keep all tabs composed but only show selected
            Box(modifier = Modifier.fillMaxWidth()) {
                // Qualities tab - always rendered for capture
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

                // Houses tab - always rendered for capture (Angular Points + House Cusps)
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

                // Aspects tab - render multiple pages for PDF, single view for app
                if (!captureChartForPdf) {
                    // Normal app view - single scrollable aspects table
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
                                aspectsPerPage = Int.MAX_VALUE  // Show all in app
                            )
                        }
                    }
                } else {
                    // PDF capture mode - render each page separately
                    for (pageIndex in aspectsGraphicsLayers.indices) {
                        val layer = aspectsGraphicsLayers[pageIndex]
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .alpha(0f)  // Hidden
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

                // Transits tab - only render when selected (not needed for PDF)
                if (selectedTabIndex == 3 && showTabContent) {
                    TransitsContent(
                        person = person,
                        chartData = chartData,
                        selectedDateTime = selectedTransitDateTime,
                        onDateTimeChange = { newDateTime ->
                            selectedTransitDateTime = newDateTime
                            viewModel.updateTransitPreferences(newDateTime, selectedTimeSpan.name)
                        },
                        selectedTimeSpan = selectedTimeSpan,
                        onTimeSpanChange = { newSpan ->
                            selectedTimeSpan = newSpan
                            viewModel.updateTransitPreferences(selectedTransitDateTime, newSpan.name)
                        },
                        externalSelectedAspects = selectedAspects,
                        showCelestialAspects = showCelestialAspects,
                        onHealthForecastClick = onHealthForecastClick
                    )
                }
            }
        }
    }

    // Natal planet info dialog - using bubble-based DignityInfoDialog
    if (selectedPlanet != null) {
        val dignity = DignityInterpretationService.getDignity(
            selectedPlanet.name.lowercase(),
            selectedPlanet.sign.lowercase()
        )
        DignityInfoDialog(
            planet = selectedPlanet,
            dignity = dignity,
            houses = chartData?.houses ?: emptyList(),  // Pass houses for rulership info
            onDismiss = { selectedPlanetName = null }
        )
    }

    // Grouped transit dialog
    selectedGroupedTransit?.let { groupedTransit ->
        GroupedTransitDialog(
            groupedTransit = groupedTransit,
            onDismiss = { selectedGroupedTransit = null }
        )
    }

    // Transit aspect info dialog (from clicking aspect line)
    selectedTransitAspectInfo?.let { (transitPlanet, natalPlanet, aspectType) ->
        // Create a TransitAspect object for the dialog
        val transitAspect = com.julesmeister.orbitandchill.data.TransitAspect(
            transitingPlanet = transitPlanet,
            natalPlanet = natalPlanet,
            aspectType = aspectType,
            orb = 0.0,  // We don't have this from the click, but it's OK
            applying = true,  // Default assumption
            transitDegree = 0.0,  // Not available from chart click
            natalDegree = 0.0,  // Not available from chart click
            exactDate = null  // Not available from chart click
        )

        TransitAspectDialog(
            transitAspect = transitAspect,
            onDismiss = { selectedTransitAspectInfo = null }
        )
    }

    // Natal aspect info dialog (from clicking natal aspect line)
    selectedNatalAspect?.let { aspect ->
        AspectInfoDialog(
            aspect = aspect,
            onDismiss = { selectedNatalAspect = null }
        )
    }
}
