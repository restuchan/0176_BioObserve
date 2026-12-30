package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.ui.theme.WarnaStatus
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

    Scaffold(topBar = { BilahAtas("Laporan", onKembali, subjudul = "Ringkasan keanekaragaman") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (state.memuat && state.ringkasan == null) Memuat()
            state.ringkasan?.let { r ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    KotakAngka("Spesies", r.totalSpesies.toString(), Modifier.weight(1f))
                    KotakAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f))
                    KotakAngka("Individu", r.totalIndividu.toString(), Modifier.weight(1f))
                }
                Text("${r.totalLokasi} lokasi penemuan", style = MaterialTheme.typography.bodySmall)
                r.perStatus?.let { s ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LabelKecil("${s.menunggu} menunggu", WarnaStatus.Menunggu)
                        LabelKecil("${s.valid} valid", WarnaStatus.Valid)
                        LabelKecil("${s.ditolak} ditolak", WarnaStatus.Ditolak)
                    }
                }
            }

            KartuBagian(judul = "Spesies per Kategori") {
                val maksKategori = (state.perKategori.maxOfOrNull { it.jumlahSpesies } ?: 0).coerceAtLeast(1)
                if (state.perKategori.isEmpty()) Text("Belum ada data.", style = MaterialTheme.typography.bodySmall)
                state.perKategori.forEach { k -> BarisGrafik(k.namaKategori, k.jumlahSpesies, maksKategori) }
            }

            KartuBagian(judul = "Observasi per Bulan") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = { viewModel.ubahTahun(-1) }) { Text("<") }
                    Text(state.tahun.toString(), style = MaterialTheme.typography.titleMedium)
                    TextButton(onClick = { viewModel.ubahTahun(1) }) { Text(">") }
                }
                val maksBulan = (state.perBulan.maxOfOrNull { it.jumlahObservasi } ?: 0).coerceAtLeast(1)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
                    state.perBulan.forEach { b ->
                        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(b.jumlahObservasi.toString(), style = MaterialTheme.typography.labelSmall)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height((4 + 96 * b.jumlahObservasi / maksBulan).dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(
                                        if (b.jumlahObservasi == maksBulan) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                                    )
                            )
                            Text(NAMA_BULAN.getOrElse(b.bulan - 1) { b.bulan.toString() }.take(1), style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            KartuBagian(judul = "Spesies Paling Sering Ditemukan") {
                if (state.teratas.isEmpty()) Text("Belum ada data.", style = MaterialTheme.typography.bodySmall)
                state.teratas.forEachIndexed { i, s ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 3.dp)) {
                        Box(
                            modifier = Modifier.size(28.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) { Text("${i + 1}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary) }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(s.namaLokal, style = MaterialTheme.typography.titleSmall)
                            Text(s.namaIlmiah, style = MaterialTheme.typography.bodySmall, fontStyle = FontStyle.Italic)
                        }
                        Text("${s.jumlahObservasi}x", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

/** Kotak putih berisi satu angka ringkasan. */
@Composable
private fun KotakAngka(label: String, angka: String, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(angka, style = MaterialTheme.typography.titleLarge)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/** Baris batang horizontal sederhana: label, batang proporsional, dan nilai. */
@Composable
private fun BarisGrafik(label: String, nilai: Int, maks: Int) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
        Text(label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.width(88.dp), maxLines = 1)
        Box(
            modifier = Modifier
                .weight(1f)
                .height(14.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(if (maks == 0) 0f else nilai.toFloat() / maks)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(7.dp))
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
        Text(nilai.toString(), style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(32.dp).padding(start = 8.dp))
    }
}
