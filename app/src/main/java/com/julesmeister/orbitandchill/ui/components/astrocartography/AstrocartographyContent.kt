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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.service.astrocartography.ParanCalculator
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

    // View mode state - Global or Local Space
    var viewMode by remember { mutableStateOf(AstroViewMode.GLOBAL) }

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

    Column(
        modifier = Modifier
            .fillMaxWidth()
            // NOTE: No verticalScroll here - parent ChartContentView handles scrolling
    ) {
        // Header with view mode switcher
        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Astrocartography",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )

                // View Mode Switcher
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.height(36.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val globalSelected = viewMode == AstroViewMode.GLOBAL
                        val localSelected = viewMode == AstroViewMode.LOCAL
                        
                        FilterChip(
                            selected = globalSelected,
                            onClick = { viewMode = AstroViewMode.GLOBAL },
                            label = { 
                                Text(
                                    "Global",
                                    style = MaterialTheme.typography.labelMedium
                                ) 
                            },
                            modifier = Modifier.height(28.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                containerColor = Color.Transparent,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                        
                        FilterChip(
                            selected = localSelected,
                            onClick = { viewMode = AstroViewMode.LOCAL },
                            label = { 
                                Text(
                                    "Local",
                                    style = MaterialTheme.typography.labelMedium
                                ) 
                            },
                            modifier = Modifier.height(28.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                containerColor = Color.Transparent,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Mode description
            Text(
                text = when (viewMode) {
                    AstroViewMode.GLOBAL -> 
                        "Planetary lines show where specific energies are strongest worldwide. " +
                        "MC = Career/Public, IC = Home/Private, AC = Self/Identity, DC = Relationships."
                    AstroViewMode.LOCAL ->
                        "Local Space shows which direction to face or travel for planetary energies. " +
                        "Tap the map to analyze specific directions from your location."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Show either Global or Local content based on view mode
        when (viewMode) {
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
                    birthTimezone = birthTimezone
                )
            }
        }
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
