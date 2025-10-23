package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.ui.components.chart.AspectFilterButtons
import com.julesmeister.orbitandchill.ui.components.chart.ChartTabSelector
import com.julesmeister.orbitandchill.ui.components.chart.ChartCanvasView
import com.julesmeister.orbitandchill.ui.components.chart.ChartWebView
import kotlinx.coroutines.delay

/**
 * Main chart content view with tabbed interface
 * Displays natal chart with Qualities, Aspects, and Transits tabs
 */
@Composable
fun ChartContentView(
    person: Person,
    chartSvg: String,
    paddingValues: PaddingValues,
    chartData: NatalChartData? = null,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onHealthForecastClick: () -> Unit = {}
) {
    val recomposeStart = System.currentTimeMillis()
    val threadId = Thread.currentThread().id
    android.util.Log.d("PERF_COMPOSE", "🔄 ChartContentView START [thread=$threadId] for person: ${person.name}")

    // Track if we're blocking the main thread
    DisposableEffect(Unit) {
        android.util.Log.d("PERF_COMPOSE", "✅ ChartContentView ENTERED composition")
        onDispose {
            android.util.Log.d("PERF_COMPOSE", "🗑️ ChartContentView DISPOSED")
        }
    }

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

    // Progressive loading state - show tab content only (removed header/chart animations for performance)
    var showTabContent by remember { mutableStateOf(true) }

    // Re-trigger tab content animation when switching tabs
    LaunchedEffect(selectedTabIndex) {
        showTabContent = false
        delay(30) // Quick animation for tab switches
        showTabContent = true
    }

    // Force light mode
    val isDarkMode = false

    // Generate cache key based on all factors that affect SVG generation
    // NOTE: Don't include selectedTabIndex directly - Qualities and Aspects use the SAME natal chart!
    // Only differentiate when on Transits tab (which needs a bi-wheel chart)
    val cacheKey = remember(person.id, selectedTabIndex == 2, selectedAspects, showNatalAspects, showCelestialAspects, selectedTransitDateTime) {
        buildString {
            append("person:${person.id}")  // Include person ID in cache key
            append("|type:${if (selectedTabIndex == 2) "transit" else "natal"}")  // Only distinguish natal vs transit
            append("|aspects:${selectedAspects.sorted().joinToString(",")}")
            append("|natal:$showNatalAspects")
            append("|celestial:$showCelestialAspects")
            if (selectedTabIndex == 2) {
                // For transit view, include date/time in key (rounded to minute for caching)
                append("|time:${selectedTransitDateTime.withSecond(0).withNano(0)}")
            }
        }
    }

    // Generate charts with ViewModel caching - persists across navigation
    val displayedChartSvg = remember(cacheKey) {
        // Try to get from ViewModel cache first
        val cachedSvg = viewModel.getCachedSvg(cacheKey)
        if (cachedSvg != null) {
            cachedSvg
        } else {
            // Generate new SVG and cache it
            val genStart = System.currentTimeMillis()
            val svg = if (selectedTabIndex == 2 && chartData != null) {
                // Get transits for selected date/time
                val transitsForSelectedTime = com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
                // Generate bi-wheel chart with dark mode support, selected transit time, aspect filter, and natal aspect visibility
                com.julesmeister.orbitandchill.service.biwheel.generateBiWheelChartSVG(chartData, person, transitsForSelectedTime, selectedTransitDateTime, isDarkMode = isDarkMode, selectedAspects = selectedAspects, showNatalAspects = showNatalAspects, showCelestialAspects = showCelestialAspects)
            } else if (chartData != null) {
                // Regenerate natal chart with dark mode support, aspect filter, and celestial aspect visibility
                com.julesmeister.orbitandchill.service.generateNatalChartSVG(chartData, isDarkMode = isDarkMode, selectedAspects = selectedAspects, showCelestialAspects = showCelestialAspects)
            } else {
                // Fallback to original chart SVG
                chartSvg
            }
            android.util.Log.d("PERF_COMPOSE", "⏱️ SVG generation took ${System.currentTimeMillis() - genStart}ms")
            viewModel.cacheSvg(cacheKey, svg)
            svg
        }
    }
    android.util.Log.d("PERF_COMPOSE", "⏱️ ChartContentView recomposition took ${System.currentTimeMillis() - recomposeStart}ms")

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
        ChartHeader(person = person, chartData = chartData)

        // Aspect filter buttons
        if (chartData != null) {
            // Celestial planet names - extracted once for reuse
            val celestialPlanets = remember {
                setOf("lilith", "chiron", "north node", "south node", "part of fortune", "vertex")
            }

            // LAZY LOAD: Only calculate transits when on Transits tab (selectedTabIndex == 2)
            // This saves expensive calculations on Qualities and Aspects tabs
            val cachedCurrentTransits = if (selectedTabIndex == 2) {
                remember(selectedTransitDateTime.withSecond(0).withNano(0)) {
                    com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
                }
            } else {
                null  // Don't calculate if not needed
            }

            // LAZY LOAD: Only calculate transit aspects when on Transits tab
            val cachedTransitAspects = if (selectedTabIndex == 2 && cachedCurrentTransits != null) {
                remember(cachedCurrentTransits, chartData.planets.hashCode(), chartData.houses.hashCode(), showCelestialAspects) {
                    // Filter planets based on celestial aspects setting
                    val mainPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")
                    val filteredPlanets = if (showCelestialAspects) {
                        chartData.planets
                    } else {
                        chartData.planets.filter { mainPlanets.contains(it.name.lowercase()) }
                    }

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

                if (selectedTabIndex == 2) {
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
                isTransitView = selectedTabIndex == 2,
                aspectCounts = aspectCounts
            )
        }

        // Chart visualization - showing both WebView and Canvas side-by-side for comparison
        val showBothRenderers = true // Set to true to compare both, false to use only one

        if (showBothRenderers) {
            // Side-by-side comparison
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Original WebView (SVG)",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                ChartWebView(
                    displayedChartSvg = displayedChartSvg,
                    chartData = chartData,
                    selectedTransitDateTime = selectedTransitDateTime,
                    onPlanetClick = { planetName -> selectedPlanetName = planetName },
                    onTransitPlanetClick = { groupedTransit -> selectedGroupedTransit = groupedTransit },
                    onTransitAspectClick = { transitPlanet, natalPlanet, aspectType ->
                        selectedTransitAspectInfo = Triple(transitPlanet, natalPlanet, aspectType)
                    },
                    onNatalAspectClick = { aspect -> selectedNatalAspect = aspect }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "New Canvas Renderer (Compose)",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                        isTransitView = selectedTabIndex == 2
                    )
                }
            }
        } else {
            // Single renderer - use Canvas by default
            val useCanvasRenderer = true // Set to true for Canvas, false for WebView

            if (useCanvasRenderer) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                        isTransitView = selectedTabIndex == 2
                    )
                }
            } else {
                ChartWebView(
                    displayedChartSvg = displayedChartSvg,
                    chartData = chartData,
                    selectedTransitDateTime = selectedTransitDateTime,
                    onPlanetClick = { planetName -> selectedPlanetName = planetName },
                    onTransitPlanetClick = { groupedTransit -> selectedGroupedTransit = groupedTransit },
                    onTransitAspectClick = { transitPlanet, natalPlanet, aspectType ->
                        selectedTransitAspectInfo = Triple(transitPlanet, natalPlanet, aspectType)
                    },
                    onNatalAspectClick = { aspect -> selectedNatalAspect = aspect }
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

            AnimatedVisibility(
                visible = showTabContent,
                enter = fadeIn(animationSpec = tween(durationMillis = 400)) +
                        slideInVertically(
                            initialOffsetY = { it / 6 },
                            animationSpec = tween(durationMillis = 400)
                        ),
                exit = fadeOut(animationSpec = tween(durationMillis = 200)) +
                        slideOutVertically(
                            targetOffsetY = { it / 6 },
                            animationSpec = tween(durationMillis = 200)
                        )
            ) {
                // Use key() to force proper disposal and lazy loading of tabs
                // Only the selected tab will be composed and rendered
                androidx.compose.runtime.key(selectedTabIndex) {
                    when (selectedTabIndex) {
                        0 -> QualitiesTable(chartData = chartData)
                        1 -> AspectsTable(chartData = chartData)
                        2 -> TransitsContent(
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
