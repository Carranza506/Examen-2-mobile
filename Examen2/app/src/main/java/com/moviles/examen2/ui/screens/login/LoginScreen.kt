package com.moviles.examen2.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.moviles.examen2.ui.components.AppButton
import com.moviles.examen2.ui.components.AppTextField
import com.moviles.examen2.ui.theme.AppAccent
import com.moviles.examen2.ui.theme.AppPrimary
import com.moviles.examen2.ui.theme.AppSecondaryText

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) onLoginSuccess()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "PaniniSupport",
            style = MaterialTheme.typography.headlineLarge,
            color = AppPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "FIFA World Cup 2026 · Album Operations",
            style = MaterialTheme.typography.bodyMedium,
            color = AppSecondaryText,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(48.dp))
        AppTextField(
            value = uiState.email,
            onValueChange = viewModel::onEmailChange,
            label = "Email",
            placeholder = "agent@panini.com"
        )
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(
            value = uiState.password,
            onValueChange = viewModel::onPasswordChange,
            label = "Password",
            isPassword = true
        )
        if (uiState.errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = uiState.errorMessage!!,
                style = MaterialTheme.typography.bodyMedium,
                color = AppAccent
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(
            text = if (uiState.isLoading) "Signing in…" else "Sign In",
            onClick = viewModel::onLoginClick,
            enabled = !uiState.isLoading
        )
        if (uiState.isLoading) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator(color = AppPrimary)
        }
    }
}
