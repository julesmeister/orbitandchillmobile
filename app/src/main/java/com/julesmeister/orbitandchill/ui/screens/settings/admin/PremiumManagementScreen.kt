package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.PremiumActionEvent
import com.julesmeister.orbitandchill.viewmodel.UserManagementUiState
import com.julesmeister.orbitandchill.viewmodel.UserManagementViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PremiumManagementScreen(
    onNavigateBack: () -> Unit,
    viewModel: UserManagementViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var showPremiumOnly by remember { mutableStateOf(true) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.actionError.collect { message ->
            message?.let { snackbarHostState.showSnackbar(it) }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.actionSuccess.collect { event ->
            event?.let {
                val actionLabel = if (it.wasGrant) "View Premium" else "View Free"
                val result = snackbarHostState.showSnackbar(
                    message = it.message,
                    actionLabel = actionLabel,
                    duration = SnackbarDuration.Short
                )
                if (result == SnackbarResult.ActionPerformed) {
                    showPremiumOnly = it.wasGrant
                }
            }
        }
    }

    Scaffold(
        containerColor = OrbitSurfaceBg,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Premium Management", color = OrbitOnSurface, fontWeight = FontWeight.SemiBold) },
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
                    val filteredUsers = state.users
                        .filter { if (showPremiumOnly) it.isPremium else !it.isPremium }
                        .sortedByDescending { it.isPremium }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilterChip(
                            selected = showPremiumOnly,
                            onClick = { showPremiumOnly = true },
                            leadingIcon = { Icon(Icons.Default.Star, null, modifier = Modifier.size(16.dp)) },
                            label = { Text("Premium (${state.users.count { it.isPremium }})", style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFF59E0B).copy(alpha = 0.15f),
                                selectedLabelColor = Color(0xFFF59E0B),
                                selectedLeadingIconColor = Color(0xFFF59E0B),
                                containerColor = OrbitSelectorBg,
                                labelColor = OrbitOnSurfaceVariant
                            ),
                            border = if (showPremiumOnly) FilterChipDefaults.filterChipBorder(enabled = true, selected = true) else null
                        )
                        FilterChip(
                            selected = !showPremiumOnly,
                            onClick = { showPremiumOnly = false },
                            leadingIcon = { Icon(Icons.Default.Person, null, modifier = Modifier.size(16.dp)) },
                            label = { Text("Free (${state.users.count { !it.isPremium }})", style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = OrbitPrimary.copy(alpha = 0.15f),
                                selectedLabelColor = OrbitPrimary,
                                selectedLeadingIconColor = OrbitPrimary,
                                containerColor = OrbitSelectorBg,
                                labelColor = OrbitOnSurfaceVariant
                            ),
                            border = if (!showPremiumOnly) FilterChipDefaults.filterChipBorder(enabled = true, selected = true) else null
                        )
                    }

                    if (filteredUsers.isEmpty()) {
                        AdminEmptyState(
                            icon = if (showPremiumOnly) Icons.Default.Star else Icons.Default.People,
                            title = if (showPremiumOnly) "No premium users" else "No free tier users",
                            description = if (showPremiumOnly) "Grant premium access from the free tier list" else "All users currently have premium access"
                        )
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(0.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(filteredUsers, key = { _, user -> user.id }) { index, user ->
                                Column {
                                    UserPremiumItem(
                                        user = user,
                                        onGrantPremium = { viewModel.grantPremium(user.id) },
                                        onRevokePremium = { viewModel.revokePremium(user.id) },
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
