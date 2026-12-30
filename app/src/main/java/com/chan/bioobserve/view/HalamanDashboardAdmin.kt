package com.chan.bioobserve.view

import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.Lime
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.BilahAtas
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.HeaderGradien
import com.chan.bioobserve.view.komponen.JudulBagian
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.UbinAksi
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Dashboard Admin: jumlah observasi menunggu validasi, ringkasan data valid, dan pintasan kelola data. */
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
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            Text("Halo, ${state.nama}", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            HeaderGradien {
                Text("Menunggu validasi", style = MaterialTheme.typography.bodySmall, color = Color.White)
                Text(state.menunggu.toString(), style = MaterialTheme.typography.displayMedium, color = Lime, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = onAntrianValidasi,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = HijauGelapBaru)
                ) { Text("Tinjau antrian") }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                JudulBagian("Data tervalidasi", Modifier.padding(top = 0.dp))
                if (state.memuat && state.ringkasan == null) Memuat()
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    KartuAngka("Observasi valid", (state.ringkasan?.totalObservasi ?: 0).toString(), Modifier.weight(1f), Icons.Default.Check)
                    KartuAngka("Spesies teramati", (state.ringkasan?.totalSpesies ?: 0).toString(), Modifier.weight(1f), Icons.Default.Star)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    KartuAngka("Total individu", (state.ringkasan?.totalIndividu ?: 0).toString(), Modifier.weight(1f), Icons.Default.Info)
                    KartuAngka("Lokasi", (state.ringkasan?.totalLokasi ?: 0).toString(), Modifier.weight(1f), Icons.Default.Place)
                }
                JudulBagian("Kelola")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    UbinAksi("Semua Observasi", Icons.Default.Edit, onSemuaObservasi, Modifier.weight(1f))
                    UbinAksi("Kategori", Icons.Default.Menu, onKategori, Modifier.weight(1f))
                    UbinAksi("Lokasi", Icons.Default.Place, onLokasi, Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    UbinAksi("Pengguna", Icons.Default.Person, onPengguna, Modifier.weight(1f))
                    UbinAksi("Galeri Foto", Icons.Default.Star, onGaleri, Modifier.weight(1f))
                    UbinAksi("Peta Sebaran", Icons.Default.Place, onPeta, Modifier.weight(1f))
                }
            }
        }
    }
}
