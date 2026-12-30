package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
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
                ExtendedFloatingActionButton(
                    onClick = onTambah,
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    text = { Text("Observasi") }
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(
                state.cari, viewModel::onCariChange, { viewModel.muat() },
                modifier = Modifier.padding(top = 12.dp), placeholder = "Cari spesies, lokasi, atau catatan"
            )
            if (!antrian) {
                PilihanDropdown(
                    label = "Status",
                    pilihan = listOf("" to "Semua", "menunggu" to "Menunggu", "valid" to "Valid", "ditolak" to "Ditolak"),
                    nilaiTerpilih = state.status ?: "",
                    onPilih = { viewModel.pilihStatus(it.ifBlank { null }) },
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            } else {
                Text(
                    "${state.total} observasi menunggu validasi",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            }
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong(if (antrian) "Tidak ada observasi yang menunggu validasi." else "Belum ada observasi.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(state.daftar, key = { it.id }) { o ->
                        KartuObservasi(o, tampilPengamat = adalahAdmin, onClick = { onDetail(o.id) })
                    }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }
}
