package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.modeldata.Pengguna
import com.chan.bioobserve.ui.theme.WarnaStatus
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.PenggunaViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Kelola pengguna (Admin): daftar, cari, ubah peran, hapus. */
@Composable
fun HalamanPengguna(
    onKembali: () -> Unit,
    viewModel: PenggunaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var dihapus by remember { mutableStateOf<Pengguna?>(null) }
    SaatLanjut { viewModel.muat() }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(topBar = { BilahAtas("Kelola Pengguna", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, modifier = Modifier.padding(vertical = 12.dp), placeholder = "Cari nama atau email")
            if (state.daftar.isEmpty() && !state.memuat) {
                PesanKosong("Tidak ada pengguna.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
                    items(state.daftar, key = { it.id }) { p ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier.size(44.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            p.nama.take(1).uppercase(),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(p.nama, style = MaterialTheme.typography.titleMedium)
                                        Text(p.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text("${p.jumlahObservasi ?: 0} observasi", style = MaterialTheme.typography.bodySmall)
                                    }
                                    LabelKecil(
                                        if (p.role == "admin") "Admin" else "Observer",
                                        if (p.role == "admin") WarnaStatus.Menunggu else MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (p.id != state.idSaya) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        TextButton(onClick = {
                                            viewModel.ubahPeran(p.id, if (p.role == "admin") "observer" else "admin")
                                        }) { Text(if (p.role == "admin") "Jadikan Observer" else "Jadikan Admin") }
                                        TextButton(onClick = { dihapus = p }) { Text("Hapus") }
                                    }
                                } else {
                                    Text("(akun Anda)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                                }
                            }
                        }
                    }
                    item { TombolMuatLagi(state.halaman < state.totalHalaman, state.memuat) { viewModel.muatLagi() } }
                }
            }
        }
    }

    dihapus?.let { p ->
        DialogKonfirmasi(
            judul = "Hapus pengguna",
            pesan = "Pengguna \"${p.nama}\" akan dihapus. Pengguna yang sudah memiliki observasi tidak dapat dihapus.",
            onYa = {
                viewModel.hapus(p.id)
                dihapus = null
            },
            onBatal = { dihapus = null }
        )
    }
}
