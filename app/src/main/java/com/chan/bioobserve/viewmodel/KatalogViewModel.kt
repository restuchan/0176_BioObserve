package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Kategori
import com.chan.bioobserve.modeldata.Spesies
import com.chan.bioobserve.repositori.KategoriRepositori
import com.chan.bioobserve.repositori.SpesiesRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class KatalogUiState(
    val daftar: List<Spesies> = emptyList(),
    val kategori: List<Kategori> = emptyList(),
    val cari: String = "",
    val kategoriId: Int? = null,
    val status: String? = null,
    val halaman: Int = 1,
    val totalHalaman: Int = 1,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class KatalogViewModel(
    private val spesies: SpesiesRepositori,
    private val kategori: KategoriRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(KatalogUiState())
    val uiState: StateFlow<KatalogUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun pilihKategori(id: Int?) {
        _uiState.update { it.copy(kategoriId = id) }
        muat()
    }

    fun pilihStatus(status: String?) {
        _uiState.update { it.copy(status = status) }
        muat()
    }

    /** Memuat halaman pertama (menghapus hasil sebelumnya). */
    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            if (_uiState.value.kategori.isEmpty()) {
                kategori.daftar().saatSukses { data, _ -> _uiState.update { it.copy(kategori = data) } }
            }
            val s = _uiState.value
            spesies.daftar(s.cari, s.kategoriId, s.status, 1)
                .saatSukses { data, meta ->
                    _uiState.update { it.copy(daftar = data, halaman = 1, totalHalaman = meta?.totalPages ?: 1) }
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    /** Menambahkan halaman berikutnya ke daftar. */
    fun muatLagi() {
        val s = _uiState.value
        if (s.memuat || s.halaman >= s.totalHalaman) return
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            spesies.daftar(s.cari, s.kategoriId, s.status, s.halaman + 1)
                .saatSukses { data, meta ->
                    _uiState.update {
                        it.copy(daftar = it.daftar + data, halaman = s.halaman + 1, totalHalaman = meta?.totalPages ?: it.totalHalaman)
                    }
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }
}
