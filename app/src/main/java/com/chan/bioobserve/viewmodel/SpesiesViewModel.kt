package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Kategori
import com.chan.bioobserve.modeldata.Spesies
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.KategoriRepositori
import com.chan.bioobserve.repositori.SpesiesRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import com.chan.bioobserve.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

data class SpesiesUiState(
    val detail: Spesies? = null,
    val kategori: List<Kategori> = emptyList(),
    val adalahAdmin: Boolean = false,
    val memuat: Boolean = false,
    val menyimpan: Boolean = false,
    val galat: Map<String, String> = emptyMap(),
    val pesan: String? = null
)

/** Dipakai oleh halaman detail dan form spesies. */
class SpesiesViewModel(
    private val auth: AuthRepositori,
    private val spesies: SpesiesRepositori,
    private val kategori: KategoriRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(SpesiesUiState())
    val uiState: StateFlow<SpesiesUiState> = _uiState.asStateFlow()

    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    /** id = 0 untuk spesies baru (hanya memuat daftar kategori). */
    fun siapkan(id: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true, adalahAdmin = auth.muatSesi()?.pengguna?.role == "admin") }
            kategori.daftar().saatSukses { data, _ -> _uiState.update { it.copy(kategori = data) } }
            if (id != 0) {
                spesies.detail(id)
                    .saatSukses { data, _ -> _uiState.update { it.copy(detail = data) } }
                    .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun simpan(
        id: Int, kategoriId: Int?, namaLokal: String, namaIlmiah: String, famili: String,
        status: String, deskripsi: String, foto: File?, onSukses: () -> Unit
    ) {
        val galat = mutableMapOf<String, String>()
        if (kategoriId == null) galat["category_id"] = "Kategori wajib dipilih"
        Validators.wajib(namaLokal, "Nama lokal")?.let { galat["nama_lokal"] = it }
        Validators.wajib(namaIlmiah, "Nama ilmiah")?.let { galat["nama_ilmiah"] = it }
        if (galat.isNotEmpty() || kategoriId == null) {
            _uiState.update { it.copy(galat = galat) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(menyimpan = true, galat = emptyMap()) }
            spesies.simpan(id, kategoriId, namaLokal, namaIlmiah, famili, status, deskripsi, foto)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(menyimpan = false) }
                    onSukses()
                }
                .saatGagal { g -> _uiState.update { it.copy(menyimpan = false, galat = g.galat, pesan = g.pesan) } }
        }
    }

    fun hapus(id: Int, onSukses: () -> Unit) {
        viewModelScope.launch {
            spesies.hapus(id)
                .saatSukses { _, _ -> onSukses() }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
