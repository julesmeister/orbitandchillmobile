package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant

@Composable
fun PrivacyPolicyDialog(
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.8f),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(OrbitPrimary.copy(alpha = 0.1f))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = OrbitPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Privacy Policy",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = OrbitOnSurface
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = OrbitOnSurfaceVariant)
                    }
                }

                // Content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    PrivacyPolicyText()
                }
            }
        }
    }
}

@Composable
private fun PrivacyPolicyText() {
    val titleStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = OrbitPrimary)
    val bodyStyle = MaterialTheme.typography.bodyMedium.copy(color = OrbitOnSurfaceVariant)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Effective Date: May 13, 2026", style = bodyStyle.copy(fontWeight = FontWeight.Bold))
        
        Text("1. Information We Collect", style = titleStyle)
        Text("Birth Data: To generate astrological charts, we require you to enter a name, birth date, birth time, and birth location.", style = bodyStyle)
        Text("CRITICAL PRIVACY NOTE: All birth and profile data is stored locally on your device. We do not transmit this data to our servers, and we do not have access to it.", style = bodyStyle.copy(fontWeight = FontWeight.Bold))

        Text("2. Third-Party Services", style = titleStyle)
        Text("We use Google AdMob for advertisements and Google Play Billing for subscriptions. These services collect device identifiers and transaction data according to their own policies.", style = bodyStyle)

        Text("3. Data Storage and Security", style = titleStyle)
        Text("Your data is stored in a local database on your device and is deleted if you uninstall the App.", style = bodyStyle)

        Text("4. Your Rights", style = titleStyle)
        Text("You have full control over your data and can delete profiles anytime within the App. You can opt-out of personalized ads in your Android settings.", style = bodyStyle)

        Text("5. Children's Privacy", style = titleStyle)
        Text("The App is not intended for children under 13. We do not knowingly collect personal information from children.", style = bodyStyle)

        Text("6. Contact Us", style = titleStyle)
        Text("For questions, contact: privacy@orbitandchill.example.com", style = bodyStyle)
        
        Spacer(modifier = Modifier.height(16.dp))
        Text("Note: This is a summary. For the full legal version, please visit our website.", style = bodyStyle.copy(fontSize = 12.sp))
    }
}
