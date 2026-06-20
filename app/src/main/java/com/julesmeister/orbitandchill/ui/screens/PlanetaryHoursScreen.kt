package com.julesmeister.orbitandchill.ui.screens

import android.content.Intent
import android.provider.AlarmClock
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.ui.dialogs.MapPickerDialog
import com.julesmeister.orbitandchill.ui.screens.planetaryhours.*
import com.julesmeister.orbitandchill.viewmodel.PlanetaryHoursViewModel
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetaryHoursScreen(
    onNavigateBack: () -> Unit,
    viewModel: PlanetaryHoursViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val appBarState = rememberHideableAppBarState()
    var showMapPicker by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitTopAppBar(
                title = "Planetary Hours",
                subtitle = "Traditional Chaldean Order",
                navigationIcon = { OrbitBackButton(onClick = onNavigateBack) },
                actions = {
                    OrbitAppBarAction(
                        icon = Icons.Default.Refresh,
                        contentDescription = "Refresh to Today",
                        onClick = { viewModel.resetToToday() }
                    )
                },
                hideableState = appBarState
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(OrbitSurfaceBg)
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        WavyCircularProgressIndicator()
                        Text(
                            text = "Calculating planetary hours...",
                            fontSize = 14.sp,
                            color = OrbitOnSurfaceVariant,
                        )
                    }
                }
                uiState.error != null -> {
                    CenteredErrorState(message = uiState.error ?: "Unknown error")
                }
                uiState.planetaryHoursData != null -> {
                    PlanetaryHoursContent(
                        data = uiState.planetaryHoursData!!,
                        selectedDate = uiState.selectedDate,
                        onPreviousDay = { viewModel.goToPreviousDay() },
                        onNextDay = { viewModel.goToNextDay() },
                        onResetToToday = { viewModel.resetToToday() },
                        onLocationClick = { showMapPicker = true }
                    )
                }
            }
        }
    }

    if (showMapPicker) {
        MapPickerDialog(
            onDismiss = { showMapPicker = false },
            initialLatitude = uiState.latitude,
            initialLongitude = uiState.longitude,
            onLocationPicked = { lat, lng ->
                showMapPicker = false
                viewModel.updateLocation(
                    latitude = lat,
                    longitude = lng,
                    timezone = ZoneId.systemDefault(),
                    locationName = String.format("%.4f, %.4f", lat, lng)
                )
            }
        )
    }
}

@Composable
private fun PlanetaryHoursContent(
    data: PlanetaryHoursData,
    selectedDate: java.time.LocalDate,
    onPreviousDay: () -> Unit,
    onNextDay: () -> Unit,
    onResetToToday: () -> Unit,
    onLocationClick: () -> Unit = {},
) {
    val context = LocalContext.current
    val dayHours = remember(data) { data.hours.filter { it.isDayHour } }
    val nightHours = remember(data) { data.hours.filter { !it.isDayHour } }

    val onSetAlarm: (PlanetaryHour) -> Unit = { hour ->
        val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
            putExtra(AlarmClock.EXTRA_HOUR, hour.startTime.hour)
            putExtra(AlarmClock.EXTRA_MINUTES, hour.startTime.minute)
            putExtra(AlarmClock.EXTRA_MESSAGE, "${hour.symbol} ${hour.planet} Hour")
            putExtra(AlarmClock.EXTRA_SKIP_UI, false)
        }
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "No alarm app found", Toast.LENGTH_SHORT).show()
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { Spacer(modifier = Modifier.height(4.dp)) }

        // Location + Current Hour + Sun info — grouped in one card
        item {
            OrbitDashboardCard(
                label = "Current",
                labelColor = Color(0xFF4338CA),
                animationDelay = 0,
            ) {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                    LocationAndDateCard(
                        data = data,
                        selectedDate = selectedDate,
                        onPreviousDay = onPreviousDay,
                        onNextDay = onNextDay,
                        onResetToToday = onResetToToday,
                        onLocationClick = onLocationClick,
                    )
                    Spacer(Modifier.height(10.dp))
                    CurrentHourCard(data)
                    Spacer(Modifier.height(10.dp))
                    SunInfoCard(data)
                }
            }
        }

        // Day Ruler + Current Hour circles
        item {
            OrbitDashboardCard(
                label = "Rulers",
                labelColor = Color(0xFFF59E0B),
                animationDelay = 80,
            ) {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                    DayRulerAndCurrentHourCard(data)
                }
            }
        }

        // Day Hours — grouped list
        item {
            OrbitDashboardCard(
                label = "Day Hours",
                labelColor = Color(0xFF0EA5E9),
                animationDelay = 160,
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    dayHours.forEachIndexed { index, hour ->
                        if (index > 0) {
                            OrbitListDivider()
                        }
                        PlanetaryHourRow(hour, onSetAlarm = onSetAlarm)
                    }
                }
            }
        }

        // Night Hours — grouped list
        item {
            OrbitDashboardCard(
                label = "Night Hours",
                labelColor = Color(0xFF8B5CF6),
                animationDelay = 240,
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    nightHours.forEachIndexed { index, hour ->
                        if (index > 0) {
                            OrbitListDivider()
                        }
                        PlanetaryHourRow(hour, onSetAlarm = onSetAlarm)
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}
