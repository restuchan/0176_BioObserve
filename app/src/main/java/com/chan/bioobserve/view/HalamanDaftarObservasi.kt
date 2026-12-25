package com.chan.bioobserve.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.tampilTanggal
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.DaftarObservasiViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/**
 * Daftar observasi. Observer melihat miliknya, Admin melihat semua.
 * Mode [antrian] menampilkan observasi berstatus menunggu (terlama dahulu) untuk validasi Admin.
 */
@Composable
fun HalamanDaftarObservasi(
    antrian: Boolean,
    adalahAdmin: Boolean,
    onDetail: (Int) -> Unit,
    onTambah: () -> Unit,
    onKembali: (() -> Unit)? = null,
    viewModel: DaftarObservasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.atur(antrian) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    val judul = when {
        antrian -> "Antrian Validasi"
        adalahAdmin -> "Semua Observasi"
        else -> "Observasi Saya"
    }

    Scaffold(
        topBar = { BilahAtas(judul, onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            if (!adalahAdmin && !antrian) {
                FloatingActionButton(onClick = onTambah) { Icon(Icons.Default.Add, contentDescription = "Tambah observasi") }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, placeholder = "Cari spesies, lokasi, atau catatan")
            if (!antrian) {
                PilihanDropdown(
                    label = "Status",
                    pilihan = listOf("" to "Semua", "menunggu" to "Menunggu", "valid" to "Valid", "ditolak" to "Ditolak"),
                    nilaiTerpilih = state.status ?: "",
                    onPilih = { viewModel.pilihStatus(it.ifBlank { null }) },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            } else {
                Text("${state.total} observasi menunggu validasi", modifier = Modifier.padding(vertical = 8.dp))
            }
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong(if (antrian) "Tidak ada observasi yang menunggu validasi." else "Belum ada observasi.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.daftar, key = { it.id }) { o ->
                        Card(modifier = Modifier.fillMaxWidth().clickable { onDetail(o.id) }) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                FotoUrl(o.fotoUtama, modifier = Modifier.size(72.dp))
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(o.namaLokal, style = MaterialTheme.typography.titleMedium)
                                    Text("${o.namaLokasi} - ${tampilTanggal(o.tanggal)}", style = MaterialTheme.typography.bodySmall)
                                    Text("${o.jumlahIndividu} individu", style = MaterialTheme.typography.bodySmall)
                                    if (adalahAdmin) Text("Oleh ${o.namaPengamat}", style = MaterialTheme.typography.bodySmall)
                                }
                                LencanaStatus(o.statusValidasi)
                            }
                        }
                    }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }
}
