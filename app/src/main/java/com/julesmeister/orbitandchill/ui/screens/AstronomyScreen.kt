package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.AstronomyInfo
import com.julesmeister.orbitandchill.ui.components.OrbitTopAppBar
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarAction
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.viewmodel.AstronomyViewModel
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AstronomyScreen(
    viewModel: AstronomyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val appBarState = rememberHideableAppBarState()

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitTopAppBar(
                title = "Orbit & Chill",
                subtitle = "Live Sky Data",
                actions = {
                    OrbitAppBarAction(
                        icon = Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        onClick = { viewModel.loadAstronomyData() }
                    )
                },
                hideableState = appBarState
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator()
                        Text(
                            text = "Loading planetary positions...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                uiState.error != null -> {
                    Text(
                        text = "Error: ${uiState.error}",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.error
                    )
                }
                uiState.astronomyInfo != null -> {
                    AstronomyContent(astronomyInfo = uiState.astronomyInfo!!)
                }
            }
        }
    }
}

@Composable
fun AstronomyContent(astronomyInfo: AstronomyInfo) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            MoonPhaseCard(astronomyInfo)
        }
        item {
            SunInfoCard(astronomyInfo)
        }
        item {
            MoonInfoCard(astronomyInfo)
        }
    }
}

@Composable
fun MoonPhaseCard(astronomyInfo: AstronomyInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Moon Phase",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = astronomyInfo.moonPhase.phaseName,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Illumination: ${String.format("%.1f", astronomyInfo.moonPhase.illumination)}%")
            Text(text = "Age: ${String.format("%.1f", astronomyInfo.moonPhase.age)} days")
        }
    }
}

@Composable
fun SunInfoCard(astronomyInfo: AstronomyInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Sun",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Position",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(text = "Altitude: ${String.format("%.2f", astronomyInfo.sunPosition.altitude)}°")
            Text(text = "Azimuth: ${String.format("%.2f", astronomyInfo.sunPosition.azimuth)}°")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Rise & Set Times",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
            astronomyInfo.sunRiseSet.riseTime?.let {
                Text(text = "Sunrise: ${it.format(timeFormatter)}")
            }
            astronomyInfo.sunRiseSet.setTime?.let {
                Text(text = "Sunset: ${it.format(timeFormatter)}")
            }
            astronomyInfo.sunRiseSet.transitTime?.let {
                Text(text = "Solar Noon: ${it.format(timeFormatter)}")
            }
        }
    }
}

@Composable
fun MoonInfoCard(astronomyInfo: AstronomyInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Moon",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Position",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(text = "Altitude: ${String.format("%.2f", astronomyInfo.moonPosition.altitude)}°")
            Text(text = "Azimuth: ${String.format("%.2f", astronomyInfo.moonPosition.azimuth)}°")
            Text(text = "Distance: ${String.format("%.2f", astronomyInfo.moonPosition.distanceAU * 149597870.7)} km")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Rise & Set Times",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
            astronomyInfo.moonRiseSet.riseTime?.let {
                Text(text = "Moonrise: ${it.format(timeFormatter)}")
            }
            astronomyInfo.moonRiseSet.setTime?.let {
                Text(text = "Moonset: ${it.format(timeFormatter)}")
            }
            astronomyInfo.moonRiseSet.transitTime?.let {
                Text(text = "Transit: ${it.format(timeFormatter)}")
            }
        }
    }
}