package com.julesmeister.orbitandchill.ui.components

import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.biwheel.generateBiWheelChartSVG
import kotlinx.coroutines.delay

@Composable
fun ChartContentView(
    person: Person,
    chartSvg: String,
    paddingValues: PaddingValues,
    chartData: NatalChartData? = null,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onHealthForecastClick: () -> Unit = {}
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

    // Progressive loading state - sections appear one by one
    var showHeader by remember { mutableStateOf(false) }
    var showAspectFilter by remember { mutableStateOf(false) }
    var showChart by remember { mutableStateOf(false) }
    var showTabs by remember { mutableStateOf(false) }
    var showTabContent by remember { mutableStateOf(false) }

    // Trigger progressive loading with longer delays for smoother appearance
    LaunchedEffect(Unit) {
        showHeader = true
        delay(300)
        showAspectFilter = true
        delay(300)
        showChart = true
        delay(400)
        showTabs = true
        delay(300)
        showTabContent = true
    }

    // Re-trigger tab content animation when switching tabs
    LaunchedEffect(selectedTabIndex) {
        if (showTabs) { // Only animate if initial load is complete
            showTabContent = false
            delay(100) // Brief delay to allow exit animation
            showTabContent = true
        }
    }

    // Force light mode
    val isDarkMode = false

    // Generate charts with light mode
    val displayedChartSvg = remember(selectedTabIndex, chartData, isDarkMode, selectedTransitDateTime, selectedAspects, showNatalAspects, showCelestialAspects) {
        if (selectedTabIndex == 2 && chartData != null) {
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
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(paddingValues)
    ) {
        // Use the ChartHeader component with progressive loading
        AnimatedVisibility(
            visible = showHeader,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            ChartHeader(person = person, chartData = chartData)
        }

        // Aspect filter buttons - show on all tabs when chartData is available
        if (chartData != null) {
            AnimatedVisibility(
                visible = showAspectFilter,
                enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                        slideInVertically(
                            initialOffsetY = { it / 3 },
                            animationSpec = tween(durationMillis = 500)
                        )
            ) {
                AspectFilterButtons(
                    selectedAspects = selectedAspects,
                    onAspectsChanged = { selectedAspects = it },
                    showNatalAspects = showNatalAspects,
                    onNatalAspectsChanged = { showNatalAspects = it },
                    showCelestialAspects = showCelestialAspects,
                    onCelestialAspectsChanged = { showCelestialAspects = it },
                    isTransitView = selectedTabIndex == 2
                )
            }
        }

        // Chart visualization using WebView with transparent background
        AnimatedVisibility(
            visible = showChart,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f), // Makes it square to match the SVG viewBox
            factory = { context ->
                WebView(context).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    setBackgroundColor(android.graphics.Color.TRANSPARENT)
                    settings.javaScriptEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.builtInZoomControls = true
                    settings.displayZoomControls = false

                    // Add JavaScript interface to handle planet and aspect clicks
                    addJavascriptInterface(object {
                        @JavascriptInterface
                        fun onPlanetClick(planetName: String) {
                            selectedPlanetName = planetName
                        }

                        @JavascriptInterface
                        fun onTransitPlanetClick(planetName: String, sign: String, degree: Double, retrograde: Boolean) {
                            // Calculate the grouped transit for this planet
                            if (chartData != null) {
                                val currentTransits = com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
                                val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                                    currentTransits,
                                    chartData.planets,
                                    chartData.houses
                                )
                                val groupedAspects = com.julesmeister.orbitandchill.service.TransitService.groupTransitAspects(
                                    currentTransits,
                                    transitAspects
                                )

                                // Find the grouped transit for the clicked planet
                                selectedGroupedTransit = groupedAspects.find { it.transitingPlanet == planetName }
                            }
                        }

                        @JavascriptInterface
                        fun onTransitAspectClick(transitPlanet: String, natalPlanet: String, aspectType: String, orb: Double) {
                            // Store the aspect info to show in a dialog
                            selectedTransitAspectInfo = Triple(transitPlanet, natalPlanet, aspectType)
                        }

                        @JavascriptInterface
                        fun onNatalAspectClick(planet1: String, planet2: String, aspectType: String, orb: Double) {
                            // Find the aspect in chartData
                            chartData?.aspects?.find {
                                (it.planet1 == planet1 && it.planet2 == planet2 && it.aspect == aspectType) ||
                                (it.planet1 == planet2 && it.planet2 == planet1 && it.aspect == aspectType)
                            }?.let { aspect ->
                                selectedNatalAspect = aspect
                            }
                        }
                    }, "Android")
                }
            },
            update = { webView ->
                val html = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=3.0, user-scalable=yes">
                        <style>
                            body {
                                margin: 0;
                                padding: 16px;
                                display: flex;
                                justify-content: center;
                                align-items: center;
                                background: transparent;
                            }
                            svg {
                                max-width: 100%;
                                height: auto;
                            }
                            .planet-clickable {
                                cursor: pointer;
                            }
                        </style>
                    </head>
                    <body>
                        $displayedChartSvg
                    </body>
                    </html>
                """.trimIndent()

                webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
            }
        )
        }

        // Split button style tabs for Qualities, Aspects and Transits
        if (chartData != null) {
            Spacer(modifier = Modifier.height(16.dp))

            // Split button tab selector with progressive loading
            AnimatedVisibility(
                visible = showTabs,
                enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                        slideInVertically(
                            initialOffsetY = { it / 3 },
                            animationSpec = tween(durationMillis = 500)
                        )
            ) {
                Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(48.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Qualities tab
                Surface(
                    onClick = { selectedTabIndex = 0 },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                        topStart = 16.dp,
                        bottomStart = 16.dp,
                        topEnd = 4.dp,
                        bottomEnd = 4.dp
                    ),
                    color = if (selectedTabIndex == 0)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTabIndex == 0) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Qualities",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            color = if (selectedTabIndex == 0)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Aspects tab
                Surface(
                    onClick = { selectedTabIndex = 1 },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                        topStart = 4.dp,
                        bottomStart = 4.dp,
                        topEnd = 4.dp,
                        bottomEnd = 4.dp
                    ),
                    color = if (selectedTabIndex == 1)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTabIndex == 1) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Aspects",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            color = if (selectedTabIndex == 1)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Transits tab
                Surface(
                    onClick = { selectedTabIndex = 2 },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                        topStart = 4.dp,
                        bottomStart = 4.dp,
                        topEnd = 16.dp,
                        bottomEnd = 16.dp
                    ),
                    color = if (selectedTabIndex == 2)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTabIndex == 2) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Transits",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            color = if (selectedTabIndex == 2)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            }

            // Tab content with progressive loading and smooth transitions
            AnimatedVisibility(
                visible = showTabContent,
                enter = fadeIn(animationSpec = tween(durationMillis = 400)) +
                        slideInVertically(
                            initialOffsetY = { it / 6 }, // Slide in from below (positive value)
                            animationSpec = tween(durationMillis = 400)
                        ),
                exit = fadeOut(animationSpec = tween(durationMillis = 200)) +
                        slideOutVertically(
                            targetOffsetY = { it / 6 }, // Slide out downward (positive value)
                            animationSpec = tween(durationMillis = 200)
                        )
            ) {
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

    // Natal planet info dialog - using bubble-based DignityInfoDialog
    if (selectedPlanet != null) {
        val dignity = DignityInterpretationService.getDignity(
            selectedPlanet.name.lowercase(),
            selectedPlanet.sign.lowercase()
        )
        DignityInfoDialog(
            planet = selectedPlanet,
            dignity = dignity,
            houses = chartData.houses,  // Pass houses for rulership info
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

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun AspectFilterButtons(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showNatalAspects: Boolean = true,
    onNatalAspectsChanged: (Boolean) -> Unit = {},
    showCelestialAspects: Boolean = false,
    onCelestialAspectsChanged: (Boolean) -> Unit = {},
    isTransitView: Boolean = false
) {
    val aspectData = listOf(
        "conjunction" to androidx.compose.ui.graphics.Color(0xFFFFD700),  // Gold
        "opposition" to androidx.compose.ui.graphics.Color(0xFFFF6B6B),   // Red
        "trine" to androidx.compose.ui.graphics.Color(0xFF4ECDC4),        // Teal
        "square" to androidx.compose.ui.graphics.Color(0xFFFF8C00),       // Orange
        "sextile" to androidx.compose.ui.graphics.Color(0xFF9B59B6)       // Purple
    )

    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Clear All button with pastel background
        FilterChip(
            selected = false,
            onClick = {
                onAspectsChanged(emptySet())
            },
            label = {
                Text(
                    text = "Clear All",
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Clear all aspects",
                    modifier = Modifier.size(16.dp)
                )
            },
            colors = FilterChipDefaults.filterChipColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                labelColor = MaterialTheme.colorScheme.onErrorContainer
            ),
            border = null
        )

        // Natal aspects filter - only show in transit view
        if (isTransitView) {
            FilterChip(
                selected = showNatalAspects,
                onClick = {
                    onNatalAspectsChanged(!showNatalAspects)
                },
                label = {
                    Text(
                        text = "Natal",
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                leadingIcon = {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .background(
                                color = androidx.compose.ui.graphics.Color(0xFF6B7280),
                                shape = CircleShape
                            )
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = androidx.compose.ui.graphics.Color(0xFF6B7280).copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (showNatalAspects) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null
                }
            )
        }

        // Celestial aspects filter (Lilith, Chiron, Nodes, etc.)
        FilterChip(
            selected = showCelestialAspects,
            onClick = {
                onCelestialAspectsChanged(!showCelestialAspects)
            },
            label = {
                Text(
                    text = "Celestial",
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                // Star icon using Canvas
                androidx.compose.foundation.Canvas(modifier = Modifier.size(14.dp)) {
                    val canvasSize = size.minDimension
                    val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
                    val outerRadius = canvasSize * 0.5f
                    val innerRadius = canvasSize * 0.2f
                    val points = 5

                    val path = androidx.compose.ui.graphics.Path()
                    for (i in 0 until points * 2) {
                        val angle = (i * Math.PI / points - Math.PI / 2).toFloat()
                        val radius = if (i % 2 == 0) outerRadius else innerRadius
                        val x = center.x + radius * kotlin.math.cos(angle)
                        val y = center.y + radius * kotlin.math.sin(angle)
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()

                    drawPath(
                        path = path,
                        color = androidx.compose.ui.graphics.Color(0xFF8B5CF6)
                    )
                }
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = androidx.compose.ui.graphics.Color(0xFF8B5CF6).copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (showCelestialAspects) {
                FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = true
                )
            } else {
                null
            }
        )

        aspectData.forEach { (aspectName, aspectColor) ->
            FilterChip(
                selected = aspectName in selectedAspects,
                onClick = {
                    val newSelection = if (aspectName in selectedAspects) {
                        selectedAspects - aspectName
                    } else {
                        selectedAspects + aspectName
                    }
                    onAspectsChanged(newSelection)
                },
                label = {
                    Text(
                        text = aspectName.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                leadingIcon = {
                    AspectShapeIcon(aspectType = aspectName, color = aspectColor)
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = aspectColor.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (aspectName in selectedAspects) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null  // No border when unselected
                }
            )
        }
    }
}

@Composable
fun AspectShapeIcon(
    aspectType: String,
    color: androidx.compose.ui.graphics.Color,
    size: androidx.compose.ui.unit.Dp = 14.dp
) {
    androidx.compose.foundation.Canvas(
        modifier = Modifier.size(size)
    ) {
        val canvasSize = size.toPx()
        val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
        val shapeSize = canvasSize * 0.7f

        when (aspectType.lowercase()) {
            "square" -> {
                // Draw square
                val halfSize = shapeSize / 2
                drawRect(
                    color = color,
                    topLeft = androidx.compose.ui.geometry.Offset(center.x - halfSize, center.y - halfSize),
                    size = androidx.compose.ui.geometry.Size(shapeSize, shapeSize)
                )
            }
            "trine" -> {
                // Draw triangle (pointing up)
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.577f)  // top
                    lineTo(center.x - shapeSize * 0.5f, center.y + shapeSize * 0.289f)  // bottom left
                    lineTo(center.x + shapeSize * 0.5f, center.y + shapeSize * 0.289f)  // bottom right
                    close()
                }
                drawPath(
                    path = path,
                    color = color
                )
            }
            "sextile" -> {
                // Draw hexagon
                val path = androidx.compose.ui.graphics.Path()
                for (i in 0 until 6) {
                    val angle = (i * 60f - 90f) * Math.PI.toFloat() / 180f
                    val x = center.x + shapeSize * kotlin.math.cos(angle) * 0.5f
                    val y = center.y + shapeSize * kotlin.math.sin(angle) * 0.5f
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(
                    path = path,
                    color = color
                )
            }
            "conjunction", "opposition" -> {
                // Draw circle
                drawCircle(
                    color = color,
                    radius = shapeSize * 0.4f,
                    center = center
                )
            }
            else -> {
                // Draw diamond for other aspects
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.5f)  // top
                    lineTo(center.x + shapeSize * 0.5f, center.y)  // right
                    lineTo(center.x, center.y + shapeSize * 0.5f)  // bottom
                    lineTo(center.x - shapeSize * 0.5f, center.y)  // left
                    close()
                }
                drawPath(
                    path = path,
                    color = color
                )
            }
        }
    }
}
