package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.UserManagementUiState
import com.julesmeister.orbitandchill.viewmodel.UserManagementViewModel

private enum class UserFilter(val label: String) {
    ALL("All"), ACTIVE("Active"), BANNED("Banned"), ADMINS("Admins"), PREMIUM("Premium")
}

private fun List<User>.applyFilter(filter: UserFilter): List<User> = when (filter) {
    UserFilter.ALL -> this
    UserFilter.ACTIVE -> filter { it.isActive }
    UserFilter.BANNED -> filter { !it.isActive }
    UserFilter.ADMINS -> filter { it.role == UserRole.ADMIN || it.role == UserRole.SUPER_ADMIN }
    UserFilter.PREMIUM -> filter { it.isPremium }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManagementScreen(
    onNavigateBack: () -> Unit,
    viewModel: UserManagementViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var showStatsScreen by remember { mutableStateOf(false) }
    var activeFilter by remember { mutableStateOf(UserFilter.ALL) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.actionError.collect { message ->
            message?.let { snackbarHostState.showSnackbar(it) }
        }
    }

    if (showStatsScreen) {
        UserStatsScreen(
            stats = viewModel.getStats(),
            onNavigateBack = { showStatsScreen = false },
            onRefresh = { viewModel.loadUsers() }
        )
        return
    }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("User Management", color = OrbitOnSurface, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = OrbitOnSurface
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showStatsScreen = true }) {
                        Icon(Icons.Default.BarChart, contentDescription = "Stats", tint = OrbitOnSurface)
                    }
                    IconButton(onClick = { viewModel.loadUsers() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = OrbitOnSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = OrbitSurfaceBg)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AdminSearchField(
                query = searchQuery,
                onQueryChange = { viewModel.updateSearchQuery(it) }
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserFilter.entries.forEach { filter ->
                    FilterChip(
                        selected = activeFilter == filter,
                        onClick = { activeFilter = filter },
                        label = { Text(filter.label, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = OrbitPrimary.copy(alpha = 0.15f),
                            selectedLabelColor = OrbitPrimary,
                            containerColor = OrbitSelectorBg,
                            labelColor = OrbitOnSurfaceVariant
                        ),
                        border = if (activeFilter == filter) {
                            FilterChipDefaults.filterChipBorder(enabled = true, selected = true)
                        } else null
                    )
                }
            }

            when (val state = uiState) {
                is UserManagementUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = OrbitPrimary)
                    }
                }
                is UserManagementUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.message, color = MaterialTheme.colorScheme.error)
                    }
                }
                is UserManagementUiState.Success -> {
                    val filteredUsers = state.users.applyFilter(activeFilter)

                    Text(
                        text = "${filteredUsers.size} user${if (filteredUsers.size == 1) "" else "s"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = OrbitOnSurfaceVariant
                    )

                    if (filteredUsers.isEmpty()) {
                        AdminEmptyState(
                            icon = Icons.Default.PersonSearch,
                            title = "No users found",
                            description = "Try a different search term or filter"
                        )
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(0.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(items = filteredUsers, key = { _, user -> user.id }) { index, user ->
                                Column {
                                    UserItem(
                                        user = user,
                                        onToggleStatus = { viewModel.toggleUserActiveStatus(user.id, user.isActive) },
                                        onRoleChange = { newRole -> viewModel.updateUserRole(user.id, newRole) },
                                        onDelete = { viewModel.deleteUser(user.id) },
                                        shape = joinedListItemShape(index, filteredUsers.size)
                                    )
                                    if (index != filteredUsers.lastIndex) {
                                        Box(Modifier.fillMaxWidth().background(Color.White)) {
                                            OrbitListDivider()
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

