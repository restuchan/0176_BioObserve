package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.modeldata.Lokasi
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.LokasiViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Daftar lokasi penemuan. Semua pengguna dapat menambah; hanya Admin yang dapat mengubah dan menghapus. */
@Composable
fun HalamanDaftarLokasi(
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onUbah: (Int) -> Unit,
    viewModel: LokasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var dihapus by remember { mutableStateOf<Lokasi?>(null) }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(
        topBar = { BilahAtas("Lokasi Penemuan", onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onTambah,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Tambah") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, modifier = Modifier.padding(vertical = 12.dp), placeholder = "Cari nama lokasi atau habitat")
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Belum ada lokasi.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(state.daftar, key = { it.id }) { l ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(44.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) { Icon(Icons.Default.Place, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(l.namaLokasi, style = MaterialTheme.typography.titleMedium)
                                    Text("%.5f, %.5f".format(l.latitude, l.longitude), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    if (!l.tipeHabitat.isNullOrBlank()) {
                                        LabelKecil(l.tipeHabitat, MaterialTheme.colorScheme.secondaryContainer, Modifier.padding(top = 4.dp), MaterialTheme.colorScheme.onSecondaryContainer)
                                    }
                                }
                                if (state.adalahAdmin) {
                                    IconButton(onClick = { onUbah(l.id) }) { Icon(Icons.Default.Edit, contentDescription = "Ubah") }
                                    IconButton(onClick = { dihapus = l }) { Icon(Icons.Default.Delete, contentDescription = "Hapus") }
                                }
                            }
                        }
                    }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }

    dihapus?.let { l ->
        DialogKonfirmasi(
            judul = "Hapus lokasi",
            pesan = "Lokasi \"${l.namaLokasi}\" akan dihapus. Lanjutkan?",
            onYa = {
                viewModel.hapus(l.id)
                dihapus = null
            },
            onBatal = { dihapus = null }
        )
    }
}
