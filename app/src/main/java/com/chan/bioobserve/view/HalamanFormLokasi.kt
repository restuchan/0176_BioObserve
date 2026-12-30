package com.chan.bioobserve.view

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.util.LokasiPerangkat
import com.chan.bioobserve.view.komponen.*
import com.chan.bioobserve.viewmodel.LokasiViewModel
import com.chan.bioobserve.viewmodel.PenyediaViewModel

/** Form tambah/ubah lokasi: pilih titik di peta OpenStreetMap atau gunakan GPS. id = 0 berarti lokasi baru. */
@Composable
fun HalamanFormLokasi(
    id: Int,
    onKembali: () -> Unit,
    onSelesai: () -> Unit,
    viewModel: LokasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val konteks = LocalContext.current
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var pesanLokal by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(id) { viewModel.siapkanForm(id) }
    EfekPesan(state.pesan, snackbar) { viewModel.bersihkanPesan() }
    EfekPesan(pesanLokal, snackbar) { pesanLokal = null }

    val d = state.detail
    var nama by remember(d) { mutableStateOf(d?.namaLokasi ?: "") }
    var latitude by remember(d) { mutableStateOf(d?.latitude?.toString() ?: "") }
    var longitude by remember(d) { mutableStateOf(d?.longitude?.toString() ?: "") }
    var habitat by remember(d) { mutableStateOf(d?.tipeHabitat ?: "") }

    fun isiDariGps() {
        val titik = LokasiPerangkat.ambil(konteks)
        if (titik == null) {
            pesanLokal = "Lokasi perangkat tidak tersedia. Pilih titik pada peta."
        } else {
            latitude = "%.6f".format(titik.first)
            longitude = "%.6f".format(titik.second)
        }
    }

    val peminta = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { diberi ->
        if (diberi) isiDariGps() else pesanLokal = "Izin lokasi ditolak. Pilih titik secara manual pada peta."
    }

    Scaffold(
        topBar = { BilahAtas(if (id == 0) "Tambah Lokasi" else "Ubah Lokasi", onKembali, subjudul = "Lokasi penemuan") },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KartuBagian(judul = "Data lokasi") {
                FormField(nama, { nama = it }, "Nama lokasi", state.galat["nama_lokasi"])
                FormField(habitat, { habitat = it }, "Tipe habitat (opsional)", state.galat["tipe_habitat"])
            }
            KartuBagian(judul = "Titik koordinat") {
                Text("Sentuh peta untuk memilih titik lokasi.", style = MaterialTheme.typography.bodySmall)
                PetaPilihTitik(
                    latitude = latitude.replace(',', '.').toDoubleOrNull(),
                    longitude = longitude.replace(',', '.').toDoubleOrNull(),
                    onPilih = { la, lo ->
                        latitude = "%.6f".format(la)
                        longitude = "%.6f".format(lo)
                    },
                    modifier = Modifier.fillMaxWidth().height(260.dp).clip(MaterialTheme.shapes.medium)
                )
                OutlinedButton(
                    onClick = {
                        if (LokasiPerangkat.punyaIzin(konteks)) isiDariGps() else peminta.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Gunakan lokasi saya (GPS)") }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FormField(latitude, { latitude = it }, "Latitude", state.galat["latitude"], Modifier.weight(1f), KeyboardType.Decimal)
                    FormField(longitude, { longitude = it }, "Longitude", state.galat["longitude"], Modifier.weight(1f), KeyboardType.Decimal)
                }
            }
            Button(
                onClick = { viewModel.simpan(id, nama, latitude, longitude, habitat, onSelesai) },
                enabled = !state.menyimpan,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                if (state.menyimpan) CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp) else Text("Simpan")
            }
        }
    }
}
