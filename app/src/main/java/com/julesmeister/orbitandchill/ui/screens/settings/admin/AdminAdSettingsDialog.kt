package com.julesmeister.orbitandchill.ui.screens.settings.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FeaturedVideo
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.AppConfigViewModel

@Composable
internal fun AdminDialogSectionLabel(text: String) {
    Text(
        text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = OrbitOnSurfaceVariant,
        letterSpacing = 0.8.sp
    )
}

@Composable
internal fun AdminAdSettingsDialog(
    onDismiss: () -> Unit,
    viewModel: AppConfigViewModel = viewModel()
) {
    val settings by viewModel.adSettings.collectAsState()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ad Settings") },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 480.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AdminDialogSectionLabel("Ad Types")
                OrbitListCard {
                    OrbitListRow(
                        icon = { Icon(Icons.Default.Web, contentDescription = null, tint = OrbitPrimary) },
                        label = "Banner Ads",
                        description = "Show bottom banner ads",
                        trailing = {
                            OrbitSwitch(
                                checked = settings.bannerEnabled,
                                onCheckedChange = { viewModel.updateBannerEnabled(it) }
                            )
                        },
                        onClick = { viewModel.updateBannerEnabled(!settings.bannerEnabled) }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = { Icon(Icons.AutoMirrored.Filled.FeaturedVideo, contentDescription = null, tint = OrbitPrimary) },
                        label = "Interstitial Ads",
                        description = "Show full-screen transition ads",
                        trailing = {
                            OrbitSwitch(
                                checked = settings.interstitialEnabled,
                                onCheckedChange = { viewModel.updateInterstitialEnabled(it) }
                            )
                        },
                        onClick = { viewModel.updateInterstitialEnabled(!settings.interstitialEnabled) }
                    )

                    OrbitListDivider()

                    OrbitListRow(
                        icon = { Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = OrbitPrimary) },
                        label = "Reward Ads",
                        description = "Ads that grant temporary premium",
                        trailing = {
                            OrbitSwitch(
                                checked = settings.rewardEnabled,
                                onCheckedChange = { viewModel.updateRewardEnabled(it) }
                            )
                        },
                        onClick = { viewModel.updateRewardEnabled(!settings.rewardEnabled) }
                    )
                }

                AdminDialogSectionLabel("Debug")
                OrbitListCard {
                    OrbitListRow(
                        icon = { Icon(Icons.Default.BugReport, contentDescription = null, tint = OrbitPrimary) },
                        label = "Test Mode",
                        description = "Use AdMob test units",
                        trailing = {
                            OrbitSwitch(
                                checked = settings.testMode,
                                onCheckedChange = { viewModel.updateTestMode(it) }
                            )
                        },
                        onClick = { viewModel.updateTestMode(!settings.testMode) }
                    )
                }

                AdminDialogSectionLabel("Frequency")
                Column(modifier = Modifier.padding(horizontal = 4.dp)) {
                    Text(
                        "Ad Frequency: ${settings.adFrequencyMinutes} min",
                        style = MaterialTheme.typography.labelMedium,
                        color = OrbitOnSurfaceVariant
                    )
                    Slider(
                        value = settings.adFrequencyMinutes.toFloat(),
                        onValueChange = { viewModel.updateAdFrequency(it.toInt()) },
                        valueRange = 5f..60f,
                        steps = 10,
                        colors = SliderDefaults.colors(
                            thumbColor = OrbitPrimary,
                            activeTrackColor = OrbitPrimary,
                            inactiveTrackColor = OrbitSelectorBg
                        )
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
