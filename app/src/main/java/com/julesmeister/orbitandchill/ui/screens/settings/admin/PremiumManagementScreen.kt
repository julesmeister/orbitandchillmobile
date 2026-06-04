package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
                    val stats = viewModel.getStats()
                    val count = if (showPremiumOnly) stats.total - stats.premium else stats.premium

                    Box {
                        IconButton(onClick = { showPremiumOnly = !showPremiumOnly }) {
                            Icon(
                                imageVector = Icons.Default.SwapHoriz,
                                contentDescription = if (showPremiumOnly) "Show free tier" else "Show premium",
                                tint = OrbitOnSurface
                            )
                        }
                        if (count > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .offset(x = (-4).dp, y = (-2).dp)
                                    .heightIn(min = 16.dp)
                                    .wrapContentWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.Red)
                                    .padding(horizontal = 4.dp, vertical = 1.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$count",
                                    fontSize = 9.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 12.sp
                                )
                            }
                        }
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
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (showPremiumOnly) "Premium Users" else "Free Tier Users",
                            style = MaterialTheme.typography.labelLarge,
                            color = OrbitOnSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = if (showPremiumOnly) "Showing ${state.users.count { it.isPremium }} premium"
                            else "Showing ${state.users.count { !it.isPremium }} free",
                            style = MaterialTheme.typography.labelSmall,
                            color = OrbitOnSurfaceVariant
                        )
                    }

                    if (filteredUsers.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                if (showPremiumOnly) "No premium users" else "No free tier users",
                                color = OrbitOnSurfaceVariant
                            )
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(filteredUsers) { user ->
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
