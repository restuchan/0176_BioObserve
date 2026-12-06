package com.chan.bioobserve.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.chan.bioobserve.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    onRegistered: () -> Unit,
    onBack: () -> Unit,
    viewModel: RegisterViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Daftar Akun", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        FormField(state.name, viewModel::onNameChange, "Nama", state.nameError)
        FormField(state.email, viewModel::onEmailChange, "Email", state.emailError, keyboardType = KeyboardType.Email)
        FormField(state.password, viewModel::onPasswordChange, "Password", state.passwordError,
            keyboardType = KeyboardType.Password, isPassword = true)
        FormField(state.confirmPassword, viewModel::onConfirmChange, "Konfirmasi Password", state.confirmError,
            keyboardType = KeyboardType.Password, isPassword = true)
        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.submit(onRegistered) }, modifier = Modifier.fillMaxWidth()) {
            Text("Daftar")
        }
        TextButton(onClick = onBack) { Text("Sudah punya akun? Login") }
    }
}
