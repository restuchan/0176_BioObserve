package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.NAMA_BULAN
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.LaporanViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Laporan keanekaragaman hayati: ringkasan, spesies per kategori, observasi per bulan, dan spesies terbanyak. */
@Composable
fun HalamanLaporan(
    onKembali: (() -> Unit)? = null,
    viewModel: LaporanViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Laporan", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            if (state.memuat && state.ringkasan == null) Memuat()
            state.ringkasan?.let { r ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    KartuAngka("Spesies teramati", r.totalSpesies.toString(), Modifier.weight(1f))
                    KartuAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    KartuAngka("Total individu", r.totalIndividu.toString(), Modifier.weight(1f))
                    KartuAngka("Lokasi", r.totalLokasi.toString(), Modifier.weight(1f))
                }
                r.perStatus?.let { s ->
                    Spacer(Modifier.height(8.dp))
                    Text("Status observasi Anda: ${s.menunggu} menunggu, ${s.valid} valid, ${s.ditolak} ditolak", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("Spesies per Kategori", style = MaterialTheme.typography.titleMedium)
            val maksKategori = (state.perKategori.maxOfOrNull { it.jumlahSpesies } ?: 0).coerceAtLeast(1)
            state.perKategori.forEach { k -> BarisGrafik(k.namaKategori, k.jumlahSpesies, maksKategori) }

            Spacer(Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Observasi per Bulan", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                TextButton(onClick = { viewModel.ubahTahun(-1) }) { Text("<") }
                Text(state.tahun.toString())
                TextButton(onClick = { viewModel.ubahTahun(1) }) { Text(">") }
            }
            val maksBulan = (state.perBulan.maxOfOrNull { it.jumlahObservasi } ?: 0).coerceAtLeast(1)
            state.perBulan.forEach { b ->
                BarisGrafik(NAMA_BULAN.getOrElse(b.bulan - 1) { b.bulan.toString() }, b.jumlahObservasi, maksBulan)
            }

            Spacer(Modifier.height(20.dp))
            Text("Spesies Paling Sering Ditemukan", style = MaterialTheme.typography.titleMedium)
            if (state.teratas.isEmpty()) Text("Belum ada data.", style = MaterialTheme.typography.bodySmall)
            state.teratas.forEachIndexed { i, s ->
                Text("${i + 1}. ${s.namaLokal} (${s.namaIlmiah}) - ${s.jumlahObservasi} observasi, ${s.jumlahIndividu} individu")
            }
        }
    }
}

/** Baris batang horizontal sederhana: label, batang proporsional, dan nilai. */
@Composable
private fun BarisGrafik(label: String, nilai: Int, maks: Int) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
        Text(label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.width(96.dp), maxLines = 1)
        Box(modifier = Modifier.weight(1f).height(14.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(if (maks == 0) 0f else nilai.toFloat() / maks)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
        Text(nilai.toString(), style = MaterialTheme.typography.bodySmall, modifier = Modifier.width(32.dp).padding(start = 6.dp))
    }
}
