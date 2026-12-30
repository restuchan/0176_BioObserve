package com.chan.bioobserve.view

import com.chan.bioobserve.view.komponen.KartuAngka
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.modeldata.FotoObservasi
import com.chan.bioobserve.util.tampilTanggal
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.DetailObservasiViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import java.io.File

/**
 * Detail observasi. Observer pemilik dapat mengubah/menghapus dan mengelola foto selama belum valid.
 * Admin dapat memvalidasi, menolak, atau menghapus.
 */
@Composable
fun HalamanDetailObservasi(
    id: Int,
    onKembali: () -> Unit,
    onUbah: () -> Unit,
    onSelesaiHapus: () -> Unit,
    viewModel: DetailObservasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var konfirmasiHapus by remember { mutableStateOf(false) }
    var dialogTolak by remember { mutableStateOf(false) }
    var dialogFoto by remember { mutableStateOf(false) }
    var fotoBaru by remember { mutableStateOf<File?>(null) }
    var fotoDiedit by remember { mutableStateOf<FotoObservasi?>(null) }
    var fotoDihapus by remember { mutableStateOf<FotoObservasi?>(null) }
    SaatLanjut { viewModel.muat(id) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    PemilihFotoDialog(tampil = dialogFoto, onTutup = { dialogFoto = false }, onFoto = { fotoBaru = it })

    Scaffold(topBar = { BilahAtas("Detail Observasi", onKembali) }, snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        val o = state.observasi
        if (o == null) {
            if (state.memuat) Memuat(Modifier.padding(padding)) else PesanKosong("Observasi tidak ditemukan.", Modifier.padding(padding))
        } else {
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FotoUrl(o.fotoUtama, modifier = Modifier.fillMaxWidth().height(220.dp))
                LencanaStatus(o.statusValidasi)
                Column {
                    Text(o.namaLokal, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(o.namaIlmiah, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    KartuAngka("Individu", o.jumlahIndividu.toString(), Modifier.weight(1f))
                    KartuAngka("Foto", (o.foto?.size ?: 0).toString(), Modifier.weight(1f))
                }
                    if (o.statusValidasi == "ditolak" && !o.catatanValidasi.isNullOrBlank()) {
                        Text(
                            "Alasan penolakan: ${o.catatanValidasi}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                KartuBagian(judul = "Informasi temuan") {
                    BarisInfo("Kategori", o.namaKategori)
                    BarisInfo("Lokasi", "${o.namaLokasi} (%.5f, %.5f)".format(o.latitude, o.longitude))
                    BarisInfo("Tanggal", tampilTanggal(o.tanggal))
                    BarisInfo("Jumlah individu", o.jumlahIndividu.toString())
                    BarisInfo("Cuaca", o.cuaca)
                    BarisInfo("Catatan", o.catatan)
                    BarisInfo("Pengamat", o.namaPengamat)
                }
                KartuBagian(judul = "Foto (${o.foto?.size ?: 0})") {
                    if (o.foto.isNullOrEmpty()) Text("Belum ada foto.", style = MaterialTheme.typography.bodySmall)
                    o.foto?.forEach { f ->
                        FotoUrl(f.pathFoto, modifier = Modifier.fillMaxWidth().height(200.dp))
                        Text(f.keterangan ?: "Tanpa keterangan", style = MaterialTheme.typography.bodySmall)
                        if (state.bisaUbah || state.adalahAdmin) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (state.bisaUbah) TextButton(onClick = { fotoDiedit = f }) { Text("Ubah keterangan") }
                                TextButton(onClick = { fotoDihapus = f }) { Text("Hapus foto") }
                            }
                        }
                    }
                    if (state.bisaUbah) {
                        OutlinedButton(onClick = { dialogFoto = true }, modifier = Modifier.fillMaxWidth()) { Text("Tambah foto") }
                    }
                }

                if (state.adalahAdmin) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = { dialogTolak = true },
                            enabled = !state.memproses && o.statusValidasi != "ditolak",
                            modifier = Modifier.weight(1f)
                        ) { Text("Tolak") }
                        Button(
                            onClick = { viewModel.validasi(id, true, "") },
                            enabled = !state.memproses && o.statusValidasi != "valid",
                            modifier = Modifier.weight(1f)
                        ) { Text("Validasi") }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    if (state.bisaUbah) Button(onClick = onUbah, modifier = Modifier.weight(1f)) { Text("Ubah") }
                    if (state.bisaHapus) OutlinedButton(onClick = { konfirmasiHapus = true }, modifier = Modifier.weight(1f)) { Text("Hapus") }
                }
                if (state.terkunci && !state.adalahAdmin) {
                    Text("Observasi yang sudah valid tidak dapat diubah.", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }

    if (konfirmasiHapus) {
        DialogKonfirmasi(
            judul = "Hapus observasi",
            pesan = "Observasi beserta seluruh fotonya akan dihapus. Lanjutkan?",
            onYa = {
                konfirmasiHapus = false
                viewModel.hapus(id, onSelesaiHapus)
            },
            onBatal = { konfirmasiHapus = false }
        )
    }

    if (dialogTolak) {
        var alasan by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { dialogTolak = false },
            title = { Text("Tolak observasi") },
            text = { FormField(alasan, { alasan = it }, "Alasan penolakan (min. 5 karakter)", null, singleLine = false, minLines = 2) },
            confirmButton = {
                TextButton(onClick = {
                    dialogTolak = false
                    viewModel.validasi(id, false, alasan)
                }) { Text("Tolak") }
            },
            dismissButton = { TextButton(onClick = { dialogTolak = false }) { Text("Batal") } }
        )
    }

    fotoBaru?.let { berkas ->
        var keterangan by remember(berkas) { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { fotoBaru = null },
            title = { Text("Unggah foto") },
            text = {
                Column {
                    FotoBerkas(berkas, Modifier.fillMaxWidth().height(160.dp))
                    FormField(keterangan, { keterangan = it }, "Keterangan (opsional)", null)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.unggahFoto(id, berkas, keterangan)
                    fotoBaru = null
                }) { Text("Unggah") }
            },
            dismissButton = { TextButton(onClick = { fotoBaru = null }) { Text("Batal") } }
        )
    }

    fotoDiedit?.let { f ->
        var keterangan by remember(f) { mutableStateOf(f.keterangan ?: "") }
        AlertDialog(
            onDismissRequest = { fotoDiedit = null },
            title = { Text("Ubah keterangan foto") },
            text = { FormField(keterangan, { keterangan = it }, "Keterangan", null) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.ubahKeterangan(id, f.id, keterangan)
                    fotoDiedit = null
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton(onClick = { fotoDiedit = null }) { Text("Batal") } }
        )
    }

    fotoDihapus?.let { f ->
        DialogKonfirmasi(
            judul = "Hapus foto",
            pesan = "Foto ini akan dihapus. Lanjutkan?",
            onYa = {
                viewModel.hapusFoto(id, f.id)
                fotoDihapus = null
            },
            onBatal = { fotoDihapus = null }
        )
    }
}
