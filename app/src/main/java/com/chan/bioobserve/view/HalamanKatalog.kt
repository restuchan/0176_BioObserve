package com.chan.bioobserve.view

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Button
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
import com.chan.bioobserve.util.DAFTAR_STATUS_KONSERVASI
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.KartuSpesies
import com.chan.bioobserve.view.komponen.KotakCari
import com.chan.bioobserve.view.komponen.PesanKosong
import com.chan.bioobserve.view.komponen.PilihanDropdown
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.TombolMuatLagi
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
        bottomBar = {
            if (adalahAdmin) {
                Button(onClick = onTambah, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(48.dp)) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Tambah Spesies")
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(
                state.cari, viewModel::onCariChange, { viewModel.muat() },
                modifier = Modifier.padding(top = 12.dp), placeholder = "Cari nama lokal, ilmiah, atau famili"
            )
            Row(modifier = Modifier.padding(top = 8.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (listOf<Pair<Int?, String>>(null to "Semua") + state.kategori.map { it.id to it.namaKategori }).forEach { (idKategori, nama) ->
                    FilterChip(
                        selected = state.kategoriId == idKategori,
                        onClick = { viewModel.pilihKategori(idKategori) },
                        label = { Text(nama) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                PilihanDropdown(
                    label = "Status",
                    pilihan = listOf("" to "Semua") + DAFTAR_STATUS_KONSERVASI,
                    nilaiTerpilih = state.status ?: "",
                    onPilih = { viewModel.pilihStatus(it.ifBlank { null }) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Belum ada spesies yang sesuai dengan pencarian.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
                    items(state.daftar, key = { it.id }) { s -> KartuSpesies(s, onClick = { onDetail(s.id) }) }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }
}
