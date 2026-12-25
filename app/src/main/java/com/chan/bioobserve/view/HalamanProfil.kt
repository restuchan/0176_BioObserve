package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (state.memuat && state.profil == null) Memuat()
            val baru = state.fotoBaru
            if (baru != null) FotoBerkas(baru, Modifier.size(120.dp)) else FotoUrl(state.profil?.fotoProfil, Modifier.size(120.dp))
            OutlinedButton(onClick = { dialogFoto = true }) { Text("Ubah foto profil") }
            FormField(state.nama, viewModel::onNamaChange, "Nama", state.namaError)
            Text("Email: ${state.profil?.email ?: "-"}")
            Text("Peran: ${state.profil?.role ?: "-"}")
            Button(onClick = { viewModel.simpan() }, enabled = !state.menyimpan, modifier = Modifier.fillMaxWidth()) {
                if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Simpan perubahan")
            }
            OutlinedButton(onClick = { konfirmasiLogout = true }, modifier = Modifier.fillMaxWidth()) { Text("Logout") }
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
