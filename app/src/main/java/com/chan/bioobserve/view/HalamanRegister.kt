package com.chan.bioobserve.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.R
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.FormField
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.RegisterViewModel

private val HijauRegister = Color(0xFF123D2B)
private val KrimRegister = Color(0xFFF5F5ED)

@Composable
fun HalamanRegister(
    onBerhasil: () -> Unit,
    onKembali: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(containerColor = KrimRegister, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(onClick = onKembali, shape = RoundedCornerShape(50), color = Color.White, shadowElevation = 1.dp) {
                    Text("‹", modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp), color = HijauRegister, style = MaterialTheme.typography.headlineMedium)
                }
                Spacer(Modifier.width(12.dp))
                Image(painterResource(R.drawable.ic_bioobserve_leaf), contentDescription = "Logo BioObserve", modifier = Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(Color(0xFFB7F36B)).padding(5.dp))
                Spacer(Modifier.width(9.dp))
                Text("BioObserve", color = HijauRegister, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
                    Text("Daftar akun", style = MaterialTheme.typography.headlineSmall, color = HijauRegister, fontWeight = FontWeight.Bold)
                    Text("Bergabunglah dengan komunitas pengamat alam di BioObserve.", color = Color(0xFF68736B), style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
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
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HijauRegister)
                    ) {
                        if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = Color.White)
                        else Text("Buat akun", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Sudah punya akun? ", color = Color(0xFF59645D), style = MaterialTheme.typography.bodyMedium)
                TextButton(onClick = onKembali, contentPadding = PaddingValues(horizontal = 2.dp)) {
                    Text("Masuk", color = HijauRegister, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
