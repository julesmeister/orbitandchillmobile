package com.julesmeister.orbitandchill.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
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
import com.julesmeister.orbitandchill.ui.screens.persons.DeletePersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.EmptyPersonsState
import com.julesmeister.orbitandchill.ui.screens.persons.SwipeablePersonItem
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun PersonsScreen(
    onPersonClick: (Person) -> Unit = {}
) {
    val recomposeStart = System.currentTimeMillis()
    android.util.Log.d("PERF_COMPOSE", "🔄 PersonsScreen START recomposing")

    val context = LocalContext.current
    val viewModel: PersonsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PersonsViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )
    val personsCollectStart = System.currentTimeMillis()
    val persons by viewModel.persons.collectAsState()
    android.util.Log.d("PERF_COMPOSE", "⏱️ Persons collectAsState took ${System.currentTimeMillis() - personsCollectStart}ms - ${persons.size} persons")
    var showAddDialog by remember { mutableStateOf(false) }
    var personToEdit by remember { mutableStateOf<Person?>(null) }
    var personToDelete by remember { mutableStateOf<Person?>(null) }
    var showMenu by remember { mutableStateOf(false) }

    // Snackbar state for success feedback
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // File picker launcher for import
    val importFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            viewModel.importPersonsFromUri(context, it)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Persons") },
                actions = {
                    Box {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "More options")
                        }
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false },
                            offset = DpOffset(x = 0.dp, y = 4.dp),
                            modifier = Modifier
                                .widthIn(min = 200.dp)
                                .background(
                                    color = Color(0xFF1C1B1F), // Deep, rich dark background
                                    shape = RoundedCornerShape(20.dp)
                                ),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Export Persons",
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFFE6E1E5)
                                    )
                                },
                                onClick = {
                                    showMenu = false
                                    viewModel.exportPersons(context)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Upload,
                                        contentDescription = null,
                                        tint = Color(0xFF938F99),
                                        modifier = Modifier.size(22.dp)
                                    )
                                },
                                colors = MenuDefaults.itemColors(
                                    textColor = Color(0xFFE6E1E5)
                                ),
                                modifier = Modifier
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .clip(RoundedCornerShape(14.dp)),
                                contentPadding = PaddingValues(
                                    horizontal = 16.dp,
                                    vertical = 14.dp
                                )
                            )
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Import Persons",
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFFE6E1E5)
                                    )
                                },
                                onClick = {
                                    showMenu = false
                                    importFileLauncher.launch("application/json")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = null,
                                        tint = Color(0xFF938F99),
                                        modifier = Modifier.size(22.dp)
                                    )
                                },
                                colors = MenuDefaults.itemColors(
                                    textColor = Color(0xFFE6E1E5)
                                ),
                                modifier = Modifier
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .clip(RoundedCornerShape(14.dp)),
                                contentPadding = PaddingValues(
                                    horizontal = 16.dp,
                                    vertical = 14.dp
                                )
                            )
                        }
                    }
                }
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
            // Use derivedStateOf for expensive sorting operation
            val sortStart = System.currentTimeMillis()
            val sortedPersons = remember {
                derivedStateOf {
                    val sorted = persons.sortedBy { it.name.lowercase() }
                    android.util.Log.d("PERF_COMPOSE", "⏱️ Person sorting took ${System.currentTimeMillis() - sortStart}ms")
                    sorted
                }
            }.value

            val groupStart = System.currentTimeMillis()
            val groupedPersons = remember {
                derivedStateOf {
                    val grouped = sortedPersons.groupBy { it.name.first().uppercaseChar() }
                    android.util.Log.d("PERF_COMPOSE", "⏱️ Person grouping took ${System.currentTimeMillis() - groupStart}ms")
                    grouped
                }
            }.value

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

                // A-Z Fast Scroller - add key to prevent recomposition
                // Use persons.size as key since list identity changes on every update
                androidx.compose.runtime.key(persons.size) {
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
                }

                // Removed redundant ScrollingBubble - magnifying bubble in scroller is sufficient
            }
        }
    }
    android.util.Log.d("PERF_COMPOSE", "⏱️ PersonsScreen recomposition took ${System.currentTimeMillis() - recomposeStart}ms")

    // Add Person Dialog
    if (showAddDialog) {
        AddPersonDialog(
            onDismiss = { showAddDialog = false },
            onSave = { person ->
                viewModel.addPerson(person)
                showAddDialog = false
                // Show success message
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        message = "✨ ${person.name} added successfully",
                        duration = SnackbarDuration.Short
                    )
                }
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
                // Show success message
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        message = "✨ ${updatedPerson.name} updated successfully",
                        duration = SnackbarDuration.Short
                    )
                }
            },
            existingPerson = person
        )
    }

    // Delete Confirmation Dialog
    personToDelete?.let { person ->
        DeletePersonDialog(
            person = person,
            onDismiss = { personToDelete = null },
            onConfirmDelete = { deletedPerson ->
                viewModel.removePerson(deletedPerson)
                personToDelete = null
                // Show success message
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        message = "🗑️ ${deletedPerson.name} deleted",
                        duration = SnackbarDuration.Short
                    )
                }
            }
        )
    }
}
