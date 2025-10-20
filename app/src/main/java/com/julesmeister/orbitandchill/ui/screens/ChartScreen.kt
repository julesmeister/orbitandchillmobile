package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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

    val persons by personsViewModel.persons.collectAsState()
    val selectedPerson by chartViewModel.selectedPerson.collectAsState()
    val chartUiState by chartViewModel.chartUiState.collectAsState()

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
            )
        }
    ) { paddingValues ->
        when (chartUiState) {
            is ChartUiState.Empty -> {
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
                LoadingState(modifier = Modifier.padding(paddingValues))
            }
            is ChartUiState.Success -> {
                val successState = chartUiState as ChartUiState.Success
                ChartContentView(
                    person = selectedPerson!!,
                    chartSvg = successState.chartSvg,
                    paddingValues = paddingValues,
                    chartData = successState.chartData,
                    onHealthForecastClick = { showHealthForecast = true }
                )
            }
            is ChartUiState.Error -> {
                ErrorState(
                    message = (chartUiState as ChartUiState.Error).message,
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
