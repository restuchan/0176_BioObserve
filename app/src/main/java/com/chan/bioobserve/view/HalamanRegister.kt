package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            HeaderGradien {
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    LogoBio(ukuran = 56.dp)
                    Spacer(Modifier.height(8.dp))
                    Text("Buat Akun Baru", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Bergabung sebagai pengamat keanekaragaman hayati", style = MaterialTheme.typography.bodySmall, color = Color.White)
                }
            }
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                KartuBagian(judul = "Data akun") {
                    FormField(state.name, viewModel::onNameChange, "Nama", state.nameError, ikon = Icons.Default.Person)
                    FormField(state.email, viewModel::onEmailChange, "Email", state.emailError, keyboardType = KeyboardType.Email, ikon = Icons.Default.Email)
                    FormField(
                        state.password, viewModel::onPasswordChange, "Password", state.passwordError,
                        keyboardType = KeyboardType.Password, isPassword = true, ikon = Icons.Default.Lock
                    )
                    FormField(
                        state.confirmPassword, viewModel::onConfirmChange, "Konfirmasi Password", state.confirmError,
                        keyboardType = KeyboardType.Password, isPassword = true, ikon = Icons.Default.Lock
                    )
                    Button(
                        onClick = { viewModel.daftar(onBerhasil) },
                        enabled = !state.memuat,
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Daftar")
                    }
                }
                TextButton(onClick = onKembali) { Text("Sudah punya akun? Login") }
            }
        }
    }
}
