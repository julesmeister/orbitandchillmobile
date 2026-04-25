package com.julesmeister.orbitandchill.ui.components.astrocartography

import android.Manifest
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.AstrocartographyService
import com.julesmeister.orbitandchill.service.astrocartography.ParanCalculator
import com.julesmeister.orbitandchill.ui.components.astrocartography.analysis.LocationAnalysisSheet
import com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces.BestPlacesSummaryCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.BirthLocationCard
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.FilterSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.legend.LegendSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.map.Globe3DMapCard
import com.julesmeister.orbitandchill.util.LocationHelper
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.launch

/**
 * Astrocartography Content - World map with planetary lines for relocation astrology
 * Now with interactive tap-to-analyze feature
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
        // Header
        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Astrocartography",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Planetary lines show where specific energies are strongest. " +
                       "MC = Career/Public, IC = Home/Private, AC = Self/Identity, DC = Relationships.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Birth location indicator (no shadow, simple display)
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            BirthLocationCard(
                lat = birthLat,
                lng = birthLng,
                birthPlace = birthPlace
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Filters
        Box(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            FilterSection(
                selectedPlanets = selectedPlanets,
                onPlanetToggle = { planet ->
                    selectedPlanets = if (planet in selectedPlanets) {
                        selectedPlanets - planet
                    } else {
                        selectedPlanets + planet
                    }
                },
                selectedLineTypes = selectedLineTypes,
                onLineTypeToggle = { type ->
                    selectedLineTypes = if (type in selectedLineTypes) {
                        selectedLineTypes - type
                    } else {
                        selectedLineTypes + type
                    }
                },
                showParans = showParans,
                onShowParansToggle = { showParans = !showParans },
                paransCount = astroData.parans.count { 
                    it.planet1 in selectedPlanets && it.planet2 in selectedPlanets 
                }
            )
        }

        // Best Places Summary - Energy-based city ranking (filtered by selected planets)
        Box(
            modifier = Modifier.padding(16.dp)
        ) {
            BestPlacesSummaryCard(
                astroData = astroData,
                selectedPlanets = selectedPlanets,
                onCityClick = { city ->
                    // Zoom map to selected city
                    searchedCity = city
                    // Could also trigger map zoom here if we had the callback
                }
            )
        }

        // Full Screen 3D Globe Map with planetary lines
        Globe3DMapCard(
            astroData = astroData,
            selectedPlanets = selectedPlanets,
            selectedLineTypes = selectedLineTypes,
            onMapTap = { lat, lng ->
                clickedLocation = Pair(lat, lng)
            },
            modifier = Modifier.fillMaxWidth(),
            showParans = showParans,
            fullScreen = true,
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
                        // Request permission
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

        // Legend
        Box(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
        ) {
            LegendSection(astroData.planets, selectedPlanets)
        }

        // Planetary Line Meanings reference
        Box(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
        ) {
            PlanetaryLineMeaningsSection()
        }

        Spacer(modifier = Modifier.height(16.dp))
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

@Composable
private fun PlanetaryLineMeaningsSection() {
    var expanded by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Planetary Line Meanings",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        TextButton(
            onClick = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (expanded) "Hide meanings" else "Show what each line means")
        }

        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Line type meanings
                LineTypeMeaningCard("MC (Career Line)", "Places where your career and public reputation shine. You'll feel professionally energized, recognized for achievements, and opportunities for advancement flow naturally")
                LineTypeMeaningCard("IC (Home Line)", "Places where you feel deeply grounded and secure. Great for family life, building roots, and finding emotional peace. You'll retreat here to recharge")
                LineTypeMeaningCard("AC (Self Line)", "Places where you feel most like your authentic self. Your personality shines, confidence flows, and you naturally attract attention and respect")
                LineTypeMeaningCard("DC (Relationship Line)", "Places where you connect deeply with others. Partnerships thrive, relationships feel meaningful, and you'll find your people")

                Spacer(modifier = Modifier.height(8.dp))

                // Planet meanings - what it's like to live there
                Text(
                    text = "Living on Planetary Lines",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                PlanetMeaningCard("Sun", "You'll feel energized, confident, and recognized. Success comes more easily, leadership roles feel natural, and your vitality is high")
                PlanetMeaningCard("Moon", "You'll feel emotionally nourished and intuitively guided. Home life is peaceful, relationships feel nurturing, and you trust your feelings")
                PlanetMeaningCard("Mercury", "Your mind is sharp and communication flows. Great for learning, writing, business, and intellectual pursuits. Ideas come easily")
                PlanetMeaningCard("Venus", "Beauty, love, and harmony surround you. Relationships feel blessed, artistic creativity flows, and life feels more pleasurable")
                PlanetMeaningCard("Mars", "You'll feel driven, active, and ambitious. Energy is high, initiative comes naturally, and you're motivated to take action and achieve")
                PlanetMeaningCard("Jupiter", "Luck, growth, and expansion find you. Opportunities appear, life feels abundant, and optimism is your natural state")
                PlanetMeaningCard("Saturn", "You'll build lasting foundations. Discipline feels natural, long-term goals succeed, and you master challenges through patience and structure")
                PlanetMeaningCard("Uranus", "Life is exciting and unconventional. Innovation flows, you embrace change, and breakthrough insights come naturally. Freedom is essential")
                PlanetMeaningCard("Neptune", "Dreams and intuition guide you. Creativity flows, spiritual insights deepen, and life feels more magical and inspired")
                PlanetMeaningCard("Pluto", "Deep transformation and empowerment occur. You face and overcome challenges, emerge stronger, and access hidden power within yourself")
            }
        }
    }
}

@Composable
private fun LineTypeMeaningCard(title: String, description: String) {
    androidx.compose.material3.Card(
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun PlanetMeaningCard(planet: String, description: String) {
    val color = PlanetColors.getColor(planet)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Text(
            text = planet,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = color,
            modifier = Modifier.width(70.dp)
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
