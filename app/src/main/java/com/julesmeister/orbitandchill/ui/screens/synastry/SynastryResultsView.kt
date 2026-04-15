package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.julesmeister.orbitandchill.viewmodel.RelationshipViewModel
import kotlinx.coroutines.delay
import java.time.format.DateTimeFormatter

/**
 * Main synastry results view with tab selector (Compatibility / Aspects / Composite / Matrix)
 */
@Composable
fun SynastryResultsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    compatibility: CompatibilityService.CompatibilityScore,
    compositeChart: CompositeChartService.CompositeChartData? = null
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

    // Tab selection state
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Aspect filter state - all aspects enabled by default
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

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
        TabSelector(
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { selectedTabIndex = it },
            hasCompositeChart = compositeChart != null
        )

        // Meeting info button (only for Compatibility and Composite tabs)
        if (selectedTabIndex != (if (compositeChart != null) 3 else 2)) {
            MeetingInfoButton(
                currentRelationship = currentRelationship,
                onClick = { showMeetingDialog = true }
            )
        }

        // Tab content
        val matrixIndex = if (compositeChart != null) 3 else 2
        when (selectedTabIndex) {
            0 -> {
                // Compatibility view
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
            }
            1 -> {
                // Aspects view
                SynastryAspectsView(
                    person1 = person1,
                    person2 = person2,
                    chart1 = chart1,
                    chart2 = chart2
                )
            }
            2 -> {
                // Composite chart view (if meeting exists) or Matrix (if no meeting)
                if (compositeChart != null) {
                    CompositeAspectsView(
                        person1 = person1,
                        person2 = person2,
                        compositeChart = compositeChart
                    )
                } else {
                    SynastryMatrixView(
                        person1 = person1,
                        person2 = person2
                    )
                }
            }
            3 -> {
                // Matrix comparison view (only if composite exists)
                SynastryMatrixView(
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

/**
 * Tab selector component - Compatibility / Aspects / Composite / Matrix
 */
@Composable
private fun TabSelector(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    hasCompositeChart: Boolean
) {
    // Determine the number of visible tabs
    val tabCount = if (hasCompositeChart) 4 else 3
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Compatibility tab (index 0)
        Surface(
            onClick = { onTabSelected(0) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                bottomStart = 16.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            ),
            color = if (selectedTabIndex == 0)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = if (selectedTabIndex == 0) 2.dp else 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Compatibility",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedTabIndex == 0) FontWeight.Bold else FontWeight.Medium,
                    color = if (selectedTabIndex == 0)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Aspects tab (index 1)
        Surface(
            onClick = { onTabSelected(1) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(
                topStart = 4.dp,
                bottomStart = 4.dp,
                topEnd = 4.dp,
                bottomEnd = 4.dp
            ),
            color = if (selectedTabIndex == 1)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = if (selectedTabIndex == 1) 2.dp else 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aspects",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedTabIndex == 1) FontWeight.Bold else FontWeight.Medium,
                    color = if (selectedTabIndex == 1)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Composite tab (index 2) - only show if meeting exists
        if (hasCompositeChart) {
            Surface(
                onClick = { onTabSelected(2) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = if (selectedTabIndex == 2)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = if (selectedTabIndex == 2) 2.dp else 0.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Composite",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (selectedTabIndex == 2) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTabIndex == 2)
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Matrix tab (index 3, or index 2 if no composite)
        val matrixIndex = if (hasCompositeChart) 3 else 2
        val isLastTab = true
        Surface(
            onClick = { onTabSelected(matrixIndex) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(
                topStart = 4.dp,
                bottomStart = 4.dp,
                topEnd = 16.dp,
                bottomEnd = 16.dp
            ),
            color = if (selectedTabIndex == matrixIndex)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = if (selectedTabIndex == matrixIndex) 2.dp else 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Matrix",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selectedTabIndex == matrixIndex) FontWeight.Bold else FontWeight.Medium,
                    color = if (selectedTabIndex == matrixIndex)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Meeting info button - shows when and where two people met
 */
@Composable
private fun MeetingInfoButton(
    currentRelationship: com.julesmeister.orbitandchill.data.Relationship?,
    onClick: () -> Unit
) {
    OutlinedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (currentRelationship?.meetingDateTime != null)
                    Icons.Default.DateRange
                else
                    Icons.Default.Add,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = if (currentRelationship?.meetingDateTime != null)
                        "Meeting Information"
                    else
                        "Add Meeting Info",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                if (currentRelationship?.meetingDateTime != null) {
                    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy 'at' h:mm a")
                    Text(
                        text = currentRelationship.meetingDateTime.format(formatter),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (!currentRelationship.meetingPlace.isNullOrBlank()) {
                        Text(
                            text = currentRelationship.meetingPlace,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Text(
                        text = "Record when and where you met for electional astrology insights",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
            )
        }
    }
}
