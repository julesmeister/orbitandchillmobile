package com.julesmeister.orbitandchill.ui.screens

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.OrbitTopAppBar
import com.julesmeister.orbitandchill.ui.components.OrbitBackButton
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.ui.screens.electional.*
import com.julesmeister.orbitandchill.viewmodel.ElectionalUiState
import com.julesmeister.orbitandchill.viewmodel.ElectionalViewModel
import java.time.LocalDate

/**
 * Main Electional Astrology screen - "Time It Right"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectionalScreen(
    onNavigateBack: () -> Unit = {},
    onNavigateToPlanetaryHours: () -> Unit = {}
) {
    val context = LocalContext.current

    val viewModel: ElectionalViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ElectionalViewModel(context.applicationContext as Application) as T
            }
        }
    )

    val uiState by viewModel.uiState.collectAsState()
    val persons by viewModel.persons.collectAsState()
    val selectedPerson by viewModel.selectedPerson.collectAsState()
    val appBarState = rememberHideableAppBarState()

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitTopAppBar(
                title = "Electional Astrology",
                subtitle = "Time It Right",
                navigationIcon = {
                    OrbitBackButton(onClick = {
                        when (uiState) {
                            is ElectionalUiState.PersonSelection -> onNavigateBack()
                            is ElectionalUiState.GoalSelection -> viewModel.reset()
                            else -> viewModel.backToGoalSelection()
                        }
                    })
                },
                actions = {},
                hideableState = appBarState
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg)
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is ElectionalUiState.PersonSelection -> {
                    PersonSelectionView(
                        persons = persons,
                        onPersonSelected = { viewModel.selectPerson(it) }
                    )
                }
                is ElectionalUiState.GoalSelection -> {
                    selectedPerson?.let { person ->
                        val selectedGoal by viewModel.selectedGoal.collectAsState()
                        val selectedTimeRange by viewModel.selectedTimeRange.collectAsState()

                        ElectionalGoalSelection(
                            person = person,
                            selectedGoal = selectedGoal,
                            selectedTimeRange = selectedTimeRange,
                            onGoalSelected = { viewModel.selectGoal(it) },
                            onTimeRangeSelected = { viewModel.setTimeRange(it) },
                            onFindTiming = { viewModel.findOptimalTiming() }
                        )
                    }
                }
                is ElectionalUiState.Loading -> {
                    LoadingView(
                        currentDate = state.currentDate,
                        totalDays = state.totalDays,
                        scannedDays = state.scannedDays
                    )
                }
                is ElectionalUiState.ResultsReady -> {
                    ElectionalResults(
                        windows = state.windows,
                        person = state.person,
                        goal = state.goal,
                        onShowCalendar = { viewModel.generateCalendarView() }
                    )
                }
                is ElectionalUiState.CalendarView -> {
                    CalendarView(
                        month = state.month,
                        dayRatings = state.dayRatings,
                        person = state.person,
                        goal = state.goal,
                        onNextMonth = { viewModel.nextMonth() },
                        onPreviousMonth = { viewModel.previousMonth() },
                        onBackToResults = { viewModel.findOptimalTiming() }
                    )
                }
                is ElectionalUiState.Error -> {
                    ErrorView(message = state.message)
                }
            }
        }
    }
}

/**
 * Person selection view - reuses shared PersonsListView
 */
@Composable
private fun PersonSelectionView(
    persons: List<Person>,
    onPersonSelected: (Person) -> Unit
) {
    if (persons.isEmpty()) {
        com.julesmeister.orbitandchill.ui.components.CenteredEmptyState(
            icon = Icons.Default.AccessTime,
            title = "Find Perfect Timing",
            subtitle = "Add a person in the Persons tab to start finding optimal timing for important life events"
        )
    } else {
        com.julesmeister.orbitandchill.ui.screens.persons.PersonsListView(
            persons = persons,
            onPersonClick = onPersonSelected,
        )
    }
}


/**
 * Loading view with progress tracking
 */
@Composable
private fun LoadingView(
    currentDate: LocalDate?,
    totalDays: Int,
    scannedDays: Int
) {
    val progressMessage = buildString {
        append("Scanning planetary transits...")

        if (currentDate != null && totalDays > 0) {
            val percentage = (scannedDays.toFloat() / totalDays * 100).toInt()
            val formatter = java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy")
            append("\n\n")
            append("Analyzing: ${currentDate.format(formatter)}")
            append("\n\n")
            append("Day $scannedDays of $totalDays ($percentage%)")
        } else {
            append("\n\n")
            append("Calculating natal chart positions")
            append("\n\n")
            append("Preparing transit analysis")
        }
    }

    com.julesmeister.orbitandchill.ui.components.CenteredLoadingState(
        message = progressMessage
    )
}

/**
 * Error view
 */
@Composable
private fun ErrorView(message: String) {
    com.julesmeister.orbitandchill.ui.components.CenteredErrorState(
        message = message
    )
}
