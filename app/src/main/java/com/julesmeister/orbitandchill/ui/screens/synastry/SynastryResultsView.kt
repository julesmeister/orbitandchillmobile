package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CompatibilityService
import com.julesmeister.orbitandchill.service.CompositeChartService
import com.julesmeister.orbitandchill.ui.dialogs.MeetingInfoDialog
import com.julesmeister.orbitandchill.util.UserPreferences
import com.julesmeister.orbitandchill.viewmodel.RelationshipViewModel
import com.julesmeister.orbitandchill.ui.components.vedic.VedicKutaContent
import kotlinx.coroutines.delay
import java.time.format.DateTimeFormatter

/**
 * Main synastry results view with tab selector (Compatibility / Aspects / Composite / Bazi)
 */
@Composable
fun SynastryResultsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    compatibility: CompatibilityService.CompatibilityScore,
    compositeChart: CompositeChartService.CompositeChartData? = null,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    // Relationship ViewModel
    val relationshipViewModel: RelationshipViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return RelationshipViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val currentRelationship by relationshipViewModel.currentRelationship.collectAsState()
    var showMeetingDialog by remember { mutableStateOf(false) }

    // Load relationship data
    LaunchedEffect(person1, person2) {
        relationshipViewModel.loadRelationship(person1.id, person2.id)
    }

    // Tab selection state (persisted)
    var selectedTabIndex by remember {
        mutableIntStateOf(UserPreferences.getSynastryResultsTabIndex(context))
    }
    var showVedicMatch by remember {
        mutableStateOf(UserPreferences.getSynastryResultsShowVedic(context))
    }

    // Aspect filter state - all aspects enabled by default (persisted)
    var selectedAspects by remember {
        mutableStateOf(UserPreferences.getSynastryResultsSelectedAspects(context))
    }

    // Persist filter state
    LaunchedEffect(selectedTabIndex) {
        UserPreferences.saveSynastryResultsTabIndex(context, selectedTabIndex)
    }
    LaunchedEffect(showVedicMatch) {
        UserPreferences.saveSynastryResultsShowVedic(context, showVedicMatch)
    }
    LaunchedEffect(selectedAspects) {
        UserPreferences.saveSynastryResultsSelectedAspects(context, selectedAspects)
    }

    // Progressive loading state - sections appear one by one
    var showChart by remember { mutableStateOf(false) }
    var showOverallScore by remember { mutableStateOf(false) }
    var showVenus by remember { mutableStateOf(false) }
    var showMoon by remember { mutableStateOf(false) }
    var showJuno by remember { mutableStateOf(false) }
    var showAscDesc by remember { mutableStateOf(false) }
    var showFifthHouse by remember { mutableStateOf(false) }
    var showBusiness by remember { mutableStateOf(false) }
    var showTrust by remember { mutableStateOf(false) }
    var showRedFlags by remember { mutableStateOf(false) }

    // Trigger progressive loading with longer delays for smoother appearance
    LaunchedEffect(Unit) {
        showChart = true
        delay(400)
        showOverallScore = true
        delay(350)
        showVenus = true
        delay(350)
        showMoon = true
        delay(350)
        showJuno = true
        delay(350)
        showAscDesc = true
        delay(350)
        showFifthHouse = true
        delay(350)
        showBusiness = true
        delay(350)
        showTrust = true
        delay(350)
        showRedFlags = true
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Tab selector - split-button style like Chart tab
        SynastryTabSelector(
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { selectedTabIndex = it },
            hasCompositeChart = compositeChart != null
        )

        // Meeting info button (only for Compatibility and Composite tabs)
        if (selectedTabIndex != (if (compositeChart != null) 3 else 2)) {
            MeetingInfoCard(
                currentRelationship = currentRelationship,
                onClick = { showMeetingDialog = true }
            )
        }

        // Tab content
        val matrixIndex = if (compositeChart != null) 3 else 2
        when (selectedTabIndex) {
            0 -> {
                if (showVedicMatch) {
                    VedicKutaContent(
                        person1 = person1, person2 = person2,
                        onToggleVedic = { showVedicMatch = false }
                    )
                } else {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        CompatibilityView(
                            person1 = person1,
                            person2 = person2,
                            chart1 = chart1,
                            chart2 = chart2,
                            compatibility = compatibility,
                            selectedAspects = selectedAspects,
                            onAspectsChanged = { selectedAspects = it },
                            showChart = showChart,
                            showOverallScore = showOverallScore,
                            showVenus = showVenus,
                            showMoon = showMoon,
                            showJuno = showJuno,
                            showAscDesc = showAscDesc,
                            showFifthHouse = showFifthHouse,
                            showBusiness = showBusiness,
                            showTrust = showTrust,
                            showRedFlags = showRedFlags
                        )
                        FilterChip(
                            selected = false,
                            onClick = { showVedicMatch = true },
                            label = { Text("Tropical", style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = Color.Transparent,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            ),
                            border = FilterChipDefaults.filterChipBorder(false, false),
                            modifier = Modifier.align(Alignment.TopEnd).padding(top = 14.dp, end = 14.dp)
                        )
                    }
                }
            }
            1 -> {
                // Aspects view
                SynastryAspectsView(
                    person1 = person1,
                    person2 = person2,
                    chart1 = chart1,
                    chart2 = chart2,
                    snackbarHostState = snackbarHostState
                )
            }
            2 -> {
                // Composite chart view (if meeting exists) or Bazi (if no meeting)
                if (compositeChart != null) {
                    CompositeAspectsView(
                        person1 = person1,
                        person2 = person2,
                        compositeChart = compositeChart
                    )
                } else {
                    SynastryBaziView(
                        person1 = person1,
                        person2 = person2
                    )
                }
            }
            3 -> {
                // Bazi comparison view (only if composite exists)
                SynastryBaziView(
                    person1 = person1,
                    person2 = person2
                )
            }
        }
    }

    // Meeting Info Dialog
    if (showMeetingDialog) {
        MeetingInfoDialog(
            person1Name = person1.name,
            person2Name = person2.name,
            existingRelationship = currentRelationship,
            onDismiss = { showMeetingDialog = false },
            onSave = { meetingDateTime, meetingPlace, latitude, longitude, timezone ->
                relationshipViewModel.saveRelationship(
                    person1Id = person1.id,
                    person2Id = person2.id,
                    meetingDateTime = meetingDateTime,
                    meetingPlace = meetingPlace,
                    meetingLatitude = latitude,
                    meetingLongitude = longitude,
                    meetingTimezone = timezone
                )
                showMeetingDialog = false
            }
        )
    }
}

