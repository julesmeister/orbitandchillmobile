package com.julesmeister.orbitandchill.ui.screens

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg
import com.julesmeister.orbitandchill.ui.components.OrbitTopAppBar
import com.julesmeister.orbitandchill.ui.components.rememberHideableAppBarState
import com.julesmeister.orbitandchill.ui.screens.time.ElectionalWidget
import com.julesmeister.orbitandchill.ui.screens.time.PlanetaryHoursWidget
import com.julesmeister.orbitandchill.viewmodel.ElectionalViewModel
import com.julesmeister.orbitandchill.viewmodel.PlanetaryHoursViewModel

/**
 * Time Screen — dashboard with Planetary Hours and Electional widgets.
 */
@Composable
fun TimeScreen(
    onNavigateToPlanetaryHours: () -> Unit,
    onNavigateToElectional: () -> Unit,
) {
    val context = LocalContext.current

    val hoursViewModel: PlanetaryHoursViewModel = viewModel()

    val electionalViewModel: ElectionalViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ElectionalViewModel(context.applicationContext as Application) as T
            }
        }
    )

    val hoursState by hoursViewModel.uiState.collectAsState()
    val persons by electionalViewModel.persons.collectAsState()

    val appBarState = rememberHideableAppBarState()

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        topBar = {
            OrbitTopAppBar(title = "Time", subtitle = "Planetary Hours & Electional", hideableState = appBarState)
        },
        bottomBar = { BannerAdView() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(OrbitSurfaceBg)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            PlanetaryHoursWidget(
                hoursData = hoursState.planetaryHoursData,
                isLoading = hoursState.isLoading,
                onViewMore = onNavigateToPlanetaryHours
            )

            ElectionalWidget(
                personsCount = persons.size,
                onGoToElectional = onNavigateToElectional
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
