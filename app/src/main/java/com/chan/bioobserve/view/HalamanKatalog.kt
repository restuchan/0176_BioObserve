package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.util.DAFTAR_STATUS_KONSERVASI
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.ChipFilter
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.KartuSpesies
import com.chan.bioobserve.view.komponen.KotakCari
import com.chan.bioobserve.view.komponen.MemuatDaftar
import com.chan.bioobserve.view.komponen.PesanKosong
import com.chan.bioobserve.view.komponen.PilihanDropdown
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.TombolMuatLagi
import com.chan.bioobserve.viewmodel.KatalogViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Katalog spesies: pencarian, filter kategori/status, dan penambahan oleh Admin. */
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
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            if (adalahAdmin) {
                Button(
                    onClick = onTambah,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 12.dp).heightIn(min = 48.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = HijauGelapBaru,
                        contentColor = Color.White
                    )
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Tambah Spesies")
                }
            }
            KotakCari(
                state.cari, viewModel::onCariChange, { viewModel.muat() },
                modifier = Modifier.padding(top = 12.dp), placeholder = "Cari nama lokal, ilmiah, atau famili"
            )
            ChipFilter(
                pilihan = listOf("" to "Semua") + state.kategori.map { it.id.toString() to it.namaKategori },
                terpilih = state.kategoriId?.toString() ?: "",
                onPilih = { viewModel.pilihKategori(it.toIntOrNull()) },
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(
                "Status",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            PilihanDropdown(
                label = "",
                pilihan = listOf("" to "Semua") + DAFTAR_STATUS_KONSERVASI,
                nilaiTerpilih = state.status ?: "",
                onPilih = { viewModel.pilihStatus(it.ifBlank { null }) },
                modifier = Modifier.fillMaxWidth()
            )
            when {
                state.daftar.isEmpty() && state.memuat -> MemuatDaftar(Modifier.padding(top = 12.dp))
                state.daftar.isEmpty() -> PesanKosong("Belum ada spesies yang sesuai dengan pencarian.")
                else -> LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(top = 12.dp, bottom = 16.dp)
                ) {
                    items(state.daftar, key = { it.id }) { spesies ->
                        KartuSpesies(spesies, onClick = { onDetail(spesies.id) })
                    }
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() }
                    }
                }
            }
        }
    }
}
