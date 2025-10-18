package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.dialogs.AddPersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.AlphabetHeader
import com.julesmeister.orbitandchill.ui.screens.persons.AlphabeticalFastScroller
import com.julesmeister.orbitandchill.ui.screens.persons.EmptyPersonsState
import com.julesmeister.orbitandchill.ui.screens.persons.SwipeablePersonItem
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun PersonsScreen(
    onPersonClick: (Person) -> Unit = {}
) {
    val context = LocalContext.current
    val viewModel: PersonsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PersonsViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )
    val persons by viewModel.persons.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var personToEdit by remember { mutableStateOf<Person?>(null) }
    var personToDelete by remember { mutableStateOf<Person?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Persons") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Person")
            }
        }
    ) { paddingValues ->
        if (persons.isEmpty()) {
            EmptyPersonsState(
                onAddPersonClick = { showAddDialog = true },
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            // Sort persons alphabetically and group by first letter
            val sortedPersons = remember(persons) { persons.sortedBy { it.name.lowercase() } }
            val groupedPersons = remember(sortedPersons) {
                sortedPersons.groupBy { it.name.first().uppercaseChar() }
            }
            val listState = rememberLazyListState()
            val coroutineScope = rememberCoroutineScope()

            // Track which letter is currently visible for scrolling bubble
            val currentLetter = remember {
                derivedStateOf {
                    val firstVisibleIndex = listState.firstVisibleItemIndex
                    // Calculate which letter section we're in
                    var itemCount = 1 // Start with spacer
                    for ((letter, personsInSection) in groupedPersons) {
                        itemCount++ // header
                        if (firstVisibleIndex < itemCount + personsInSection.size) {
                            return@derivedStateOf letter
                        }
                        itemCount += personsInSection.size
                    }
                    null
                }
            }

            // Show bubble when scrolling
            val isScrolling by remember {
                derivedStateOf {
                    listState.isScrollInProgress
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                LazyColumn(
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
                            AlphabetHeader(letter = letter)
                        }

                        items(personsInSection, key = { it.id }) { person ->
                            SwipeablePersonItem(
                                person = person,
                                onClick = { onPersonClick(person) },
                                onEdit = { personToEdit = person },
                                onDelete = { personToDelete = person }
                            )
                        }
                    }

                    item { Spacer(modifier = Modifier.height(8.dp)) }
                }

                // A-Z Fast Scroller
                AlphabeticalFastScroller(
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
                            targetIndex += 1 + personsInSection.size // header + items
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 4.dp)
                )

                // Removed redundant ScrollingBubble - magnifying bubble in scroller is sufficient
            }
        }
    }

    // Add Person Dialog
    if (showAddDialog) {
        AddPersonDialog(
            onDismiss = { showAddDialog = false },
            onSave = { person ->
                viewModel.addPerson(person)
                showAddDialog = false
            }
        )
    }

    // Edit Person Dialog
    personToEdit?.let { person ->
        AddPersonDialog(
            onDismiss = { personToEdit = null },
            onSave = { updatedPerson ->
                viewModel.updatePerson(updatedPerson)
                personToEdit = null
            },
            existingPerson = person
        )
    }

    // Delete Confirmation Dialog with bubble style
    personToDelete?.let { person ->
        var visible by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            visible = true
        }

        Dialog(
            onDismissRequest = { personToDelete = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .wrapContentHeight()
            ) {
                // Blurred animated background
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .blur(100.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.error.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Header bubble
                    com.julesmeister.orbitandchill.ui.components.AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.error.copy(alpha = 0.95f),
                        delay = 0,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onError,
                                    modifier = Modifier.size(32.dp)
                                )
                                Text(
                                    text = "Delete Person?",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onError
                                )
                            }
                        }
                    }

                    // Person info in bubble
                    com.julesmeister.orbitandchill.ui.components.AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFFFEBEE),
                        delay = 100,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = person.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1a1a1a)
                            )
                            Text(
                                text = person.birthPlace,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1a1a1a).copy(alpha = 0.8f)
                            )
                            Text(
                                text = "${person.birthDateTime.toLocalDate()} at ${person.birthDateTime.toLocalTime()}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF1a1a1a).copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Warning message in bubble
                    com.julesmeister.orbitandchill.ui.components.AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFFFF3E0),
                        delay = 200,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Text(
                            text = "⚠️ This action cannot be undone. All data for this person will be permanently deleted.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFE65100)
                        )
                    }

                    // Buttons bubble
                    com.julesmeister.orbitandchill.ui.components.AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.errorContainer,
                        delay = 300,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { personToDelete = null },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Cancel")
                            }
                            Button(
                                onClick = {
                                    viewModel.removePerson(person)
                                    personToDelete = null
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Delete")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
