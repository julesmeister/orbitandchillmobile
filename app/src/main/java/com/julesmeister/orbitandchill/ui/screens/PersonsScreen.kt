package com.julesmeister.orbitandchill.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.dialogs.AddPersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.BirthdayAlarmDialog
import com.julesmeister.orbitandchill.ui.screens.persons.DeletePersonDialog
import com.julesmeister.orbitandchill.ui.screens.persons.EmptyPersonsState
import com.julesmeister.orbitandchill.ui.screens.persons.PersonsListView
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import com.julesmeister.orbitandchill.viewmodel.SyncState
import com.julesmeister.orbitandchill.viewmodel.UserManagementViewModel
import com.julesmeister.orbitandchill.util.UserPreferences
import androidx.compose.material.icons.filled.Sync


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonsScreen(
    onPersonClick: (Person) -> Unit = {},
    personsViewModel: PersonsViewModel
) {
    val context = LocalContext.current
    val viewModel = personsViewModel
    val persons by viewModel.persons.collectAsState()
    val syncState by viewModel.syncState.collectAsState()
    
    // Auth ViewModel to get current user
    val authViewModel: UserManagementViewModel = viewModel()
    val currentUser by authViewModel.currentUser.collectAsState(initial = null)
    val isPremium = UserPreferences.isSubscriptionActive(context)

    LaunchedEffect(currentUser?.id, isPremium) {
        viewModel.setSyncConfig(currentUser?.id, isPremium)
    }

    var showAddDialog by remember { mutableStateOf(false) }
    var personToEdit by remember { mutableStateOf<Person?>(null) }
    var personToDelete by remember { mutableStateOf<Person?>(null) }
    var personToSetAlarm by remember { mutableStateOf<Person?>(null) }
    var showMenu by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }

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
                isRefreshing = false
                snackbarHostState.showSnackbar(
                    "✨ Cloud sync complete! ${state.syncedCount} items updated.",
                    duration = SnackbarDuration.Short
                )
            }
            is SyncState.Error -> {
                isRefreshing = false
                snackbarHostState.showSnackbar(
                    "❌ Sync failed: ${state.message}",
                    duration = SnackbarDuration.Long
                )
            }
            is SyncState.Synced -> {
                isRefreshing = false
            }
            else -> {}
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier
                .nestedScroll(appBarState.nestedScrollConnection)
                .consumeWindowInsets(
                    WindowInsets.navigationBars.only(WindowInsetsSides.Bottom)
                ),
            containerColor = com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg,
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            topBar = {
            com.julesmeister.orbitandchill.ui.screens.persons.PersonsTopAppBar(
                personCount = persons.size,
                syncState = syncState,
                currentUser = currentUser,
                isPremium = isPremium,
                appBarState = appBarState,
                onExport = { viewModel.exportPersons(context) },
                onImport = { importFileLauncher.launch("application/json") },
                onSync = { currentUser?.let { viewModel.performSync(it.id) } }
            )
        },
        bottomBar = { BannerAdView() }
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = {
                isRefreshing = true
                if (!viewModel.pullToRefresh()) {
                    isRefreshing = false
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar(
                            if (currentUser == null) "Sign in to sync your data"
                            else "Premium required for cloud sync",
                            duration = SnackbarDuration.Short
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            if (persons.isEmpty()) {
                EmptyPersonsState(
                    onAddPersonClick = { showAddDialog = true },
                    modifier = Modifier
                )
            } else {
                PersonsListView(
                    persons = persons,
                    onPersonClick = { onPersonClick(it) },
                    onPersonEdit = { personToEdit = it },
                    onPersonDelete = { personToDelete = it },
                    onPersonAlarmClick = { personToSetAlarm = it },
                    modifier = Modifier,
                )
            }
        }
    }

    FloatingActionButton(
        onClick = { showAddDialog = true },
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(16.dp)
            .shadow(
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
