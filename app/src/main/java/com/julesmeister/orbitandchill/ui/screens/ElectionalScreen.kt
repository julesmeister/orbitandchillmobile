package com.julesmeister.orbitandchill.ui.screens

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.screens.electional.*
import com.julesmeister.orbitandchill.viewmodel.ElectionalUiState
import com.julesmeister.orbitandchill.viewmodel.ElectionalViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Main Electional Astrology screen - "Time It Right"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectionalScreen(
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Electional Astrology")
                },
                navigationIcon = {
                    if (uiState !is ElectionalUiState.PersonSelection) {
                        IconButton(onClick = {
                            when (uiState) {
                                is ElectionalUiState.GoalSelection -> viewModel.reset()
                                else -> viewModel.backToGoalSelection()
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToPlanetaryHours) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Planetary Hours"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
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
 * Person selection view - exactly like Persons tab
 */
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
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
        // Sort persons alphabetically and group by first letter
        val sortedPersons = remember(persons) { persons.sortedBy { it.name.lowercase() } }
        val groupedPersons = remember(sortedPersons) {
            sortedPersons.groupBy { it.name.first().uppercaseChar() }
        }
        val listState = androidx.compose.foundation.lazy.rememberLazyListState()
        val coroutineScope = rememberCoroutineScope()

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            androidx.compose.foundation.lazy.LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .padding(end = 40.dp), // Space for fast scroller
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }

                // Group persons by letter with sticky headers
                groupedPersons.forEach { (letter, personsInSection) ->
                    stickyHeader {
                        com.julesmeister.orbitandchill.ui.screens.persons.AlphabetHeader(letter = letter)
                    }

                    items(personsInSection, key = { it.id }) { person ->
                        com.julesmeister.orbitandchill.ui.screens.persons.SwipeablePersonItem(
                            person = person,
                            onClick = { onPersonSelected(person) },
                            onEdit = {},
                            onDelete = {}
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(8.dp)) }
            }

            // A-Z Fast Scroller
            com.julesmeister.orbitandchill.ui.screens.persons.AlphabeticalFastScroller(
                persons = sortedPersons,
                listState = listState,
                onLetterSelected = { letter ->
                    // Find the index of the first person with this letter
                    var targetIndex = 1 // Start after initial spacer
                    for ((groupLetter, personsInSection) in groupedPersons) {
                        if (groupLetter == letter) {
                            coroutineScope.launch {
                                listState.animateScrollToItem(targetIndex)
                            }
                            break
                        }
                        targetIndex++ // header
                        targetIndex += personsInSection.size // persons in this section
                    }
                },
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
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
