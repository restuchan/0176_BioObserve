package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.R
import com.chan.bioobserve.view.komponen.EfekPesan
import com.chan.bioobserve.view.komponen.HeaderBeranda
import com.chan.bioobserve.view.komponen.JudulBagian
import com.chan.bioobserve.view.komponen.KartuAngka
import com.chan.bioobserve.view.komponen.Memuat
import com.chan.bioobserve.view.komponen.SaatLanjut
import com.chan.bioobserve.view.komponen.UbinAksi
import com.chan.bioobserve.viewmodel.BerandaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Dashboard Admin: antrean validasi, ringkasan data, dan pintasan kelola data. */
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

    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            HeaderBeranda(
                nama = state.nama,
                labelAngka = "Menunggu validasi",
                nilai = state.menunggu,
                teksTombol = "Tinjau antrian",
                onTombol = onAntrianValidasi,
                judul = "Dashboard Admin"
            )
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                JudulBagian("Data tervalidasi", Modifier.padding(top = 0.dp))
                if (state.memuat && state.ringkasan == null) Memuat()
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                ) {
                    KartuAngka("Observasi valid", (state.ringkasan?.totalObservasi ?: 0).toString(), Modifier.weight(1f).fillMaxHeight(), ikonPainter = painterResource(R.drawable.ic_bioobserve_shield), padat = true)
                    KartuAngka("Spesies teramati", (state.ringkasan?.totalSpesies ?: 0).toString(), Modifier.weight(1f).fillMaxHeight(), ikonPainter = painterResource(R.drawable.ic_bioobserve_leaf), padat = true)
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                ) {
                    KartuAngka("Total individu", (state.ringkasan?.totalIndividu ?: 0).toString(), Modifier.weight(1f).fillMaxHeight(), ikonPainter = painterResource(R.drawable.ic_bioobserve_chart), padat = true)
                    KartuAngka("Lokasi", (state.ringkasan?.totalLokasi ?: 0).toString(), Modifier.weight(1f).fillMaxHeight(), ikonPainter = painterResource(R.drawable.ic_bioobserve_map_fold), padat = true)
                }
                JudulBagian("Kelola")
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                ) {
                    UbinAksi("Semua Observasi", painterResource(R.drawable.ic_bioobserve_binoculars), onSemuaObservasi, Modifier.weight(1f).fillMaxHeight())
                    UbinAksi("Kategori", painterResource(R.drawable.ic_bioobserve_label), onKategori, Modifier.weight(1f).fillMaxHeight())
                    UbinAksi("Lokasi", painterResource(R.drawable.ic_bioobserve_map_fold), onLokasi, Modifier.weight(1f).fillMaxHeight())
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                ) {
                    UbinAksi("Pengguna", Icons.Default.Person, onPengguna, Modifier.weight(1f).fillMaxHeight())
                    UbinAksi("Galeri Foto", painterResource(R.drawable.ic_bioobserve_image), onGaleri, Modifier.weight(1f).fillMaxHeight())
                    UbinAksi("Peta Sebaran", painterResource(R.drawable.ic_bioobserve_map_fold), onPeta, Modifier.weight(1f).fillMaxHeight())
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
