package com.chan.bioobserve.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.ui.components.FormField
import com.chan.bioobserve.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Masuk ke BioObserve", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        FormField(
            value = state.email, onValueChange = viewModel::onEmailChange,
            label = "Email", error = state.emailError, keyboardType = KeyboardType.Email
        )
        FormField(
            value = state.password, onValueChange = viewModel::onPasswordChange,
            label = "Password", error = state.passwordError,
            keyboardType = KeyboardType.Password, isPassword = true
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.submit(onLoginSuccess) }, modifier = Modifier.fillMaxWidth()) {
            Text("Login")
        }
        TextButton(onClick = onGoToRegister) { Text("Belum punya akun? Daftar") }
    }
}
