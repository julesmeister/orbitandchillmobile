package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.screens.moon.CompactMoonPhaseBar
import com.julesmeister.orbitandchill.ui.screens.moon.MoonCalendarView
import com.julesmeister.orbitandchill.ui.screens.moon.MoonTransitsContent
import com.julesmeister.orbitandchill.ui.screens.moon.MoonCorrespondencesContent
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarAction
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarTitle
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarZone
import com.julesmeister.orbitandchill.ui.components.OrbitSegmentedSelector
import com.julesmeister.orbitandchill.ui.components.rememberCollapsibleAppBarState
import com.julesmeister.orbitandchill.viewmodel.MoonTransitUiState
import com.julesmeister.orbitandchill.viewmodel.MoonTransitViewModel

/**
 * Main Moon Screen with collapsible app bar containing moon phase + tab selector
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoonScreen(viewModel: MoonTransitViewModel = viewModel()) {
    val tabOptions = remember { listOf("Transits", "Correspondences") }
    var selectedTab by remember { mutableStateOf("Transits") }
    var isCalendarView by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsState()
    val appBarState = rememberCollapsibleAppBarState()

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitAppBarZone(
                collapsibleState = appBarState,
                pinnedContent = {
                    TopAppBar(
                        title = { OrbitAppBarTitle(title = "Moon Magic", subtitle = "Transits & Correspondences") },
                        actions = {
                            if (selectedTab == "Transits") {
                                OrbitAppBarAction(
                                    icon = if (isCalendarView) Icons.AutoMirrored.Filled.FormatListBulleted
                                    else Icons.Default.CalendarMonth,
                                    contentDescription = if (isCalendarView) "List view" else "Calendar view",
                                    onClick = { isCalendarView = !isCalendarView }
                                )
                            }
                            OrbitAppBarAction(
                                icon = Icons.Default.Refresh,
                                contentDescription = "Refresh",
                                onClick = { viewModel.refresh() }
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                        windowInsets = WindowInsets(0),
                    )
                },
                collapsibleContent = {
                    // Moon phase card + segmented selector collapse on scroll
                    if (uiState is MoonTransitUiState.Success) {
                        val successState = uiState as MoonTransitUiState.Success
                        CompactMoonPhaseBar(
                            phase = successState.currentPhase,
                            sign = successState.currentSign
                        )
                    }

                    // Tab selector (white chips on indigo, matching lotel filter tabs)
                    OrbitSegmentedSelector(
                        options = tabOptions,
                        selected = selectedTab,
                        onSelect = { selectedTab = it },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                        accentColor = Color(0xFF6366F1),
                    )
                },
            )
        },
        bottomBar = {
            BannerAdView()
        }
    ) { paddingValues ->
        when (uiState) {
            is MoonTransitUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator()
                        Text(
                            text = "Loading moon transits...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            is MoonTransitUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = (uiState as MoonTransitUiState.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            is MoonTransitUiState.Success -> {
                val successState = uiState as MoonTransitUiState.Success
                when (selectedTab) {
                    "Transits" -> {
                        if (isCalendarView) {
                            MoonCalendarView(
                                calendar = successState.calendar,
                                modifier = Modifier.padding(paddingValues)
                            )
                        } else {
                            MoonTransitsContent(
                                transits = successState.transits,
                                calendar = successState.calendar,
                                modifier = Modifier.padding(paddingValues)
                            )
                        }
                    }
                    "Correspondences" -> MoonCorrespondencesContent(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}
