package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.FotoObservasi
import com.chan.bioobserve.repositori.ObservasiRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GaleriUiState(
    val daftar: List<FotoObservasi> = emptyList(),
    val cari: String = "",
    val halaman: Int = 1,
    val totalHalaman: Int = 1,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class GaleriViewModel(private val repo: ObservasiRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(GaleriUiState())
    val uiState: StateFlow<GaleriUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            repo.daftarFoto(_uiState.value.cari, 1)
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
            repo.daftarFoto(s.cari, s.halaman + 1)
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
