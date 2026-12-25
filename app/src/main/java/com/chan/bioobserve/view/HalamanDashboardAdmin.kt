package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Dashboard Admin: jumlah observasi menunggu validasi dan pintasan kelola data. */
@Composable
fun HalamanDashboardAdmin(
    onAntrianValidasi: () -> Unit,
    onSemuaObservasi: () -> Unit,
    onKategori: () -> Unit,
    onLokasi: () -> Unit,
    onPengguna: () -> Unit,
    onGaleri: () -> Unit,
    onPeta: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Dashboard Admin") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            Text("Halo, ${state.nama}", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(12.dp))
            if (state.memuat && state.ringkasan == null) Memuat()
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                KartuAngka("Observasi menunggu validasi", state.menunggu.toString(), Modifier.weight(1f))
                KartuAngka("Observasi valid", (state.ringkasan?.totalObservasi ?: 0).toString(), Modifier.weight(1f))
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                KartuAngka("Spesies teramati", (state.ringkasan?.totalSpesies ?: 0).toString(), Modifier.weight(1f))
                KartuAngka("Lokasi", (state.ringkasan?.totalLokasi ?: 0).toString(), Modifier.weight(1f))
            }
            Spacer(Modifier.height(20.dp))
            Button(onClick = onAntrianValidasi, modifier = Modifier.fillMaxWidth()) { Text("Antrian Validasi") }
            OutlinedButton(onClick = onSemuaObservasi, modifier = Modifier.fillMaxWidth()) { Text("Semua Observasi") }
            OutlinedButton(onClick = onKategori, modifier = Modifier.fillMaxWidth()) { Text("Kelola Kategori") }
            OutlinedButton(onClick = onLokasi, modifier = Modifier.fillMaxWidth()) { Text("Kelola Lokasi") }
            OutlinedButton(onClick = onPengguna, modifier = Modifier.fillMaxWidth()) { Text("Kelola Pengguna") }
            OutlinedButton(onClick = onGaleri, modifier = Modifier.fillMaxWidth()) { Text("Galeri Foto") }
            OutlinedButton(onClick = onPeta, modifier = Modifier.fillMaxWidth()) { Text("Peta Sebaran") }
        }
    }
}
