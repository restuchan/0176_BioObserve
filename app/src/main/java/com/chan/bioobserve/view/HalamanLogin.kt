package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.FormField
import com.chan.bioobserve.viewmodel.LoginViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

@Composable
fun HalamanLogin(
    onLoginSukses: (peran: String) -> Unit,
    onKeRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(24.dp),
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
            Button(
                onClick = { viewModel.login(onLoginSukses) },
                enabled = !state.memuat,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Login")
            }
            TextButton(onClick = onKeRegister) { Text("Belum punya akun? Daftar") }
        }
    }
}
