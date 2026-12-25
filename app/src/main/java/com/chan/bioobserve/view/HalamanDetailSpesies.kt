package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.SpesiesViewModel

@Composable
fun HalamanDetailSpesies(
    id: Int,
    onKembali: () -> Unit,
    onUbah: () -> Unit,
    onSelesaiHapus: () -> Unit,
    viewModel: SpesiesViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var konfirmasiHapus by remember { mutableStateOf(false) }
    SaatLanjut { viewModel.siapkan(id) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Detail Spesies", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        val s = state.detail
        if (s == null) {
            if (state.memuat) Memuat(Modifier.padding(padding)) else PesanKosong("Spesies tidak ditemukan.", Modifier.padding(padding))
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
                FotoUrl(s.fotoReferensi, modifier = Modifier.fillMaxWidth().height(220.dp))
                Spacer(Modifier.height(12.dp))
                Text(s.namaLokal, style = MaterialTheme.typography.headlineSmall)
                Text(s.namaIlmiah, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                BarisInfo("Kategori", s.namaKategori)
                BarisInfo("Famili", s.famili)
                BarisInfo("Status konservasi", s.statusKonservasi)
                BarisInfo("Observasi valid", s.jumlahObservasiValid.toString())
                BarisInfo("Deskripsi", s.deskripsi)
                if (state.adalahAdmin) {
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = onUbah, modifier = Modifier.weight(1f)) { Text("Ubah") }
                        OutlinedButton(onClick = { konfirmasiHapus = true }, modifier = Modifier.weight(1f)) { Text("Hapus") }
                    }
                }
            }
        }
    }

    if (konfirmasiHapus) {
        DialogKonfirmasi(
            judul = "Hapus spesies",
            pesan = "Spesies ini akan dihapus. Lanjutkan?",
            onYa = {
                konfirmasiHapus = false
                viewModel.hapus(id, onSelesaiHapus)
            },
            onBatal = { konfirmasiHapus = false }
        )
    }
}
