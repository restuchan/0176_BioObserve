package com.chan.bioobserve.view

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.ProfilViewModel

/** Profil pengguna: ubah nama dan foto profil, serta logout. */
@Composable
fun HalamanProfil(
    onLogout: () -> Unit,
    viewModel: ProfilViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var dialogFoto by remember { mutableStateOf(false) }
    var konfirmasiLogout by remember { mutableStateOf(false) }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    PemilihFotoDialog(tampil = dialogFoto, onTutup = { dialogFoto = false }, onFoto = viewModel::pilihFoto)

    Scaffold(topBar = { BilahAtas("Profil") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            HeaderGradien {
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    val avatar = Modifier.size(110.dp).clip(CircleShape).border(3.dp, Color.White, CircleShape)
                    val baru = state.fotoBaru
                    if (baru != null) FotoBerkas(baru, avatar)
                    else FotoUrl(state.profil?.fotoProfil, avatar)
                    Spacer(Modifier.height(10.dp))
                    Text(state.profil?.nama ?: "", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(state.profil?.email ?: "", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    LabelKecil(
                        if (state.profil?.role == "admin") "Admin" else "Observer",
                        Color.White.copy(alpha = 0.25f)
                    )
                }
            }
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (state.memuat && state.profil == null) Memuat()
                KartuBagian(judul = "Ubah profil") {
                    FormField(state.nama, viewModel::onNamaChange, "Nama", state.namaError, ikon = Icons.Default.Person)
                    OutlinedButton(onClick = { dialogFoto = true }, modifier = Modifier.fillMaxWidth()) { Text("Ubah foto profil") }
                    Button(
                        onClick = { viewModel.simpan() },
                        enabled = !state.menyimpan,
                        modifier = Modifier.fillMaxWidth().height(50.dp)
                    ) {
                        if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Simpan perubahan")
                    }
                }
                OutlinedButton(onClick = { konfirmasiLogout = true }, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text("Logout") }
            }
        }
    }

    if (konfirmasiLogout) {
        DialogKonfirmasi(
            judul = "Logout",
            pesan = "Anda akan keluar dari akun ini.",
            onYa = {
                konfirmasiLogout = false
                viewModel.logout(onLogout)
            },
            onBatal = { konfirmasiLogout = false },
            teksYa = "Logout"
        )
    }
}
