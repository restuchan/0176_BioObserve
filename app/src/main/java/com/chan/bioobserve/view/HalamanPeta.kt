package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.tampilTanggal
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.PetaViewModel

/** Peta sebaran spesies (OpenStreetMap) dengan filter kategori. */
@Composable
fun HalamanPeta(
    onDetailObservasi: (Int) -> Unit,
    onKembali: (() -> Unit)? = null,
    viewModel: PetaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Peta Sebaran Spesies", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                PilihanDropdown(
                    label = "Kategori",
                    pilihan = listOf("" to "Semua") + state.kategori.map { it.id.toString() to it.namaKategori },
                    nilaiTerpilih = state.kategoriId?.toString() ?: "",
                    onPilih = { viewModel.pilihKategori(it.toIntOrNull()) }
                )
                Text(
                    "${state.titik.size} titik observasi",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Box(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp).padding(bottom = 12.dp).clip(MaterialTheme.shapes.large)) {
                PetaOsm(
                    titik = state.titik,
                    onMarkerKlik = { viewModel.pilihTitik(it) },
                    modifier = Modifier.fillMaxSize()
                )
                if (state.memuat) Memuat(Modifier.align(Alignment.TopCenter))
                state.terpilih?.let { t ->
                    Card(
                        modifier = Modifier.align(Alignment.BottomCenter).padding(10.dp).fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(t.namaLokal, style = MaterialTheme.typography.titleMedium)
                            Text(t.namaIlmiah, style = MaterialTheme.typography.bodySmall, fontStyle = FontStyle.Italic)
                            Text("${t.namaLokasi} - ${tampilTanggal(t.tanggal)}", style = MaterialTheme.typography.bodySmall)
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(top = 6.dp)
                            ) {
                                LabelKecil("${t.jumlahIndividu} individu", MaterialTheme.colorScheme.secondaryContainer, warnaTeks = MaterialTheme.colorScheme.onSecondaryContainer)
                                LencanaStatus(t.statusValidasi)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                                Button(onClick = { onDetailObservasi(t.observationId) }) { Text("Lihat detail") }
                                TextButton(onClick = { viewModel.pilihTitik(null) }) { Text("Tutup") }
                            }
                        }
                    }
                }
            }
        }
    }
}
