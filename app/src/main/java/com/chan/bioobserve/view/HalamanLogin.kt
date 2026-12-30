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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.R
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.FormField
import com.chan.bioobserve.viewmodel.LoginViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

private val HijauBio = Color(0xFF123D2B)
private val KrimBio = Color(0xFFF5F5ED)

@Composable
fun HalamanLogin(
    onLoginSukses: (peran: String) -> Unit,
    onKeRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(
        containerColor = KrimBio,
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().height(218.dp).clip(RoundedCornerShape(26.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.bioobserve_splash_forest),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0x44051F16), Color(0xAA051F16)))))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(66.dp).clip(RoundedCornerShape(19.dp)).background(Color(0xFFB7F36B)), contentAlignment = Alignment.Center) {
                        Image(painterResource(R.drawable.ic_bioobserve_leaf), null, Modifier.size(48.dp))
                    }
                    Spacer(Modifier.height(10.dp))
                    Text("BioObserve", color = Color.White, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("Catat dan pantau keanekaragaman hayati", color = Color.White, style = MaterialTheme.typography.bodySmall)
                }
            }
            Spacer(Modifier.height(20.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Selamat datang kembali!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = HijauBio)
                    Text("Masuk untuk melanjutkan perjalanan mengamati alam bersama kami.", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF68736B))
                    Spacer(Modifier.height(2.dp))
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
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HijauBio)
                    ) {
                        if (state.memuat) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = Color.White)
                        else Text("Masuk", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Belum punya akun? ", color = Color(0xFF59645D), style = MaterialTheme.typography.bodyMedium)
                TextButton(onClick = onKeRegister, contentPadding = PaddingValues(horizontal = 2.dp)) {
                    Text("Daftar di sini", color = HijauBio, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
