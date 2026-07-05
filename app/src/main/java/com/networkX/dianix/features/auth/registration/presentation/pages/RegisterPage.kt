package com.networkX.dianix.features.auth.registration.presentation.pages


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.networkX.dianix.core.components.InputField
import com.networkX.dianix.core.components.InputType
import com.networkX.dianix.features.auth.registration.presentation.viewmodels.RegistrationViewmodel
import com.networkX.dianix.features.auth.registration.utils.mappers.toMessage
import com.networkX.dianix.core.components.FloatingParticlesBackground

@Composable
fun RegisterPage(
    modifier: Modifier = Modifier,
    viewmodel: RegistrationViewmodel
) {
    val state = viewmodel.state.collectAsState().value

    // subtle breathing animation (futuristic UI life)
    val infiniteTransition = rememberInfiniteTransition(label = "bg")

    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Scaffold { innerPadding ->

        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // ─────────────────────────────
            // BACKGROUND ENERGY LAYER
            // ─────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = glowAlpha),
                                MaterialTheme.colorScheme.background
                            )
                        )
                    )
            )
//            NetworkConsoleOverlay(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(horizontal = 16.dp)
//            )

            FloatingParticlesBackground(
                modifier = Modifier.fillMaxSize()
            )

            // ─────────────────────────────
            // MAIN CONTENT
            // ─────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // ───── HEADER ─────
                Text(
                    text = "SYSTEM INITIALIZATION",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "Create access credentials to continue",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )

                Spacer(Modifier.height(28.dp))

                // ───── GLASS TERMINAL PANEL ─────
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .scale(1f),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                    ) {

                        InputField(
                            type = InputType.EMAIL,
                            onValueChange = viewmodel::onEmailChange,
                            placeholder = "user@network.io",
                            value = state.email.value,
                            label = "EMAIL NODE",
                            autoFocus = true,
                            modifier = Modifier,
                            errorMessages = state.email.errorCodes?.map { it.toMessage() }
                        )

                        Spacer(Modifier.height(16.dp))

                        InputField(
                            type = InputType.PASSWORD,
                            onValueChange = { newValue ->
                                viewmodel.onPasswordChange(newValue)
                                viewmodel.onConfirmPasswordChange(state.confirmPassword.value)
                            },
                            placeholder = "••••••••••",
                            value = state.password.value,
                            label = "SECURITY KEY",
                            autoFocus = false,
                            modifier = Modifier,
                            errorMessages = state.password.errorCodes?.map { it.toMessage() }
                        )

                        Spacer(Modifier.height(16.dp))

                        InputField(
                            type = InputType.PASSWORD,
                            onValueChange = viewmodel::onConfirmPasswordChange,
                            placeholder = "re-enter key",
                            value = state.confirmPassword.value,
                            label = "VERIFY KEY",
                            autoFocus = false,
                            modifier = Modifier,
                            errorMessages = state.confirmPassword.errorCodes?.map { it.toMessage() }
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                // ───── SYSTEM STATUS ─────
                AnimatedVisibility(visible = true) {
                    Text(
                        text = "● Secure channel ready • encryption active",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                    )
                }
            }
            Spacer(Modifier.height(16.dp))


        }
    }
}