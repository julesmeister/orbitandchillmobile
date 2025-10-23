package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.ChartUiState
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartScreen(
    onNavigateToPersons: () -> Unit,
    preselectedPersonId: String? = null
) {
    val screenStart = System.currentTimeMillis()
    android.util.Log.d("PERF_COMPOSE", "🔄 ChartScreen START composing")

    val context = LocalContext.current

    // Get PersonsViewModel to access list of persons
    val personsViewModel: PersonsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return PersonsViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val chartViewModel: ChartViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ChartViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val personsCollectStart = System.currentTimeMillis()
    val persons by personsViewModel.persons.collectAsState()
    android.util.Log.d("PERF_COMPOSE", "⏱️ ChartScreen persons collect took ${System.currentTimeMillis() - personsCollectStart}ms")

    val selectedPersonCollectStart = System.currentTimeMillis()
    val selectedPerson by chartViewModel.selectedPerson.collectAsState()
    android.util.Log.d("PERF_COMPOSE", "⏱️ ChartScreen selectedPerson collect took ${System.currentTimeMillis() - selectedPersonCollectStart}ms")

    val chartStateCollectStart = System.currentTimeMillis()
    val chartUiState by chartViewModel.chartUiState.collectAsState()
    android.util.Log.d("PERF_COMPOSE", "⏱️ ChartScreen chartUiState collect took ${System.currentTimeMillis() - chartStateCollectStart}ms")

    var expanded by remember { mutableStateOf(false) }
    var showHealthForecast by remember { mutableStateOf(false) }

    // Handle preselected person from navigation
    LaunchedEffect(preselectedPersonId, persons) {
        if (preselectedPersonId != null && persons.isNotEmpty()) {
            val person = persons.find { it.id == preselectedPersonId }
            if (person != null && selectedPerson?.id != preselectedPersonId) {
                chartViewModel.selectPerson(person)
            }
        }
    }

    android.util.Log.d("PERF_COMPOSE", "⏱️ ChartScreen composition took ${System.currentTimeMillis() - screenStart}ms - State: ${chartUiState::class.simpleName}")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Natal Chart")

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Refresh button - only show when chart is loaded
                            if (chartUiState is ChartUiState.Success) {
                                IconButton(
                                    onClick = { chartViewModel.refreshChart() }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Refresh chart",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // Person selector dropdown
                            PersonSelector(
                                persons = persons,
                                selectedPerson = selectedPerson,
                                expanded = expanded,
                                onExpandChange = { expanded = it },
                                onPersonSelected = { person ->
                                    chartViewModel.selectPerson(person)
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        when (val state = chartUiState) {
            is ChartUiState.Empty -> {
                android.util.Log.d("PERF_COMPOSE", "📄 ChartScreen showing Empty state")
                if (persons.isEmpty()) {
                    EmptyChartState(
                        onNavigateToPersons = onNavigateToPersons,
                        modifier = Modifier.padding(paddingValues)
                    )
                } else {
                    EmptySelectionState(modifier = Modifier.padding(paddingValues))
                }
            }
            is ChartUiState.Loading -> {
                android.util.Log.d("PERF_COMPOSE", "📄 ChartScreen showing Loading state")
                LoadingState(modifier = Modifier.padding(paddingValues))
            }
            is ChartUiState.Success -> {
                android.util.Log.d("PERF_COMPOSE", "📄 ChartScreen showing Success state")
                ChartContentView(
                    person = selectedPerson!!,
                    chartSvg = state.chartSvg,
                    paddingValues = paddingValues,
                    chartData = state.chartData,
                    onHealthForecastClick = { showHealthForecast = true }
                )
            }
            is ChartUiState.Error -> {
                android.util.Log.d("PERF_COMPOSE", "📄 ChartScreen showing Error state: ${state.message}")
                ErrorState(
                    message = state.message,
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }

    // Health Forecast Screen overlay
    if (showHealthForecast && selectedPerson != null) {
        HealthForecastScreen(
            person = selectedPerson,
            onBack = { showHealthForecast = false }
        )
    }
}
