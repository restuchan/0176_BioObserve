package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.R
import com.chan.bioobserve.ui.theme.WarnaStatus
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.HeaderBeranda
import com.chan.bioobserve.view.komponen.JudulBagian
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.KartuObservasi
import com.chan.bioobserve.view.komponen.LabelKecil
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.view.komponen.MemuatDaftar
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.UbinAksi
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Beranda Observer: ringkasan observasi miliknya, menu cepat, dan temuan terbaru. */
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

    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
        ) {
            HeaderBeranda(
                nama = state.nama,
                labelAngka = "Spesies yang kamu amati",
                nilai = state.ringkasan?.totalSpesies ?: 0,
                teksTombol = "＋  Tambah Observasi",
                onTombol = onTambahObservasi
            )
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                JudulBagian("Ringkasan Anda", Modifier.padding(top = 0.dp))
                if (state.memuat && state.ringkasan == null) Memuat()
                state.ringkasan?.let { r ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        KartuAngka("Individu", r.totalIndividu.toString(), Modifier.weight(1f))
                        KartuAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f))
                        KartuAngka("Lokasi", r.totalLokasi.toString(), Modifier.weight(1f))
                    }
                    r.perStatus?.let { s ->
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            LabelKecil("${s.menunggu} menunggu", WarnaStatus.Menunggu.copy(alpha = 0.10f), warnaTeks = WarnaStatus.Menunggu)
                            LabelKecil("${s.valid} valid", WarnaStatus.Valid.copy(alpha = 0.10f), warnaTeks = WarnaStatus.Valid)
                            LabelKecil("${s.ditolak} ditolak", WarnaStatus.Ditolak.copy(alpha = 0.10f), warnaTeks = WarnaStatus.Ditolak)
                        }
                    }
                }
                JudulBagian("Menu cepat")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    UbinAksi("Daftar Lokasi", painterResource(R.drawable.ic_bioobserve_map_fold), onDaftarLokasi, Modifier.weight(1f))
                    UbinAksi("Galeri Foto", painterResource(R.drawable.ic_bioobserve_image), onGaleri, Modifier.weight(1f))
                    UbinAksi("Laporan", painterResource(R.drawable.ic_bioobserve_chart), onLaporan, Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    JudulBagian("Temuan terbaru", Modifier.padding(top = 16.dp, bottom = 8.dp))
                    TextButton(onClick = onDaftarObservasi) { Text("Lihat semua") }
                }
                when {
                    state.memuat && state.temuanTerbaru.isEmpty() -> MemuatDaftar()
                    state.temuanTerbaru.isEmpty() -> Text(
                        "Belum ada temuan observasi.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )
                    else -> Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        state.temuanTerbaru.forEach { temuan ->
                            KartuObservasi(
                                observasi = temuan,
                                tampilPengamat = false,
                                onClick = { onBukaObservasi(temuan.id) }
                            )
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
