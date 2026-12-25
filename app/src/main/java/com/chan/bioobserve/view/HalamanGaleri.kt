package com.chan.bioobserve.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.GaleriViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Galeri foto observasi dengan pencarian berdasarkan keterangan atau nama spesies. */
@Composable
fun HalamanGaleri(
    onKembali: () -> Unit,
    onBukaObservasi: (Int) -> Unit,
    viewModel: GaleriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Galeri Foto", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, placeholder = "Cari keterangan atau nama spesies")
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Belum ada foto.")
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    items(state.daftar, key = { it.id }) { f ->
                        Column(modifier = Modifier.clickable { onBukaObservasi(f.observationId) }) {
                            FotoUrl(f.pathFoto, modifier = Modifier.fillMaxWidth().height(140.dp))
                            Text(f.keterangan ?: f.namaLokal ?: "Foto", style = MaterialTheme.typography.bodySmall, maxLines = 2)
                        }
                    }
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() }
                    }
                }
            }
        }
    }
}
