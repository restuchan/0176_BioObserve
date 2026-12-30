package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.DAFTAR_STATUS_KONSERVASI
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.SpesiesViewModel
import java.io.File

/** Form tambah/ubah spesies (Admin). id = 0 berarti spesies baru. */
@Composable
fun HalamanFormSpesies(
    id: Int,
    onKembali: () -> Unit,
    onSelesai: () -> Unit,
    viewModel: SpesiesViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(id) { viewModel.siapkan(id) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    val d = state.detail
    var kategoriId by remember(d) { mutableStateOf(d?.categoryId) }
    var namaLokal by remember(d) { mutableStateOf(d?.namaLokal ?: "") }
    var namaIlmiah by remember(d) { mutableStateOf(d?.namaIlmiah ?: "") }
    var famili by remember(d) { mutableStateOf(d?.famili ?: "") }
    var status by remember(d) { mutableStateOf(d?.statusKonservasi ?: "NE") }
    var deskripsi by remember(d) { mutableStateOf(d?.deskripsi ?: "") }
    var foto by remember { mutableStateOf<File?>(null) }
    var dialogFoto by remember { mutableStateOf(false) }

    PemilihFotoDialog(tampil = dialogFoto, onTutup = { dialogFoto = false }, onFoto = { foto = it })

    Scaffold(
        topBar = { BilahAtas(if (id == 0) "Tambah Spesies" else "Ubah Spesies", onKembali, subjudul = "Katalog") },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KartuBagian(judul = "Informasi spesies") {
                PilihanDropdown(
                    label = "Kategori",
                    pilihan = state.kategori.map { it.id.toString() to it.namaKategori },
                    nilaiTerpilih = kategoriId?.toString(),
                    onPilih = { kategoriId = it.toIntOrNull() },
                    error = state.galat["category_id"]
                )
                FormField(namaLokal, { namaLokal = it }, "Nama lokal", state.galat["nama_lokal"])
                FormField(namaIlmiah, { namaIlmiah = it }, "Nama ilmiah", state.galat["nama_ilmiah"])
                FormField(famili, { famili = it }, "Famili", state.galat["famili"])
                PilihanDropdown(
                    label = "Status konservasi",
                    pilihan = DAFTAR_STATUS_KONSERVASI,
                    nilaiTerpilih = status,
                    onPilih = { status = it }
                )
                FormField(deskripsi, { deskripsi = it }, "Deskripsi", null, singleLine = false, minLines = 3)
            }
            KartuBagian(judul = "Foto referensi") {
                val berkas = foto
                if (berkas != null) FotoBerkas(berkas, Modifier.fillMaxWidth().height(180.dp))
                else FotoUrl(d?.fotoReferensi, Modifier.fillMaxWidth().height(180.dp))
                OutlinedButton(onClick = { dialogFoto = true }, modifier = Modifier.fillMaxWidth()) { Text("Pilih foto referensi") }
            }
            Button(
                onClick = {
                    viewModel.simpan(id, kategoriId, namaLokal, namaIlmiah, famili, status, deskripsi, foto, onSelesai)
                },
                enabled = !state.menyimpan,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Simpan")
            }
        }
    }
}
