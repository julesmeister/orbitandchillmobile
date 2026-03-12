package com.julesmeister.orbitandchill.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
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
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarZone
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarTitle
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarAction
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
            OrbitAppBarZone {
                TopAppBar(
                    title = { OrbitAppBarTitle("Persons", "${persons.size} saved") },
                    actions = {
                        Box {
                            OrbitAppBarAction(
                                icon = Icons.Default.MoreVert,
                                contentDescription = "More options",
                                onClick = { showMenu = true }
                            )
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false },
                                offset = DpOffset(x = 0.dp, y = 4.dp),
                                modifier = Modifier
                                    .widthIn(min = 200.dp)
                                    .background(
                                        color = Color(0xFF1C1B1F),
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
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White,
                    ),
                    windowInsets = WindowInsets(0),
                )
                Spacer(Modifier.height(8.dp))
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                modifier = Modifier.shadow(
                    elevation = 3.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color.Black.copy(alpha = 0.15f),
                    spotColor = Color.Black.copy(alpha = 0.15f),
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp),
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
            // Recompute when persons list changes (add/edit/delete)
            val sortedPersons = remember(persons) {
                persons.sortedBy { it.name.lowercase() }
            }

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
                        .padding(start = 12.dp, end = 44.dp), // Space for fast scroller
                    verticalArrangement = Arrangement.spacedBy(6.dp)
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

                // A-Z Fast Scroller - recompose when persons list changes
                androidx.compose.runtime.key(sortedPersons) {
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
