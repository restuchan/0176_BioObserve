package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Observasi
import com.chan.bioobserve.repositori.ObservasiRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DaftarObservasiUiState(
    val daftar: List<Observasi> = emptyList(),
    val cari: String = "",
    val status: String? = null,
    val antrian: Boolean = false,
    val halaman: Int = 1,
    val totalHalaman: Int = 1,
    val total: Int = 0,
    val memuat: Boolean = false,
    val pesan: String? = null
)

/** Daftar observasi. Mode antrian = observasi berstatus menunggu, terlama dahulu (untuk validasi Admin). */
class DaftarObservasiViewModel(private val repo: ObservasiRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(DaftarObservasiUiState())
    val uiState: StateFlow<DaftarObservasiUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun atur(antrian: Boolean) {
        _uiState.update { it.copy(antrian = antrian) }
        muat()
    }

    fun pilihStatus(status: String?) {
        _uiState.update { it.copy(status = status) }
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            val s = _uiState.value
            repo.daftar(s.cari, if (s.antrian) "menunggu" else s.status, s.antrian, 1)
                .saatSukses { data, meta ->
                    _uiState.update {
                        it.copy(daftar = data, halaman = 1, totalHalaman = meta?.totalPages ?: 1, total = meta?.total ?: data.size)
                    }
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
            repo.daftar(s.cari, if (s.antrian) "menunggu" else s.status, s.antrian, s.halaman + 1)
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
