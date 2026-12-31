package com.chan.bioobserve.view

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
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

    Scaffold(topBar = { BilahAtas("Galeri Foto", onKembali, subjudul = "Dokumentasi lapangan") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            KotakCari(
                state.cari, viewModel::onCariChange, { viewModel.muat() },
                modifier = Modifier.padding(vertical = 12.dp), placeholder = "Cari keterangan atau nama spesies"
            )
            when {
                state.daftar.isEmpty() && state.memuat -> MemuatDaftar()
                state.daftar.isEmpty() -> PesanKosong("Belum ada foto.")
                else -> LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(state.daftar, key = { it.id }) { f ->
                        Column(modifier = Modifier.fillMaxWidth().clickable { onBukaObservasi(f.observationId) }) {
                            FotoUrl(f.pathFoto, modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(16.dp)))
                            Text(
                                f.keterangan ?: f.namaLokal ?: "Foto",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 6.dp)
                            )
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
