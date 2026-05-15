package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.*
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

    Scaffold(
        containerColor = OrbitSurfaceBg,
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
                    val users = state.users.sortedByDescending { it.isPremium }
                    if (users.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No users found", color = OrbitOnSurfaceVariant)
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(users) { user ->
                                UserPremiumItem(
                                    user = user,
                                    onGrantPremium = { viewModel.grantPremium(user.id) },
                                    onRevokePremium = { viewModel.revokePremium(user.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
