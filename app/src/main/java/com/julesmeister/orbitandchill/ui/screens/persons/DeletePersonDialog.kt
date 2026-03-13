package com.julesmeister.orbitandchill.ui.screens.persons

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton

/**
 * Delete confirmation dialog with animated bubble style
 *
 * @param person The person to delete
 * @param onDismiss Callback when dialog is dismissed
 * @param onConfirmDelete Callback when delete is confirmed
 */
@Composable
fun DeletePersonDialog(
    person: Person,
    onDismiss: () -> Unit,
    onConfirmDelete: (Person) -> Unit
) {
    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = MaterialTheme.colorScheme.error,
        headerContent = { onClose, closeButtonTint ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = closeButtonTint,
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = "Delete Person?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = closeButtonTint
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        }
    ) { visible ->
        // Person info in bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFFEBEE),
            delay = 100,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = person.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText
                )
                Text(
                    text = person.birthPlace,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.ZodiacText.copy(alpha = 0.8f)
                )
                Text(
                    text = "${person.birthDateTime.toLocalDate()} at ${person.birthDateTime.toLocalTime()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.ZodiacText.copy(alpha = 0.7f)
                )
            }
        }

        // Warning message in bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFFF3E0),
            delay = 200,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Text(
                text = "⚠️ This action cannot be undone. All data for this person will be permanently deleted.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE65100)
            )
        }

        // Buttons bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.errorContainer,
            delay = 300,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
                Button(
                    onClick = {
                        onConfirmDelete(person)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Delete")
                }
            }
        }
    }
}
