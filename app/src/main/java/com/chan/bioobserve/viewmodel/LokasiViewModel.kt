package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Lokasi
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.LokasiRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import com.chan.bioobserve.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LokasiUiState(
    val daftar: List<Lokasi> = emptyList(),
    val cari: String = "",
    val halaman: Int = 1,
    val totalHalaman: Int = 1,
    val adalahAdmin: Boolean = false,
    val detail: Lokasi? = null,
    val memuat: Boolean = false,
    val menyimpan: Boolean = false,
    val galat: Map<String, String> = emptyMap(),
    val pesan: String? = null
)

/** Dipakai oleh daftar lokasi dan form lokasi. */
class LokasiViewModel(
    private val auth: AuthRepositori,
    private val repo: LokasiRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(LokasiUiState())
    val uiState: StateFlow<LokasiUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true, adalahAdmin = auth.muatSesi()?.pengguna?.role == "admin") }
            repo.daftar(_uiState.value.cari, 1)
                .saatSukses { data, meta ->
                    _uiState.update { it.copy(daftar = data, halaman = 1, totalHalaman = meta?.totalPages ?: 1) }
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun muatLagi() {
        val s = _uiState.value
        if (s.memuat || s.halaman >= s.totalHalaman) return
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            repo.daftar(s.cari, s.halaman + 1)
                .saatSukses { data, meta ->
                    _uiState.update {
                        it.copy(daftar = it.daftar + data, halaman = s.halaman + 1, totalHalaman = meta?.totalPages ?: it.totalHalaman)
                    }
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    /** Memuat data lokasi yang akan diubah (id = 0 berarti lokasi baru). */
    fun siapkanForm(id: Int) {
        if (id == 0) return
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            repo.detail(id)
                .saatSukses { data, _ -> _uiState.update { it.copy(detail = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun simpan(id: Int, nama: String, latitude: String, longitude: String, habitat: String, onSukses: () -> Unit) {
        val galat = mutableMapOf<String, String>()
        Validators.wajib(nama, "Nama lokasi")?.let { galat["nama_lokasi"] = it }
        Validators.latitude(latitude)?.let { galat["latitude"] = it }
        Validators.longitude(longitude)?.let { galat["longitude"] = it }
        if (galat.isNotEmpty()) {
            _uiState.update { it.copy(galat = galat) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(menyimpan = true, galat = emptyMap()) }
            val lat = latitude.trim().replace(',', '.').toDouble()
            val lon = longitude.trim().replace(',', '.').toDouble()
            repo.simpan(id, nama, lat, lon, habitat)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(menyimpan = false) }
                    onSukses()
                }
                .saatGagal { g -> _uiState.update { it.copy(menyimpan = false, galat = g.galat, pesan = g.pesan) } }
        }
    }

    fun hapus(id: Int) {
        viewModelScope.launch {
            repo.hapus(id)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Lokasi berhasil dihapus") }
                    muat()
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
