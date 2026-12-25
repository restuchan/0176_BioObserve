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
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.RegisterViewModel

@Composable
fun HalamanRegister(
    onBerhasil: () -> Unit,
    onKembali: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)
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
            Text("Daftar Akun", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(24.dp))
            FormField(state.name, viewModel::onNameChange, "Nama", state.nameError)
            FormField(state.email, viewModel::onEmailChange, "Email", state.emailError, keyboardType = KeyboardType.Email)
            FormField(
                state.password, viewModel::onPasswordChange, "Password", state.passwordError,
                keyboardType = KeyboardType.Password, isPassword = true
            )
            FormField(
                state.confirmPassword, viewModel::onConfirmChange, "Konfirmasi Password", state.confirmError,
                keyboardType = KeyboardType.Password, isPassword = true
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { viewModel.daftar(onBerhasil) },
                enabled = !state.memuat,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Daftar")
            }
            TextButton(onClick = onKembali) { Text("Sudah punya akun? Login") }
        }
    }
}
