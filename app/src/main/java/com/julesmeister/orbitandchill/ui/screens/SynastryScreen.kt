package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.derivedStateOf
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.screens.synastry.*
import com.julesmeister.orbitandchill.ui.components.BackToTopButton
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.OrbitTopAppBar
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import com.julesmeister.orbitandchill.viewmodel.RelationshipViewModel
import com.julesmeister.orbitandchill.viewmodel.SynastryUiState
import com.julesmeister.orbitandchill.viewmodel.SynastryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SynastryScreen(
    personsViewModel: PersonsViewModel
) {
    val context = LocalContext.current

    val synastryViewModel: SynastryViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return SynastryViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val relationshipViewModel: RelationshipViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return RelationshipViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val persons by personsViewModel.persons.collectAsState()
    val synastryUiState by synastryViewModel.uiState.collectAsState()
    val savedPerson1Id by synastryViewModel.selectedPerson1Id.collectAsState()
    val savedPerson2Id by synastryViewModel.selectedPerson2Id.collectAsState()
    val currentRelationship by relationshipViewModel.currentRelationship.collectAsState()

    var person1 by remember { mutableStateOf<Person?>(null) }
    var person2 by remember { mutableStateOf<Person?>(null) }
    var expanded1 by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }
    var card1Expanded by remember { mutableStateOf(false) }
    var card2Expanded by remember { mutableStateOf(false) }

    // Restore saved selections when persons list loads
    LaunchedEffect(persons, savedPerson1Id, savedPerson2Id) {
        if (persons.isNotEmpty()) {
            if (person1 == null && savedPerson1Id != null) {
                person1 = persons.find { it.id.toString() == savedPerson1Id }
            }
            if (person2 == null && savedPerson2Id != null) {
                person2 = persons.find { it.id.toString() == savedPerson2Id }
            }
        }
    }

    // Load relationship when both people are selected
    LaunchedEffect(person1, person2) {
        if (person1 != null && person2 != null) {
            relationshipViewModel.loadRelationship(person1!!.id, person2!!.id)
        }
    }

    // Automatically analyze when both people are selected and relationship data loaded
    LaunchedEffect(person1, person2, currentRelationship) {
        if (person1 != null && person2 != null) {
            synastryViewModel.analyzeSynastry(person1!!, person2!!, currentRelationship)
        }
    }

    // Get window size for adaptive layout
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp

    // Alternative approach: Use WindowSizeClass
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val windowWidthSizeClass = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass

    // Consider it a tablet if width >= 600dp OR WindowWidthSizeClass is EXPANDED
    val isTablet = screenWidthDp >= 600 || windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val appBarState = rememberHideableAppBarState()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            OrbitTopAppBar(title = "Synastry", subtitle = "Compatibility Analysis", hideableState = appBarState)
        },
        bottomBar = { BannerAdView() }
    ) { paddingValues ->
        if (persons.isEmpty()) {
            EmptySynastryState(
                modifier = Modifier.padding(paddingValues)
            )
        } else if (persons.size == 1) {
            NeedMorePeopleState(
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            val scrollState = rememberScrollState()
            val showBackToTop by remember {
                derivedStateOf { scrollState.value > 500 }
            }
            val coroutineScope = rememberCoroutineScope()
            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(scrollState)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                // Header card with explanation
                HeaderCard()

                // Check if both are selected and in compact mode (neither card expanded)
                val bothSelectedAndCompact = person1 != null && person2 != null && !card1Expanded && !card2Expanded

                // Adaptive layout for person selectors
                if (isTablet || bothSelectedAndCompact) {
                    // Tablet layout OR both selected (compact side-by-side)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Person 1 selector
                        PersonSelectorCard(
                            title = "Person 1",
                            subtitle = "Select first person",
                            icon = Icons.Default.Person,
                            selectedPerson = person1,
                            persons = persons,
                            expanded = expanded1,
                            onExpandChange = { expanded1 = it },
                            onPersonSelected = {
                                person1 = it
                                synastryViewModel.selectPerson1(it.id.toString())
                            },
                            gradientColors = listOf(
                                Color(0xFFE3F2FD),
                                Color(0xFFBBDEFB)
                            ),
                            modifier = Modifier.weight(1f),
                            onCardExpandedChange = { card1Expanded = it }
                        )

                        // Heart icon in center (smaller when both compact)
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            modifier = Modifier
                                .size(if (bothSelectedAndCompact && !isTablet) 24.dp else 40.dp)
                                .align(if (bothSelectedAndCompact && !isTablet) Alignment.CenterVertically else Alignment.Top)
                                .padding(top = if (bothSelectedAndCompact && !isTablet) 0.dp else 8.dp),
                            tint = Color(0xFFE53935) // Red color
                        )

                        // Person 2 selector with optimized filtering
                        val filteredPersons2 = remember {
                            derivedStateOf { persons.filter { it.id != person1?.id } }
                        }.value

                        PersonSelectorCard(
                            title = "Person 2",
                            subtitle = "Select second person",
                            icon = Icons.Default.Person,
                            selectedPerson = person2,
                            persons = filteredPersons2,
                            expanded = expanded2,
                            onExpandChange = { expanded2 = it },
                            onPersonSelected = {
                                person2 = it
                                synastryViewModel.selectPerson2(it.id.toString())
                            },
                            gradientColors = listOf(
                                Color(0xFFFCE4EC),
                                Color(0xFFF8BBD0)
                            ),
                            modifier = Modifier.weight(1f),
                            onCardExpandedChange = { card2Expanded = it }
                        )
                    }
                } else {
                    // Phone layout - stacked vertically (when not both selected OR one is expanded)
                    // Person 1 selector
                    PersonSelectorCard(
                        title = "Person 1",
                        subtitle = "Select first person",
                        icon = Icons.Default.Person,
                        selectedPerson = person1,
                        persons = persons,
                        expanded = expanded1,
                        onExpandChange = { expanded1 = it },
                        onPersonSelected = {
                            person1 = it
                            synastryViewModel.selectPerson1(it.id.toString())
                        },
                        gradientColors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFBBDEFB)
                        ),
                        onCardExpandedChange = { card1Expanded = it }
                    )

                    // Heart divider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = Color(0xFFE53935) // Red color
                        )
                    }

                    // Person 2 selector with optimized filtering
                    val filteredPersons2Stacked = remember {
                        derivedStateOf { persons.filter { it.id != person1?.id } }
                    }.value

                    PersonSelectorCard(
                        title = "Person 2",
                        subtitle = "Select second person",
                        icon = Icons.Default.Person,
                        selectedPerson = person2,
                        persons = filteredPersons2Stacked,
                        expanded = expanded2,
                        onExpandChange = { expanded2 = it },
                        onPersonSelected = {
                            person2 = it
                            synastryViewModel.selectPerson2(it.id.toString())
                        },
                        gradientColors = listOf(
                            Color(0xFFFCE4EC),
                            Color(0xFFF8BBD0)
                        ),
                        onCardExpandedChange = { card2Expanded = it }
                    )
                }

                // Display synastry results automatically
                if (person1 != null && person2 != null) {
                    Spacer(modifier = Modifier.height(8.dp))

                    when (synastryUiState) {
                        is SynastryUiState.Loading -> {
                            LoadingCompatibilityCard()
                        }
                        is SynastryUiState.Success -> {
                            val state = synastryUiState as SynastryUiState.Success
                            SynastryResultsView(
                                person1 = person1!!,
                                person2 = person2!!,
                                chart1 = state.chart1,
                                chart2 = state.chart2,
                                compatibility = state.compatibility,
                                compositeChart = state.compositeChart,
                                snackbarHostState = snackbarHostState
                            )
                        }
                        is SynastryUiState.Error -> {
                            ErrorCard((synastryUiState as SynastryUiState.Error).message)
                        }
                        else -> {
                            // Show loading indicator while initial calculation happens
                            LoadingCompatibilityCard()
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
            BackToTopButton(
                visible = showBackToTop,
                onClick = {
                    coroutineScope.launch {
                        scrollState.animateScrollTo(0)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 100.dp, end = 16.dp)
            )
            }
        }
    }
}

@Composable
fun EmptySynastryState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "No People Added Yet",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add at least 2 people in the Persons tab to analyze compatibility",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun NeedMorePeopleState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Need One More Person",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add at least one more person in the Persons tab to analyze compatibility",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
