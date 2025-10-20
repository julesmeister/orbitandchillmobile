package com.julesmeister.orbitandchill.ui.screens

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import com.julesmeister.orbitandchill.viewmodel.HealthForecastViewModel
import com.julesmeister.orbitandchill.viewmodel.HealthForecastUiState
import java.time.format.DateTimeFormatter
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
 * Displays long-term health predictions based on outer planet transits
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthForecastScreen(
    person: Person?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Get chart data for the selected person
    val chartViewModel: ChartViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ChartViewModel(context.applicationContext as Application) as T
            }
        }
    )

    // Get health forecast ViewModel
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

    // Load chart data and forecasts for person
    LaunchedEffect(person?.id) {
        person?.let {
            chartViewModel.selectPerson(it)
            forecastViewModel.loadForecasts(it.id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Health Forecast",
                            fontWeight = FontWeight.Bold
                        )
                        person?.let {
                            Text(
                                text = it.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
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
            // Time frame selector (split button style like chart filters)
            item {
                TimeFrameSelector(
                    selectedTimeFrame = selectedTimeFrame,
                    onTimeFrameSelected = { selectedTimeFrame = it }
                )
            }

            // Description card
            item {
                ForecastDescriptionCard(selectedTimeFrame)
            }

            // Generate button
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
                        Text(
                            text = "Generate Forecast",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Display forecasts or states
            when (forecastUiState) {
                is HealthForecastUiState.Loading -> {
                    item {
                        LoadingStateCard()
                    }
                }
                is HealthForecastUiState.Success -> {
                    val rawForecasts = (forecastUiState as HealthForecastUiState.Success).forecasts

                    // Sort forecasts based on selected sort option
                    val sortedForecasts = when (sortBy) {
                        ForecastSortBy.SEVERITY -> rawForecasts.sortedByDescending {
                            when (it.severityLevel) {
                                "Critical" -> 4
                                "High" -> 3
                                "Moderate" -> 2
                                else -> 1
                            }
                        }
                        ForecastSortBy.DATE -> rawForecasts.sortedBy { it.startDate }
                        ForecastSortBy.PLANET -> rawForecasts.sortedBy { it.transitingPlanet }
                    }

                    if (sortedForecasts.isEmpty()) {
                        item {
                            EmptyStateCard("No significant health transits found for this period")
                        }
                    } else {
                        // Sort selector
                        item {
                            SortSelector(
                                selectedSort = sortBy,
                                onSortSelected = { sortBy = it }
                            )
                        }

                        item {
                            Text(
                                text = "Found ${sortedForecasts.size} significant transit${if (sortedForecasts.size != 1) "s" else ""}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        items(sortedForecasts) { forecast ->
                            ForecastCard(forecast = forecast)
                        }
                    }
                }
                is HealthForecastUiState.Error -> {
                    item {
                        ErrorStateCard((forecastUiState as HealthForecastUiState.Error).message)
                    }
                }
                is HealthForecastUiState.Empty -> {
                    if (person == null) {
                        item {
                            EmptyStateCard("No person selected")
                        }
                    }
                }
            }
        }
    }
}

/**
 * Time Frame Selector - Split button style like chart filters
 */
@Composable
private fun TimeFrameSelector(
    selectedTimeFrame: ForecastTimeFrame,
    onTimeFrameSelected: (ForecastTimeFrame) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "⏱️ Time Frame",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        // Split button row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            ForecastTimeFrame.values().forEachIndexed { index, timeFrame ->
                val isFirst = index == 0
                val isLast = index == ForecastTimeFrame.values().size - 1

                Surface(
                    onClick = { onTimeFrameSelected(timeFrame) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = when {
                        isFirst -> RoundedCornerShape(
                            topStart = 12.dp, bottomStart = 12.dp,
                            topEnd = 4.dp, bottomEnd = 4.dp
                        )
                        isLast -> RoundedCornerShape(
                            topStart = 4.dp, bottomStart = 4.dp,
                            topEnd = 12.dp, bottomEnd = 12.dp
                        )
                        else -> RoundedCornerShape(4.dp)
                    },
                    color = if (selectedTimeFrame == timeFrame)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTimeFrame == timeFrame) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = timeFrame.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selectedTimeFrame == timeFrame) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (selectedTimeFrame == timeFrame)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

/**
 * Forecast Description Card
 */
@Composable
private fun ForecastDescriptionCard(timeFrame: ForecastTimeFrame) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🔮 What This Shows",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )

            Text(
                text = buildString {
                    append("This forecast analyzes ")
                    append("sustained outer planet transits ")
                    append("(Saturn, Uranus, Neptune, Pluto) over the next ")
                    append(timeFrame.label.lowercase())
                    append(".\n\n")
                    append("These slow-moving planets indicate:\n")
                    append("• Chronic health conditions\n")
                    append("• Major health transformations\n")
                    append("• Long-term wellness patterns\n")
                    append("• Preventive care opportunities")
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                lineHeight = 18.sp
            )
        }
    }
}

/**
 * Forecast Card - Adaptive design for phone and tablet
 */
@Composable
private fun ForecastCard(
    forecast: HealthForecast,
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val severityColor = when (forecast.severityLevel) {
        "Critical" -> Color(0xFFEF4444)
        "High" -> Color(0xFFFB923C)
        "Moderate" -> Color(0xFFFBBF24)
        else -> Color(0xFF10B981)
    }

    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (isTablet) 16.dp else 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isTablet) 20.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 14.dp else 12.dp)
        ) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${forecast.transitingPlanet} ${forecast.aspectType}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = forecast.natalPoint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }

                // Severity badge
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = severityColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = forecast.severityLevel,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = severityColor,
                        fontSize = 10.sp
                    )
                }
            }

            // Date range
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📅",
                    fontSize = 14.sp
                )
                Text(
                    text = "${forecast.startDate.format(dateFormatter)} - ${forecast.endDate.format(dateFormatter)}",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Affected systems
            if (forecast.affectedBodySystems.isNotEmpty()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🫀",
                        fontSize = 14.sp
                    )
                    Text(
                        text = forecast.affectedBodySystems,
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            HorizontalDivider()

            // Health concern
            Text(
                text = "Health Concern",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = forecast.healthConcern,
                style = MaterialTheme.typography.bodySmall,
                lineHeight = 18.sp
            )

            // Recommendations
            Text(
                text = "Recommendations",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = forecast.recommendations,
                style = MaterialTheme.typography.bodySmall,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/**
 * Loading State Card
 */
@Composable
private fun LoadingStateCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator()
                Text(
                    text = "Calculating outer planet transits...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

/**
 * Empty State Card
 */
@Composable
private fun EmptyStateCard(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

/**
 * Sort Selector - Split button style
 */
@Composable
private fun SortSelector(
    selectedSort: ForecastSortBy,
    onSortSelected: (ForecastSortBy) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "🔽 Sort By",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )

        // Split button row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            ForecastSortBy.values().forEachIndexed { index, sortOption ->
                val isFirst = index == 0
                val isLast = index == ForecastSortBy.values().size - 1

                Surface(
                    onClick = { onSortSelected(sortOption) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = when {
                        isFirst -> RoundedCornerShape(
                            topStart = 10.dp, bottomStart = 10.dp,
                            topEnd = 4.dp, bottomEnd = 4.dp
                        )
                        isLast -> RoundedCornerShape(
                            topStart = 4.dp, bottomStart = 4.dp,
                            topEnd = 10.dp, bottomEnd = 10.dp
                        )
                        else -> RoundedCornerShape(4.dp)
                    },
                    color = if (selectedSort == sortOption)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedSort == sortOption) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sortOption.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selectedSort == sortOption) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp,
                            color = if (selectedSort == sortOption)
                                MaterialTheme.colorScheme.onPrimary
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

/**
 * Error State Card
 */
@Composable
private fun ErrorStateCard(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "⚠️",
                    fontSize = 32.sp
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}