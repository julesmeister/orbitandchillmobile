package com.julesmeister.orbitandchill.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.dialogs.AddPersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.BirthdayAlarmDialog
import com.julesmeister.orbitandchill.ui.screens.persons.DeletePersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.EmptyPersonsState
import com.julesmeister.orbitandchill.ui.screens.persons.PersonsListView
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarZone
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarTitle
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarAction
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import com.julesmeister.orbitandchill.viewmodel.SyncState
import com.julesmeister.orbitandchill.viewmodel.UserManagementViewModel
import androidx.compose.material.icons.filled.Sync

@OptIn(ExperimentalMaterial3Api::class)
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
    val syncState by viewModel.syncState.collectAsState()
    
    // Auth ViewModel to get current user
    val authViewModel: UserManagementViewModel = viewModel()
    val currentUser by authViewModel.currentUser.collectAsState(initial = null)
    
    var showAddDialog by remember { mutableStateOf(false) }
    var personToEdit by remember { mutableStateOf<Person?>(null) }
    var personToDelete by remember { mutableStateOf<Person?>(null) }
    var personToSetAlarm by remember { mutableStateOf<Person?>(null) }
    var showMenu by remember { mutableStateOf(false) }

    // Snackbar state for success feedback
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val appBarState = rememberHideableAppBarState()

    // File picker launcher for import
    val importFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            viewModel.importPersonsFromUri(context, it)
        }
    }

    // Handle Sync state changes
    LaunchedEffect(syncState) {
        when (val state = syncState) {
            is SyncState.Success -> {
                snackbarHostState.showSnackbar(
                    "✨ Cloud sync complete! ${state.syncedCount} items updated.",
                    duration = SnackbarDuration.Short
                )
            }
            is SyncState.Error -> {
                snackbarHostState.showSnackbar(
                    "❌ Sync failed: ${state.message}",
                    duration = SnackbarDuration.Long
                )
            }
            else -> {}
        }
    }

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        containerColor = com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            OrbitAppBarZone(hideableState = appBarState) {
                TopAppBar(
                    title = { 
                        val subtitle = if (syncState is SyncState.Syncing) "Syncing..." else "${persons.size} saved"
                        OrbitAppBarTitle("Persons", subtitle) 
                    },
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

                                if (currentUser != null) {
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = "Sync with Cloud",
                                                fontWeight = FontWeight.Medium,
                                                color = Color(0xFFE6E1E5)
                                            )
                                        },
                                        onClick = {
                                            showMenu = false
                                            viewModel.performSync(currentUser!!.id)
                                        },
                                        leadingIcon = {
                                            if (syncState is SyncState.Syncing) {
                                                CircularProgressIndicator(
                                                    modifier = Modifier.size(20.dp),
                                                    strokeWidth = 2.dp,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            } else {
                                                Icon(
                                                    imageVector = Icons.Default.Sync,
                                                    contentDescription = null,
                                                    tint = Color(0xFF938F99),
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }
                                        },
                                        enabled = syncState !is SyncState.Syncing,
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
        },
        bottomBar = { BannerAdView() }
    ) { paddingValues ->
        if (persons.isEmpty()) {
            EmptyPersonsState(
                onAddPersonClick = { showAddDialog = true },
                modifier = Modifier.padding(paddingValues)
            )
        } else {
            PersonsListView(
                persons = persons,
                onPersonClick = { onPersonClick(it) },
                onPersonEdit = { personToEdit = it },
                onPersonDelete = { personToDelete = it },
                onPersonAlarmClick = { personToSetAlarm = it },
                modifier = Modifier.padding(paddingValues),
            )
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

    // Birthday Alarm Dialog
    personToSetAlarm?.let { person ->
        BirthdayAlarmDialog(
            person = person,
            onDismiss = { personToSetAlarm = null }
        )
    }
}
