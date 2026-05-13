package com.julesmeister.orbitandchill.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.service.monetization.SubscriptionManager
import com.julesmeister.orbitandchill.ui.components.OrbitPrimary
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant

import com.julesmeister.orbitandchill.ui.components.OrbitFormDialog
import com.julesmeister.orbitandchill.ui.components.OrbitFormDialogBg

@Composable
fun SubscriptionDialog(
    onDismiss: () -> Unit,
    onSubscribeClick: () -> Unit
) {
    val context = LocalContext.current
    val subscriptionManager = remember { SubscriptionManager(context) }
    val price = subscriptionManager.getFormattedPrice()

    OrbitFormDialog(
        title = "Orbit Premium",
        onDismiss = onDismiss,
        onConfirm = onSubscribeClick,
        confirmLabel = "Subscribe Now",
        dismissLabel = "Maybe later",
        icon = Icons.Default.Star
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Unlock all features and remove ads",
                textAlign = TextAlign.Center,
                color = OrbitOnSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Benefits
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BenefitRow("Ad-free experience")
                BenefitRow("Advanced Qimen analysis")
                BenefitRow("Career & Wealth forecasts")
                BenefitRow("Unlimited PDF exports")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Price
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = price,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = OrbitPrimary
                )
                Text(
                    text = "per month",
                    fontSize = 14.sp,
                    color = OrbitOnSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun BenefitRow(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = OrbitPrimary,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = text,
            fontSize = 15.sp,
            color = OrbitOnSurface
        )
    }
}
