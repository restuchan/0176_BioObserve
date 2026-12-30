package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.DAFTAR_STATUS_KONSERVASI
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
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FotoUrl(s.fotoReferensi, modifier = Modifier.fillMaxWidth().height(240.dp))
                KartuBagian {
                    Text(s.namaLokal, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        s.namaIlmiah,
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                        LabelKecil(s.namaKategori, MaterialTheme.colorScheme.secondaryContainer, warnaTeks = MaterialTheme.colorScheme.onSecondaryContainer)
                        LencanaKonservasi(s.statusKonservasi)
                    }
                }
                KartuBagian(judul = "Klasifikasi") {
                    BarisInfo("Kategori", s.namaKategori)
                    BarisInfo("Famili", s.famili)
                    BarisInfo("Status konservasi", DAFTAR_STATUS_KONSERVASI.firstOrNull { it.first == s.statusKonservasi }?.second ?: s.statusKonservasi)
                    BarisInfo("Observasi valid", s.jumlahObservasiValid.toString())
                }
                KartuBagian(judul = "Deskripsi") {
                    Text(if (s.deskripsi.isNullOrBlank()) "Belum ada deskripsi." else s.deskripsi, style = MaterialTheme.typography.bodyMedium)
                }
                if (state.adalahAdmin) {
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
