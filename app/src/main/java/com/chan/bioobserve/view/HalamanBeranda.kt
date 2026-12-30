package com.chan.bioobserve.view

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
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("BioObserve") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            HeaderGradien {
                Text("Halo, ${state.nama}", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                Text("Sudah mengamati apa hari ini?", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = onTambahObservasi,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = MaterialTheme.colorScheme.primary)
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
                        KartuAngka("Spesies teramati", r.totalSpesies.toString(), Modifier.weight(1f), Icons.Default.Star)
                        KartuAngka("Observasi", r.totalObservasi.toString(), Modifier.weight(1f), Icons.Default.Check)
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        KartuAngka("Total individu", r.totalIndividu.toString(), Modifier.weight(1f), Icons.Default.Info)
                        KartuAngka("Lokasi", r.totalLokasi.toString(), Modifier.weight(1f), Icons.Default.Place)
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
            }
        }
    }
}
