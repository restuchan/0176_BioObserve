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

    Scaffold(topBar = { BilahAtas("Pengguna", onKembali, subjudul = "Panel admin") }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            KotakCari(state.cari, viewModel::onCariChange, { viewModel.muat() }, modifier = Modifier.padding(vertical = 12.dp), placeholder = "Cari nama atau email")
            when {
                state.daftar.isEmpty() && state.memuat -> MemuatDaftar()
                state.daftar.isEmpty() -> PesanKosong("Tidak ada pengguna.")
                else -> LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(state.daftar, key = { it.id }) { p ->
                        KartuBaris(p.nama.take(1).uppercase(), isi = {
                            Text(if (p.id == state.idSaya) "${p.nama} (akun Anda)" else p.nama, style = MaterialTheme.typography.titleSmall)
                            Text(p.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("${p.jumlahObservasi ?: 0} observasi", style = MaterialTheme.typography.bodySmall)
                            if (p.id != state.idSaya) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    TextButton(onClick = {
                                        viewModel.ubahPeran(p.id, if (p.role == "admin") "observer" else "admin")
                                    }) { Text(if (p.role == "admin") "Jadikan Observer" else "Jadikan Admin") }
                                    TextButton(onClick = { dihapus = p }) { Text("Hapus", color = MaterialTheme.colorScheme.error) }
                                }
                            }
                        }, akhir = {
                            Text(if (p.role == "admin") "Admin" else "Observer", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        })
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
