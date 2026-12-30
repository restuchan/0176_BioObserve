package com.chan.bioobserve.view

import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.ui.theme.WarnaStatus
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.HeaderGradien
import com.chan.bioobserve.view.komponen.JudulBagian
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.KartuObservasi
import com.chan.bioobserve.view.komponen.LabelKecil
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.UbinAksi
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Beranda Observer: sambutan, ringkasan observasi miliknya, dan menu cepat. */
@Composable
fun HalamanBeranda(
    onTambahObservasi: () -> Unit,
    onDaftarLokasi: () -> Unit,
    onGaleri: () -> Unit,
    onLaporan: () -> Unit,
    onBukaObservasi: (Int) -> Unit,
    onDaftarObservasi: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("BioObserve") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            Text("Halo, ${state.nama}", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            HeaderGradien {
                Text("Spesies yang kamu amati", style = MaterialTheme.typography.bodySmall, color = Color.White)
                Text((state.ringkasan?.totalSpesies ?: 0).toString(), style = MaterialTheme.typography.displayMedium, color = Lime, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = onTambahObservasi,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = HijauGelapBaru)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Tambah Observasi")
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                JudulBagian("Ringkasan Anda", Modifier.padding(top = 0.dp))
                if (state.memuat && state.ringkasan == null) Memuat()
                state.ringkasan?.let { r ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        KartuAngka("Individu", r.totalIndividu.toString(), Modifier.weight(1f))
                        KartuAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f))
                        KartuAngka("Lokasi", r.totalLokasi.toString(), Modifier.weight(1f))
                    }
                    r.perStatus?.let { s ->
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LabelKecil("${s.menunggu} menunggu", WarnaStatus.Menunggu)
                            LabelKecil("${s.valid} valid", WarnaStatus.Valid)
                            LabelKecil("${s.ditolak} ditolak", WarnaStatus.Ditolak)
                        }
                    }
                }
                JudulBagian("Menu cepat")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    UbinAksi("Daftar Lokasi", Icons.Default.Place, onDaftarLokasi, Modifier.weight(1f))
                    UbinAksi("Galeri Foto", Icons.Default.Star, onGaleri, Modifier.weight(1f))
                    UbinAksi("Laporan", Icons.Default.Info, onLaporan, Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    JudulBagian("Temuan terbaru", Modifier.padding(top = 16.dp, bottom = 8.dp))
                    TextButton(onClick = onDaftarObservasi) {
                        Text("Lihat semua")
                    }
                }
                when {
                    state.memuat && state.temuanTerbaru.isEmpty() -> Memuat()
                    state.temuanTerbaru.isEmpty() -> Text(
                        "Belum ada temuan observasi.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )
                    else -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        state.temuanTerbaru.forEach { temuan ->
                            KartuObservasi(
                                observasi = temuan,
                                tampilPengamat = false,
                                onClick = { onBukaObservasi(temuan.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
