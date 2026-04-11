package com.julesmeister.orbitandchill.ui.screens.persons

import android.content.Intent
import android.provider.CalendarContract
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton

/**
 * Birthday alarm confirmation dialog with animated bubble style
 *
 * @param person The person to set birthday alarm for
 * @param onDismiss Callback when dialog is dismissed
 */
@Composable
fun BirthdayAlarmDialog(
    person: Person,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val primaryColor = MaterialTheme.colorScheme.primary

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = primaryColor,
        headerContent = { onClose, closeButtonTint ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = closeButtonTint,
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = "Set Birthday Alarm",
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
            color = MaterialTheme.colorScheme.primaryContainer,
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
                    text = "Birthday: ${person.birthDateTime.toLocalDate()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.ZodiacText.copy(alpha = 0.8f)
                )
            }
        }

        // Info message in bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFE8F5E9),
            delay = 200,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        ) {
            Text(
                text = "📅 This will create an all-day calendar reminder for the next upcoming birthday.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF2E7D32)
            )
        }

        // Buttons bubble
        AnimatedBubble(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primaryContainer,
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
                        // Open calendar to add birthday reminder
                        val birthday = person.birthDateTime.toLocalDate()
                        val currentYear = java.time.Year.now().value
                        val today = java.time.LocalDate.now()
                        val nextBirthday = if (birthday.withYear(currentYear).isAfter(today) || birthday.withYear(currentYear).isEqual(today)) {
                            birthday.withYear(currentYear)
                        } else {
                            birthday.withYear(currentYear + 1)
                        }

                        val startMillis = nextBirthday.atStartOfDay(java.time.ZoneId.systemDefault())
                            .toInstant().toEpochMilli()
                        val endMillis = startMillis + (24 * 60 * 60 * 1000)

                        val intent = Intent(Intent.ACTION_INSERT).apply {
                            data = CalendarContract.Events.CONTENT_URI
                            putExtra(CalendarContract.Events.TITLE, "🎂 ${person.name}'s Birthday")
                            putExtra(CalendarContract.Events.DESCRIPTION, "Birthday reminder for ${person.name}")
                            putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMillis)
                            putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endMillis)
                            putExtra(CalendarContract.Events.ALL_DAY, true)
                            putExtra(CalendarContract.Events.STATUS, CalendarContract.Events.STATUS_CONFIRMED)
                        }
                        context.startActivity(intent)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryColor
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Set Reminder")
                }
            }
        }
    }
}
