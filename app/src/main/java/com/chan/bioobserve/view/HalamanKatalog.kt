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
import com.chan.bioobserve.util.DAFTAR_STATUS_KONSERVASI
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.KatalogViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Katalog spesies: pencarian, filter kategori dan status konservasi. Admin dapat menambah spesies. */
@Composable
fun HalamanKatalog(
    adalahAdmin: Boolean,
    onDetail: (Int) -> Unit,
    onTambah: () -> Unit,
    viewModel: KatalogViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(
        topBar = { BilahAtas("Katalog Spesies") },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            if (adalahAdmin) {
                FloatingActionButton(onClick = onTambah) { Icon(Icons.Default.Add, contentDescription = "Tambah spesies") }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, placeholder = "Cari nama lokal, ilmiah, atau famili")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                PilihanDropdown(
                    label = "Kategori",
                    pilihan = listOf("" to "Semua") + state.kategori.map { it.id.toString() to it.namaKategori },
                    nilaiTerpilih = state.kategoriId?.toString() ?: "",
                    onPilih = { viewModel.pilihKategori(it.toIntOrNull()) },
                    modifier = Modifier.weight(1f)
                )
                PilihanDropdown(
                    label = "Status",
                    pilihan = listOf("" to "Semua") + DAFTAR_STATUS_KONSERVASI,
                    nilaiTerpilih = state.status ?: "",
                    onPilih = { viewModel.pilihStatus(it.ifBlank { null }) },
                    modifier = Modifier.weight(1f)
                )
            }
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Belum ada spesies yang sesuai.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.daftar, key = { it.id }) { s ->
                        Card(modifier = Modifier.fillMaxWidth().clickable { onDetail(s.id) }) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                FotoUrl(s.fotoReferensi, modifier = Modifier.size(72.dp))
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(s.namaLokal, style = MaterialTheme.typography.titleMedium)
                                    Text(s.namaIlmiah, style = MaterialTheme.typography.bodySmall)
                                    Text("${s.namaKategori} - ${s.statusKonservasi}", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }
}
