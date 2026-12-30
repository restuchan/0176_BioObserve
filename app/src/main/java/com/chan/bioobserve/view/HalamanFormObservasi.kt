package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.DAFTAR_CUACA
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.FormObservasiViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Form tambah/ubah observasi (Observer). id = 0 berarti observasi baru. */
@Composable
fun HalamanFormObservasi(
    id: Int,
    onKembali: () -> Unit,
    onTambahLokasi: () -> Unit,
    onSelesai: (idObservasi: Int) -> Unit,
    viewModel: FormObservasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(id) { if (id != 0) viewModel.siapkan(id, true) }
    SaatLanjut { viewModel.siapkan(id, false) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }

    Scaffold(
        topBar = { BilahAtas(if (id == 0) "Tambah Observasi" else "Ubah Observasi", onKembali, subjudul = "Catat temuanmu") },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (state.memuat) Memuat()
            KartuBagian(judul = "Temuan") {
                PilihanDropdown(
                    label = "Spesies",
                    pilihan = state.daftarSpesies.map { it.id.toString() to "${it.namaLokal} (${it.namaIlmiah})" },
                    nilaiTerpilih = state.speciesId?.toString(),
                    onPilih = { it.toIntOrNull()?.let(viewModel::onSpesies) },
                    error = state.galat["species_id"]
                )
                PilihanDropdown(
                    label = "Lokasi",
                    pilihan = state.daftarLokasi.map { it.id.toString() to it.namaLokasi },
                    nilaiTerpilih = state.locationId?.toString(),
                    onPilih = { it.toIntOrNull()?.let(viewModel::onLokasi) },
                    error = state.galat["location_id"]
                )
                OutlinedButton(onClick = onTambahLokasi, modifier = Modifier.fillMaxWidth()) { Text("Tambah lokasi baru") }
            }
            KartuBagian(judul = "Waktu dan kondisi") {
                FieldTanggal("Tanggal", state.tanggal, viewModel::onTanggal, state.galat["tanggal"])
                FormField(
                    state.jumlah, viewModel::onJumlah, "Jumlah individu", state.galat["jumlah_individu"],
                    keyboardType = KeyboardType.Number
                )
                PilihanDropdown(
                    label = "Cuaca",
                    pilihan = listOf("" to "Tidak dipilih") + DAFTAR_CUACA.map { it to it },
                    nilaiTerpilih = state.cuaca,
                    onPilih = viewModel::onCuaca,
                    error = state.galat["cuaca"]
                )
                FormField(state.catatan, viewModel::onCatatan, "Catatan (opsional)", state.galat["catatan"], singleLine = false, minLines = 3)
            }
            Button(
                onClick = { viewModel.simpan(id, onSelesai) },
                enabled = !state.menyimpan,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Simpan")
            }
        }
    }
}
