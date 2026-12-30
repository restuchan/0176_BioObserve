package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.FormField
import com.chan.bioobserve.view.komponen.HeaderGradien
import com.chan.bioobserve.view.komponen.KartuBagian
import com.chan.bioobserve.view.komponen.LogoBio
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
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            HeaderGradien {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    LogoBio()
                    Spacer(Modifier.height(12.dp))
                    Text("BioObserve", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Catat dan pantau keanekaragaman hayati", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                }
            }
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                KartuBagian(judul = "Masuk ke akun Anda") {
                    FormField(
                        value = state.email, onValueChange = viewModel::onEmailChange,
                        label = "Email", error = state.emailError, keyboardType = KeyboardType.Email, ikon = Icons.Default.Email
                    )
                    FormField(
                        value = state.password, onValueChange = viewModel::onPasswordChange,
                        label = "Password", error = state.passwordError,
                        keyboardType = KeyboardType.Password, isPassword = true, ikon = Icons.Default.Lock
                    )
                    Button(
                        onClick = { viewModel.login(onLoginSukses) },
                        enabled = !state.memuat,
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Login")
                    }
                }
                TextButton(onClick = onKeRegister) { Text("Belum punya akun? Daftar") }
            }
        }
    }
}
