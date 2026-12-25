package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.modeldata.RingkasanLaporan
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

@Composable
private fun BarisKartuRingkasan(r: RingkasanLaporan) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        KartuAngka("Spesies teramati", r.totalSpesies.toString(), Modifier.weight(1f))
        KartuAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f))
    }
    Spacer(Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        KartuAngka("Total individu", r.totalIndividu.toString(), Modifier.weight(1f))
        KartuAngka("Lokasi", r.totalLokasi.toString(), Modifier.weight(1f))
    }
}

/** Beranda Observer: ringkasan observasi miliknya dan pintasan fitur. */
@Composable
fun HalamanBeranda(
    onTambahObservasi: () -> Unit,
    onDaftarLokasi: () -> Unit,
    onGaleri: () -> Unit,
    onLaporan: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Beranda") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            Text("Halo, ${state.nama}", style = MaterialTheme.typography.headlineSmall)
            Text("Ringkasan observasi Anda", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            if (state.memuat && state.ringkasan == null) Memuat()
            state.ringkasan?.let { r ->
                BarisKartuRingkasan(r)
                r.perStatus?.let { s ->
                    Spacer(Modifier.height(8.dp))
                    Text("Status: ${s.menunggu} menunggu, ${s.valid} valid, ${s.ditolak} ditolak")
                }
            }
            Spacer(Modifier.height(20.dp))
            Button(onClick = onTambahObservasi, modifier = Modifier.fillMaxWidth()) { Text("Tambah Observasi") }
            OutlinedButton(onClick = onDaftarLokasi, modifier = Modifier.fillMaxWidth()) { Text("Daftar Lokasi") }
            OutlinedButton(onClick = onGaleri, modifier = Modifier.fillMaxWidth()) { Text("Galeri Foto") }
            OutlinedButton(onClick = onLaporan, modifier = Modifier.fillMaxWidth()) { Text("Laporan Keanekaragaman Hayati") }
        }
    }
}
