package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.viewmodel.AuthViewModel

/**
 * Login dialog overlay with 6 individual digit inputs
 * Blurs the background content
 */
@Composable
fun LoginDialog(
    onAuthenticated: () -> Unit,
    content: @Composable () -> Unit,
    viewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(true) }

    // Auto-login if already authenticated
    LaunchedEffect(Unit) {
        if (viewModel.checkExistingSession(context)) {
            showDialog = false
            onAuthenticated()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Blurred background content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .blur(if (showDialog) 10.dp else 0.dp)
        ) {
            content()
        }

        // Login dialog overlay
        if (showDialog) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .padding(32.dp)
                        .widthIn(max = 400.dp),
                    shape = RoundedCornerShape(24.dp),
                    tonalElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Lock",
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Orbit & Chill",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Enter your 6-digit code",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Show loading indicator OR input boxes, never both
                        if (uiState.isLoading) {
                            // Loading state - show only progress indicator
                            Box(
                                modifier = Modifier.height(160.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator(
                                    modifier = Modifier.size(48.dp),
                                    strokeWidth = 4.dp,
                                    progressColor = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                )
                            }
                        } else {
                            // Normal state - show input boxes
                            SixDigitCodeInput(
                                code = uiState.code,
                                isError = uiState.isError,
                                onCodeChange = { newCode ->
                                    viewModel.updateCode(newCode)
                                    // Auto-verify when 6 digits entered
                                    if (newCode.length == 6) {
                                        viewModel.verifyCode(context) { success ->
                                            if (success) {
                                                showDialog = false
                                                onAuthenticated()
                                            }
                                        }
                                    }
                                }
                            )

                            if (uiState.isError) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Invalid code. Please try again.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Open Google Authenticator",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

/**
 * Custom 6-digit input component with individual boxes and paste button
 */
@Composable
private fun SixDigitCodeInput(
    code: String,
    isError: Boolean,
    onCodeChange: (String) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    val interactionSource = remember { MutableInteractionSource() }
    val clipboardManager = LocalClipboardManager.current
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Responsive sizing - smaller boxes on phones
    val boxWidth = if (isTablet) 48.dp else 40.dp
    val boxHeight = if (isTablet) 56.dp else 52.dp
    val boxSpacing = if (isTablet) 8.dp else 6.dp
    val fontSize = if (isTablet) 24.sp else 20.sp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Actual text field (visible but styled to look minimal)
        BasicTextField(
            value = code,
            onValueChange = { newValue ->
                // Allow deletion (shorter length) or only digits up to 6 chars
                if (newValue.length <= 6 && (newValue.isEmpty() || newValue.all { it.isDigit() })) {
                    onCodeChange(newValue)
                }
            },
            modifier = Modifier
                .width(1.dp)
                .height(1.dp)
                .focusRequester(focusRequester),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done
            ),
            singleLine = true,
            cursorBrush = SolidColor(Color.Transparent),
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.size(1.dp)) {
                    innerTextField()
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Paste button
        FilledTonalButton(
            onClick = {
                val clipboardText = clipboardManager.getText()?.text ?: ""
                // Extract only digits from clipboard
                val digitsOnly = clipboardText.filter { it.isDigit() }.take(6)
                if (digitsOnly.isNotEmpty()) {
                    onCodeChange(digitsOnly)
                }
            },
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Icon(
                imageVector = Icons.Default.ContentPaste,
                contentDescription = "Paste code",
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Paste Code")
        }

        // Visual representation with 6 boxes
        Row(
            horizontalArrangement = Arrangement.spacedBy(boxSpacing),
            modifier = Modifier
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) {
                    focusRequester.requestFocus()
                }
        ) {
            repeat(6) { index ->
                val digit = code.getOrNull(index)?.toString() ?: ""
                val isFilled = digit.isNotEmpty()
                val isCurrentIndex = code.length == index

                Surface(
                    modifier = Modifier
                        .width(boxWidth)
                        .height(boxHeight)
                        .border(
                            width = 2.dp,
                            color = when {
                                isError -> MaterialTheme.colorScheme.error
                                isCurrentIndex -> MaterialTheme.colorScheme.primary
                                isFilled -> MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                else -> MaterialTheme.colorScheme.outline
                            },
                            shape = RoundedCornerShape(12.dp)
                        ),
                    shape = RoundedCornerShape(12.dp),
                    color = if (isFilled) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = digit,
                            style = TextStyle(
                                fontSize = fontSize,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }

    // Auto-focus on first composition
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(300)
        focusRequester.requestFocus()
    }
}
