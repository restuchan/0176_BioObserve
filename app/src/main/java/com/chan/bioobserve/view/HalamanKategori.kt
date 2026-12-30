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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.modeldata.Kategori
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.KategoriViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Kelola kategori/klasifikasi (Admin): daftar, cari, tambah, ubah, hapus. */
@Composable
fun HalamanKategori(
    onKembali: () -> Unit,
    viewModel: KategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var dialogForm by remember { mutableStateOf(false) }
    var diedit by remember { mutableStateOf<Kategori?>(null) }
    var dihapus by remember { mutableStateOf<Kategori?>(null) }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(
        topBar = { BilahAtas("Kelola Kategori", onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    diedit = null
                    viewModel.bersihkanGalat()
                    dialogForm = true
                },
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Tambah") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, modifier = Modifier.padding(vertical = 12.dp), placeholder = "Cari kategori")
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Belum ada kategori.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(state.daftar, key = { it.id }) { k ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(44.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) { Icon(Icons.Default.Menu, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(k.namaKategori, style = MaterialTheme.typography.titleMedium)
                                    Text("${k.jumlahSpesies ?: 0} spesies", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    if (!k.deskripsi.isNullOrBlank()) {
                                        Text(k.deskripsi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
                                    }
                                }
                                IconButton(onClick = {
                                    diedit = k
                                    viewModel.bersihkanGalat()
                                    dialogForm = true
                                }) { Icon(Icons.Default.Edit, contentDescription = "Ubah") }
                                IconButton(onClick = { dihapus = k }) { Icon(Icons.Default.Delete, contentDescription = "Hapus") }
                            }
                        }
                    }
                }
            }
        }
    }

    if (dialogForm) {
        var nama by remember(diedit) { mutableStateOf(diedit?.namaKategori ?: "") }
        var deskripsi by remember(diedit) { mutableStateOf(diedit?.deskripsi ?: "") }
        AlertDialog(
            onDismissRequest = { dialogForm = false },
            title = { Text(if (diedit == null) "Tambah Kategori" else "Ubah Kategori") },
            text = {
                Column {
                    FormField(nama, { nama = it }, "Nama kategori", state.galatNama)
                    FormField(deskripsi, { deskripsi = it }, "Deskripsi", null, singleLine = false, minLines = 2)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.simpan(diedit?.id ?: 0, nama, deskripsi) { dialogForm = false } },
                    enabled = !state.menyimpan
                ) { Text("Simpan") }
            },
            dismissButton = { TextButton(onClick = { dialogForm = false }) { Text("Batal") } }
        )
    }

    dihapus?.let { k ->
        DialogKonfirmasi(
            judul = "Hapus kategori",
            pesan = "Kategori \"${k.namaKategori}\" akan dihapus. Lanjutkan?",
            onYa = {
                viewModel.hapus(k.id)
                dihapus = null
            },
            onBatal = { dihapus = null }
        )
    }
}
