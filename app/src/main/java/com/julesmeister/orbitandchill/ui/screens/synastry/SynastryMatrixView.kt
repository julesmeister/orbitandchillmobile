package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.MatrixCompatibilityService
import com.julesmeister.orbitandchill.ui.components.MatrixInterpretationList
import com.julesmeister.orbitandchill.ui.components.MatrixOfDestinyCanvas
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

/**
 * Synastry Matrix View - Side by side comparison of two people's Matrix of Destiny
 * Responsive layout that adapts to phone (stacked) and tablet (side-by-side) screens
 */
@Composable
fun SynastryMatrixView(
    person1: Person,
    person2: Person,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val screenHeightDp = configuration.screenHeightDp
    
    // Determine layout mode based on screen size
    val isTabletOrWide = screenWidthDp >= 600
    val isLandscape = screenWidthDp > screenHeightDp
    val useSideBySide = isTabletOrWide || (isLandscape && screenWidthDp >= 500)
    
    val coroutineScope = rememberCoroutineScope()
    
    var scrollToPosition by remember { mutableStateOf<String?>(null) }
    var selectedPerson by remember { mutableStateOf<Person?>(null) }
    
    val birthDate1 = person1.birthDateTime.toLocalDate()
    val birthDate2 = person2.birthDateTime.toLocalDate()
    
    val matrix1 = remember(birthDate1) {
        com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(birthDate1)
    }
    val matrix2 = remember(birthDate2) {
        com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(birthDate2)
    }
    
    val compatibility = remember(matrix1, matrix2) {
        MatrixCompatibilityService.calculateCompatibility(
            matrix1, matrix2, person1.name, person2.name
        )
    }
    
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OverallMatrixCompatibilityCard(
            score = compatibility.overallScore,
            description = compatibility.overallDescription,
            person1Name = person1.name,
            person2Name = person2.name
        )
        
        Text(
            text = "Matrix Side-by-Side",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        
        Text(
            text = "Compare the cosmic blueprints of ${person1.name} and ${person2.name}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        if (useSideBySide) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MatrixCard(
                    person = person1,
                    modifier = Modifier.weight(1f),
                    isCompact = screenWidthDp < 700,
                    onPositionClick = { position ->
                        if (selectedPerson == person1) {
                            selectedPerson = null
                            scrollToPosition = null
                        } else {
                            selectedPerson = person1
                            scrollToPosition = position
                        }
                    }
                )
                
                MatrixCard(
                    person = person2,
                    modifier = Modifier.weight(1f),
                    isCompact = screenWidthDp < 700,
                    onPositionClick = { position ->
                        if (selectedPerson == person2) {
                            selectedPerson = null
                            scrollToPosition = null
                        } else {
                            selectedPerson = person2
                            scrollToPosition = position
                        }
                    }
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MatrixCard(
                    person = person1,
                    modifier = Modifier.fillMaxWidth(),
                    isCompact = false,
                    onPositionClick = { position ->
                        if (selectedPerson == person1) {
                            selectedPerson = null
                            scrollToPosition = null
                        } else {
                            selectedPerson = person1
                            scrollToPosition = position
                        }
                    }
                )
                
                MatrixCard(
                    person = person2,
                    modifier = Modifier.fillMaxWidth(),
                    isCompact = false,
                    onPositionClick = { position ->
                        if (selectedPerson == person2) {
                            selectedPerson = null
                            scrollToPosition = null
                        } else {
                            selectedPerson = person2
                            scrollToPosition = position
                        }
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        selectedPerson?.let { person ->
            val birthDate = person.birthDateTime.toLocalDate()
            val matrix = remember(birthDate) {
                com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(birthDate)
            }
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "${person.name}'s Matrix Details",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    MatrixInterpretationList(
                        matrix = matrix,
                        birthDate = birthDate,
                        modifier = Modifier.fillMaxWidth(),
                        scrollToPosition = scrollToPosition,
                        onScrollComplete = { scrollToPosition = null },
                        showHeader = false,
                        cardPadding = false
                    )
                }
            }
        }
        
        CombinedInterpretationCard(
            interpretation = compatibility.combinedInterpretation,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        
        HigherPurposeCard(
            purpose = compatibility.higherPurpose
        )
        
        KarmaCompatibilityCard(
            karma = compatibility.karmaCompatibility
        )
        
        PositionCompatibilityCard(
            title = "Life Purpose Alignment",
            compatibility = compatibility.lifePurposeCompatibility
        )
        
        PositionCompatibilityCard(
            title = "Love Style Harmony",
            compatibility = compatibility.loveStyleCompatibility
        )
        
        PositionCompatibilityCard(
            title = "Money Energy Compatibility",
            compatibility = compatibility.moneyCompatibility
        )
        
        PositionCompatibilityCard(
            title = "Destiny Line Connection",
            compatibility = compatibility.destinyCompatibility
        )
        
        DangerZoneCard(
            dangers = compatibility.dangerZone
        )
        
        SharedAbundanceCard(
            abundance = compatibility.sharedAbundance
        )
        
        InsightsListCard(
            title = "Key Strengths",
            items = compatibility.keyStrengths,
            icon = Icons.Default.CheckCircle,
            iconColor = MaterialTheme.colorScheme.tertiary
        )
        
        InsightsListCard(
            title = "Growth Opportunities",
            items = compatibility.potentialChallenges,
            icon = Icons.Default.Warning,
            iconColor = MaterialTheme.colorScheme.error
        )
        
        InsightsListCard(
            title = "Areas for Development",
            items = compatibility.growthAreas,
            icon = Icons.Default.TrendingUp,
            iconColor = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

/**
 * Individual matrix card for one person
 */
@Composable
private fun MatrixCard(
    person: Person,
    modifier: Modifier = Modifier,
    isCompact: Boolean,
    onPositionClick: (String) -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = if (isCompact) 4.dp else 8.dp,
                vertical = 8.dp
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = person.name,
                style = if (isCompact) 
                    MaterialTheme.typography.titleSmall 
                else 
                    MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1
            )
            
            Text(
                text = person.birthDateTime.toLocalDate().format(DateTimeFormatter.ofPattern("MMMM dd yyyy")),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            MatrixOfDestinyCanvas(
                birthDate = person.birthDateTime.toLocalDate(),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                onPositionClick = onPositionClick
            )
        }
    }
}
