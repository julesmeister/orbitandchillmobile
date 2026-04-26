package com.julesmeister.orbitandchill.ui.components.astrocartography.localspace

import android.Manifest
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.LocalSpaceCalculator
import com.julesmeister.orbitandchill.ui.components.FilterSpacing
import com.julesmeister.orbitandchill.ui.components.astrocartography.filters.FilterSection
import com.julesmeister.orbitandchill.ui.components.astrocartography.legend.LegendSection
import com.julesmeister.orbitandchill.util.LocationHelper
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import kotlin.math.*

/**
 * View mode for Local Space display
 */
enum class LocalViewMode { COMPASS, MAP }

/**
 * Local Space Astrology Content
 * 
 * Shows a radial view of planetary directions from a center point.
 * Unlike global astrocartography, this focuses on local navigation within
 * a city, home, or region.
 */
@Composable
fun LocalSpaceContent(
    chartData: NatalChartData,
    birthLat: Double,
    birthLng: Double,
    birthPlace: String? = null,
    birthDateTime: LocalDateTime? = null,
    birthTimezone: String = "UTC"
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // State for center point (birth or current location)
    var useCurrentLocation by remember { mutableStateOf(false) }
    var currentLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var showLocationDeniedMessage by remember { mutableStateOf(false) }

    // Determine center point
    val centerLat = if (useCurrentLocation && currentLocation != null) {
        currentLocation!!.first
    } else birthLat
    
    val centerLng = if (useCurrentLocation && currentLocation != null) {
        currentLocation!!.second
    } else birthLng
    
    val centerName = if (useCurrentLocation && currentLocation != null) {
        "Current Location"
    } else birthPlace ?: "Birth Location"

    // Calculate Local Space data
    val localSpaceData = remember(centerLat, centerLng, chartData, birthDateTime) {
        LocalSpaceCalculator.calculateLocalSpace(
            centerLat = centerLat,
            centerLng = centerLng,
            birthDateTime = birthDateTime,
            birthTimezone = birthTimezone,
            locationName = centerName
        )
    }

    // State for filters
    var selectedPlanets by remember {
        mutableStateOf(UserPreferences.getAstroSelectedPlanets(context))
    }

    // State for view mode (Compass vs Map)
    var viewMode by remember { mutableStateOf(LocalViewMode.COMPASS) }

    // Save preferences when filters change
    LaunchedEffect(selectedPlanets) {
        UserPreferences.saveAstroSelectedPlanets(context, selectedPlanets)
    }

    // State for direction analysis
    var selectedDirection by remember { mutableStateOf<Double?>(null) }

    // Permission launcher
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val hasFineLocation = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val hasCoarseLocation = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

        if (hasFineLocation || hasCoarseLocation) {
            coroutineScope.launch {
                val location = LocationHelper.getCurrentLocation(context)
                if (location != null) {
                    currentLocation = location
                    useCurrentLocation = true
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
            .padding(horizontal = 16.dp)
    ) {
        // Header
        HeaderSection(
            centerName = centerName,
            useCurrentLocation = useCurrentLocation,
            onToggleLocation = {
                if (!useCurrentLocation) {
                    // Try to get current location
                    if (LocationHelper.hasLocationPermission(context)) {
                        coroutineScope.launch {
                            val location = LocationHelper.getCurrentLocation(context)
                            if (location != null) {
                                currentLocation = location
                                useCurrentLocation = true
                            } else {
                                showLocationDeniedMessage = true
                            }
                        }
                    } else {
                        locationPermissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                } else {
                    useCurrentLocation = false
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Info text
        InfoCard()

        Spacer(modifier = Modifier.height(16.dp))

        // View Mode Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Show Planets",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            // Compass/Map toggle
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.height(32.dp)
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = viewMode == LocalViewMode.COMPASS,
                        onClick = { viewMode = LocalViewMode.COMPASS },
                        label = { 
                            Text(
                                "Compass",
                                style = MaterialTheme.typography.labelSmall
                            ) 
                        },
                        modifier = Modifier.height(24.dp),
                        leadingIcon = {
                            Text("🧭", fontSize = 12.sp)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = Color.Transparent
                        )
                    )
                    
                    FilterChip(
                        selected = viewMode == LocalViewMode.MAP,
                        onClick = { viewMode = LocalViewMode.MAP },
                        label = { 
                            Text(
                                "Map",
                                style = MaterialTheme.typography.labelSmall
                            ) 
                        },
                        modifier = Modifier.height(24.dp),
                        leadingIcon = {
                            Text("🗺️", fontSize = 12.sp)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = Color.Transparent
                        )
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        PlanetFilterChips(
            selectedPlanets = selectedPlanets,
            onPlanetToggle = { planet ->
                selectedPlanets = if (planet in selectedPlanets) {
                    selectedPlanets - planet
                } else {
                    selectedPlanets + planet
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Local Space Map (Compass or Map view)
        when (viewMode) {
            LocalViewMode.COMPASS -> {
                LocalSpaceRadialMap(
                    localSpaceData = localSpaceData,
                    selectedPlanets = selectedPlanets,
                    onDirectionTap = { azimuth ->
                        selectedDirection = azimuth
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                )
            }
            LocalViewMode.MAP -> {
                LocalSpaceMapView(
                    centerLat = centerLat,
                    centerLng = centerLng,
                    localSpaceData = localSpaceData,
                    selectedPlanets = selectedPlanets,
                    onMapTap = { lat, lng ->
                        // Calculate azimuth from center to tapped point
                        val azimuth = calculateAzimuth(centerLat, centerLng, lat, lng)
                        selectedDirection = azimuth
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Center Info Card
        CenterInfoCard(localSpaceData.centerInfo)

        Spacer(modifier = Modifier.height(16.dp))

        // Quick Directions Reference
        QuickDirectionsCard(localSpaceData, selectedPlanets)

        Spacer(modifier = Modifier.height(16.dp))
    }

    // Direction Analysis Bottom Sheet
    if (selectedDirection != null) {
        LocalSpaceDirectionSheet(
            targetAzimuth = selectedDirection,
            localSpaceData = localSpaceData,
            onDismiss = { selectedDirection = null }
        )
    }

    // Location denied message
    if (showLocationDeniedMessage) {
        AlertDialog(
            onDismissRequest = { showLocationDeniedMessage = false },
            title = { Text("Location Access") },
            text = { Text("Unable to access your current location. Please check location permissions and try again.") },
            confirmButton = {
                TextButton(onClick = { showLocationDeniedMessage = false }) {
                    Text("OK")
                }
            }
        )
    }
}

/**
 * Calculate azimuth bearing from center point to a target point
 * Returns compass azimuth (0° = North, 90° = East, 180° = South, 270° = West)
 */
private fun calculateAzimuth(
    centerLat: Double,
    centerLng: Double,
    targetLat: Double,
    targetLng: Double
): Double {
    val lat1Rad = Math.toRadians(centerLat)
    val lat2Rad = Math.toRadians(targetLat)
    val deltaLngRad = Math.toRadians(targetLng - centerLng)

    val y = sin(deltaLngRad) * cos(lat2Rad)
    val x = cos(lat1Rad) * sin(lat2Rad) -
            sin(lat1Rad) * cos(lat2Rad) * cos(deltaLngRad)

    var bearing = Math.toDegrees(atan2(y, x))
    bearing = (bearing + 360.0) % 360.0

    return bearing
}

@Composable
private fun HeaderSection(
    centerName: String,
    useCurrentLocation: Boolean,
    onToggleLocation: () -> Unit
) {
    Column {
        Text(
            text = "Local Space Astrology",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Center: $centerName",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (useCurrentLocation) "Using current location" else "Using birth location",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onToggleLocation,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = if (useCurrentLocation) 
                        MaterialTheme.colorScheme.primaryContainer 
                    else 
                        MaterialTheme.colorScheme.surfaceContainerHigh
                )
            ) {
                Icon(
                    imageVector = Icons.Default.MyLocation,
                    contentDescription = if (useCurrentLocation) "Use birth location" else "Use current location",
                    tint = if (useCurrentLocation) 
                        MaterialTheme.colorScheme.primary 
                    else 
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun InfoCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(20.dp)
            )
            Column {
                Text(
                    text = "How Local Space Works",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = "Lines radiate from your center point showing which direction to face " +
                           "or travel for each planetary energy. " +
                           "Tap any direction to see detailed influences.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlanetFilterChips(
    selectedPlanets: Set<String>,
    onPlanetToggle: (String) -> Unit
) {
    val planets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn")
    
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        planets.forEach { planet ->
            val isSelected = planet in selectedPlanets
            val color = PlanetColors.getColor(planet)
            
            FilterChip(
                selected = isSelected,
                onClick = { onPlanetToggle(planet) },
                label = { Text(planet) },
                leadingIcon = if (isSelected) {
                    {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(color, CircleShape)
                        )
                    }
                } else null,
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = color.copy(alpha = 0.2f),
                    selectedLabelColor = color
                )
            )
        }
    }
}

@Composable
private fun CenterInfoCard(centerInfo: LocalSpaceCenterInfo) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Key Planetary Positions",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CenterInfoItem(
                    label = "Zenith\n(Overhead)",
                    planet = centerInfo.zenithPlanet,
                    icon = "↑"
                )
                CenterInfoItem(
                    label = "Nadir\n(Below)",
                    planet = centerInfo.nadirPlanet,
                    icon = "↓"
                )
                CenterInfoItem(
                    label = "Rising\n(East)",
                    planet = centerInfo.risingPlanet,
                    icon = "→"
                )
                CenterInfoItem(
                    label = "Setting\n(West)",
                    planet = centerInfo.settingPlanet,
                    icon = "←"
                )
            }
        }
    }
}

@Composable
private fun CenterInfoItem(
    label: String,
    planet: String?,
    icon: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = icon,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        if (planet != null) {
            val color = PlanetColors.getColor(planet)
            Text(
                text = planet,
                style = MaterialTheme.typography.labelMedium,
                color = color,
                fontWeight = FontWeight.Bold
            )
        } else {
            Text(
                text = "—",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Composable
private fun QuickDirectionsCard(
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>
) {
    val cardinalDirections = LocalSpaceCalculator.getCardinalDirections(localSpaceData)
    
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Quick Reference: Primary Directions",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            CardinalDirection.entries.forEach { direction ->
                val planets = cardinalDirections[direction]?.map { it.line.planet }?.filter { it in selectedPlanets } ?: emptyList()
                
                if (planets.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = direction.abbreviation,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.width(24.dp)
                        )
                        
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            planets.take(3).forEach { planet ->
                                val color = PlanetColors.getColor(planet)
                                SuggestionChip(
                                    onClick = {},
                                    label = { Text(planet) },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        containerColor = color.copy(alpha = 0.15f),
                                        labelColor = color
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
