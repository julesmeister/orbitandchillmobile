package com.julesmeister.orbitandchill.ui.components.astrocartography

import android.Manifest
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.service.astrocartography.ParanCalculator
import com.julesmeister.orbitandchill.ui.components.GradientBox
import com.julesmeister.orbitandchill.ui.components.common.CompactToggle
import com.julesmeister.orbitandchill.ui.components.astrocartography.analysis.LocationAnalysisSheet
import com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces.BestPlacesSummaryCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.FilterSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.legend.LegendSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.localspace.LocalSpaceContent
import com.julesmeister.orbitandchill.ui.components.astrocartography.map.Globe3DMapCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.PlanetaryLineMeaningsSection
import com.julesmeister.orbitandchill.util.LocationHelper
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.launch

enum class AstroViewMode {
    GLOBAL,  // Global astrocartography - world map with planetary lines
    LOCAL    // Local Space - radial view from center point
}

/**
 * Astrocartography Content - World map with planetary lines for relocation astrology
 * Now with interactive tap-to-analyze feature AND Local Space mode
 */
@Composable
fun AstrocartographyContent(
    chartData: NatalChartData,
    birthLat: Double,
    birthLng: Double,
    birthPlace: String? = null,
    birthDateTime: java.time.LocalDateTime? = null,
    birthTimezone: String = "UTC"
) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // View mode state - Global or Local Space (persisted)
    var viewMode by remember {
        mutableStateOf(
            if (UserPreferences.getAstroViewMode(context)) AstroViewMode.GLOBAL else AstroViewMode.LOCAL
        )
    }

    // Calculate astrocartography data with parans
    val astroData = remember(chartData, birthLat, birthLng, birthDateTime, birthTimezone) {
        val baseData = AstrocartographyService.calculateAstrocartography(
            chartData, birthLat, birthLng, birthDateTime, birthTimezone
        )
        val parans = ParanCalculator.calculateParans(baseData.planets)
        AstrocartographyResultExtended(
            birthLatitude = baseData.birthLatitude,
            birthLongitude = baseData.birthLongitude,
            planets = baseData.planets,
            parans = parans
        )
    }

    // State for filters - load from preferences
    var selectedPlanets by remember {
        mutableStateOf(UserPreferences.getAstroSelectedPlanets(context))
    }
    var selectedLineTypes by remember {
        mutableStateOf(UserPreferences.getAstroSelectedLineTypes(context))
    }
    var showParans by remember {
        mutableStateOf(UserPreferences.getAstroShowParans(context))
    }

    // Save preferences when filters change
    LaunchedEffect(selectedPlanets) {
        UserPreferences.saveAstroSelectedPlanets(context, selectedPlanets)
    }
    LaunchedEffect(selectedLineTypes) {
        UserPreferences.saveAstroSelectedLineTypes(context, selectedLineTypes)
    }
    LaunchedEffect(showParans) {
        UserPreferences.saveAstroShowParans(context, showParans)
    }

    // State for location analysis dialog
    var clickedLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var searchedCity by remember { mutableStateOf<WorldCity?>(null) }

    // State for current location
    var currentLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var showLocationDeniedMessage by remember { mutableStateOf(false) }

    // Permission launcher
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val hasFineLocation = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val hasCoarseLocation = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

        if (hasFineLocation || hasCoarseLocation) {
            // Permission granted, fetch location
            coroutineScope.launch {
                val location = LocationHelper.getCurrentLocation(context)
                if (location != null) {
                    currentLocation = location
                } else {
                    showLocationDeniedMessage = true
                }
            }
        } else {
            showLocationDeniedMessage = true
        }
    }

    Box(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                // NOTE: No verticalScroll here - parent ChartContentView handles scrolling
        ) {
        // Header with gradient background (matching Bazi/Qimen pattern)
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            GradientBox {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Astrocartography",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        CompactToggle(
                            option1 = "Global",
                            option2 = "Local",
                            isOption1Selected = viewMode == AstroViewMode.GLOBAL,
                            onToggle = { isGlobal ->
                                viewMode = if (isGlobal) AstroViewMode.GLOBAL else AstroViewMode.LOCAL
                                UserPreferences.saveAstroViewMode(context, isGlobal)
                            }
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = when (viewMode) {
                            AstroViewMode.GLOBAL ->
                                "Planetary lines show where specific energies are strongest worldwide."
                            AstroViewMode.LOCAL ->
                                "Local Space shows which direction to face or travel for planetary energies."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Show either Global or Local content based on view mode
        // Use a transition delay to ensure the old MapView is fully destroyed
        // before the new one is created, preventing overlapping native GL contexts.
        var displayMode by remember { mutableStateOf(viewMode) }
        var isTransitioning by remember { mutableStateOf(false) }

        LaunchedEffect(viewMode) {
            if (viewMode != displayMode && !isTransitioning) {
                isTransitioning = true
                kotlinx.coroutines.delay(300) // Allow old MapView native cleanup
                displayMode = viewMode
                isTransitioning = false
            }
        }

        if (isTransitioning) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Switching view...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            key(displayMode) {
                when (displayMode) {
                    AstroViewMode.GLOBAL -> {
                        GlobalAstrocartographyContent(
                            astroData = astroData,
                            selectedPlanets = selectedPlanets,
                            selectedLineTypes = selectedLineTypes,
                            showParans = showParans,
                            onPlanetToggle = { planet ->
                                selectedPlanets = if (planet in selectedPlanets) {
                                    selectedPlanets - planet
                                } else {
                                    selectedPlanets + planet
                                }
                            },
                            onLineTypeToggle = { type ->
                                selectedLineTypes = if (type in selectedLineTypes) {
                                    selectedLineTypes - type
                                } else {
                                    selectedLineTypes + type
                                }
                            },
                            onShowParansToggle = { showParans = !showParans },
                            onMapTap = { lat, lng ->
                                clickedLocation = Pair(lat, lng)
                            },
                            onCityClick = { city ->
                                clickedLocation = Pair(city.latitude, city.longitude)
                            },
                            onMapReadyForLocation = { zoomToLocation ->
                                coroutineScope.launch {
                                    if (LocationHelper.hasLocationPermission(context)) {
                                        val location = LocationHelper.getCurrentLocation(context)
                                        if (location != null) {
                                            currentLocation = location
                                            zoomToLocation(location.first, location.second)
                                        } else {
                                            showLocationDeniedMessage = true
                                        }
                                    } else {
                                        locationPermissionLauncher.launch(
                                            arrayOf(
                                                Manifest.permission.ACCESS_FINE_LOCATION,
                                                Manifest.permission.ACCESS_COARSE_LOCATION
                                            )
                                        )
                                    }
                                }
                            }
                        )
                    }
                    AstroViewMode.LOCAL -> {
                        LocalSpaceContent(
                            chartData = chartData,
                            birthLat = birthLat,
                            birthLng = birthLng,
                            birthPlace = birthPlace,
                            birthDateTime = birthDateTime,
                            birthTimezone = birthTimezone,
                            selectedPlanets = selectedPlanets,
                            onPlanetToggle = { planet ->
                                selectedPlanets = if (planet in selectedPlanets) {
                                    selectedPlanets - planet
                                } else {
                                    selectedPlanets + planet
                                }
                            }
                        )
                    }
                }
            }
        }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }

    // Location Analysis Bottom Sheet
    if (clickedLocation != null) {
        LocationAnalysisSheet(
            location = clickedLocation,
            astroData = astroData,
            onDismiss = { clickedLocation = null }
        )
    }

    // Show location denied message
    LaunchedEffect(showLocationDeniedMessage) {
        if (showLocationDeniedMessage) {
            snackbarHostState.showSnackbar(
                message = "Location unavailable. Please check location permissions."
            )
            showLocationDeniedMessage = false
        }
    }
}
