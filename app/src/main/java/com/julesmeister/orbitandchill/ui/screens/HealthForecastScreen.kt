package com.julesmeister.orbitandchill.ui.screens

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.ui.components.OrbitTopAppBar
import com.julesmeister.orbitandchill.ui.components.OrbitBackButton
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.ui.screens.healthforecast.*
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import com.julesmeister.orbitandchill.viewmodel.HealthForecastViewModel
import com.julesmeister.orbitandchill.viewmodel.HealthForecastUiState
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Sort options for health forecasts
 */
enum class ForecastSortBy(val label: String) {
    SEVERITY("Severity"),
    DATE("Date"),
    PLANET("Planet")
}

/**
 * Health Forecast Screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthForecastScreen(
    person: Person?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val chartViewModel: ChartViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ChartViewModel(context.applicationContext as Application) as T
            }
        }
    )

    val forecastViewModel: HealthForecastViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                val app = context.applicationContext as Application
                val database = AppDatabase.getDatabase(app)
                return HealthForecastViewModel(database.healthForecastDao()) as T
            }
        }
    )

    val chartUiState by chartViewModel.chartUiState.collectAsState()
    val forecastUiState by forecastViewModel.uiState.collectAsState()

    var selectedTimeFrame by remember { mutableStateOf(ForecastTimeFrame.SIX_MONTHS) }
    var sortBy by remember { mutableStateOf(ForecastSortBy.SEVERITY) }
    val appBarState = rememberHideableAppBarState()

    LaunchedEffect(person?.id) {
        person?.let {
            chartViewModel.selectPerson(it)
            forecastViewModel.loadForecasts(it.id)
        }
    }

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitTopAppBar(
                title = "Health Forecast",
                subtitle = person?.name ?: "",
                navigationIcon = { OrbitBackButton(onClick = onBack) },
                hideableState = appBarState
            )
        }
    ) { padding ->
        val windowAdaptiveInfo = currentWindowAdaptiveInfo()
        val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(if (isTablet) 24.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 20.dp else 16.dp)
        ) {
            item {
                TimeFrameSelector(
                    selectedTimeFrame = selectedTimeFrame,
                    onTimeFrameSelected = { selectedTimeFrame = it }
                )
            }

            item { ForecastDescriptionCard(selectedTimeFrame) }

            item {
                Button(
                    onClick = {
                        if (person != null && chartUiState is com.julesmeister.orbitandchill.viewmodel.ChartUiState.Success) {
                            val chartData = (chartUiState as com.julesmeister.orbitandchill.viewmodel.ChartUiState.Success).chartData
                            forecastViewModel.generateForecasts(person, chartData, selectedTimeFrame)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = person != null && chartUiState is com.julesmeister.orbitandchill.viewmodel.ChartUiState.Success && forecastUiState !is HealthForecastUiState.Loading
                ) {
                    if (forecastUiState is HealthForecastUiState.Loading) {
                        com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            progressColor = MaterialTheme.colorScheme.onPrimary,
                            trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Analyzing transits...")
                    } else {
                        Text("Generate Forecast", fontWeight = FontWeight.Bold)
                    }
                }
            }

            when (forecastUiState) {
                is HealthForecastUiState.Loading -> {
                    item { LoadingStateCard() }
                }
                is HealthForecastUiState.Success -> {
                    val rawForecasts = (forecastUiState as HealthForecastUiState.Success).forecasts
                    val sortedForecasts = when (sortBy) {
                        ForecastSortBy.SEVERITY -> rawForecasts.sortedByDescending {
                            when (it.severityLevel) { "Critical" -> 4; "High" -> 3; "Moderate" -> 2; else -> 1 }
                        }
                        ForecastSortBy.DATE -> rawForecasts.sortedBy { it.startDate }
                        ForecastSortBy.PLANET -> rawForecasts.sortedBy { it.transitingPlanet }
                    }

                    if (sortedForecasts.isEmpty()) {
                        item { EmptyStateCard("No significant health transits found for this period") }
                    } else {
                        item { SortSelector(selectedSort = sortBy, onSortSelected = { sortBy = it }) }
                        item {
                            Text(
                                "Found ${sortedForecasts.size} significant transit${if (sortedForecasts.size != 1) "s" else ""}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        items(sortedForecasts) { forecast -> ForecastCard(forecast = forecast) }
                    }
                }
                is HealthForecastUiState.Error -> {
                    item { ErrorStateCard((forecastUiState as HealthForecastUiState.Error).message) }
                }
                is HealthForecastUiState.Empty -> {
                    if (person == null) {
                        item { EmptyStateCard("No person selected") }
                    }
                }
            }
        }
    }
}
