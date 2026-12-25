package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Lokasi
import com.chan.bioobserve.modeldata.Spesies
import com.chan.bioobserve.repositori.LokasiRepositori
import com.chan.bioobserve.repositori.ObservasiRepositori
import com.chan.bioobserve.repositori.SpesiesRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import com.chan.bioobserve.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class FormObservasiUiState(
    val daftarSpesies: List<Spesies> = emptyList(),
    val daftarLokasi: List<Lokasi> = emptyList(),
    val speciesId: Int? = null,
    val locationId: Int? = null,
    val tanggal: String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()),
    val jumlah: String = "1",
    val cuaca: String = "",
    val catatan: String = "",
    val galat: Map<String, String> = emptyMap(),
    val memuat: Boolean = false,
    val menyimpan: Boolean = false,
    val pesan: String? = null
)

class FormObservasiViewModel(
    private val observasi: ObservasiRepositori,
    private val spesies: SpesiesRepositori,
    private val lokasi: LokasiRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormObservasiUiState())
    val uiState: StateFlow<FormObservasiUiState> = _uiState.asStateFlow()

    fun onSpesies(id: Int) = _uiState.update { it.copy(speciesId = id, galat = it.galat - "species_id") }
    fun onLokasi(id: Int) = _uiState.update { it.copy(locationId = id, galat = it.galat - "location_id") }
    fun onTanggal(v: String) = _uiState.update { it.copy(tanggal = v, galat = it.galat - "tanggal") }
    fun onJumlah(v: String) = _uiState.update { it.copy(jumlah = v, galat = it.galat - "jumlah_individu") }
    fun onCuaca(v: String) = _uiState.update { it.copy(cuaca = v) }
    fun onCatatan(v: String) = _uiState.update { it.copy(catatan = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    /** Memuat pilihan spesies dan lokasi; bila id != 0 juga mengisi form dari observasi yang diubah. */
    fun siapkan(id: Int, muatDetail: Boolean) {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            spesies.daftar(null, null, null, 1, 100)
                .saatSukses { data, _ -> _uiState.update { it.copy(daftarSpesies = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            lokasi.daftar(null, 1, 100)
                .saatSukses { data, _ -> _uiState.update { it.copy(daftarLokasi = data) } }
            if (id != 0 && muatDetail) {
                observasi.detail(id).saatSukses { o, _ ->
                    _uiState.update {
                        it.copy(
                            speciesId = o.speciesId, locationId = o.locationId, tanggal = o.tanggal.take(10),
                            jumlah = o.jumlahIndividu.toString(), cuaca = o.cuaca ?: "", catatan = o.catatan ?: ""
                        )
                    }
                }
            }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun simpan(id: Int, onSukses: (idObservasi: Int) -> Unit) {
        val s = _uiState.value
        val galat = mutableMapOf<String, String>()
        if (s.speciesId == null) galat["species_id"] = "Spesies wajib dipilih"
        if (s.locationId == null) galat["location_id"] = "Lokasi wajib dipilih"
        Validators.jumlahIndividu(s.jumlah)?.let { galat["jumlah_individu"] = it }
        if (galat.isNotEmpty() || s.speciesId == null || s.locationId == null) {
            _uiState.update { it.copy(galat = galat) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(menyimpan = true, galat = emptyMap()) }
            observasi.simpan(id, s.speciesId, s.locationId, s.tanggal, s.jumlah.trim().toInt(), s.cuaca, s.catatan)
                .saatSukses { data, _ ->
                    _uiState.update { it.copy(menyimpan = false) }
                    onSukses(data.id)
                }
                .saatGagal { g -> _uiState.update { it.copy(menyimpan = false, galat = g.galat, pesan = g.pesan) } }
        }
    }
}
