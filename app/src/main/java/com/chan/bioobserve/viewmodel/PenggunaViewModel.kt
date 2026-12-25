package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Pengguna
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.PenggunaRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PenggunaUiState(
    val daftar: List<Pengguna> = emptyList(),
    val cari: String = "",
    val idSaya: Int = 0,
    val halaman: Int = 1,
    val totalHalaman: Int = 1,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class PenggunaViewModel(
    private val auth: AuthRepositori,
    private val repo: PenggunaRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(PenggunaUiState())
    val uiState: StateFlow<PenggunaUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true, idSaya = auth.muatSesi()?.pengguna?.id ?: 0) }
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

    fun ubahPeran(id: Int, peranBaru: String) {
        viewModelScope.launch {
            repo.ubahPeran(id, peranBaru)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Peran pengguna diperbarui") }
                    muat()
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }

    fun hapus(id: Int) {
        viewModelScope.launch {
            repo.hapus(id)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Pengguna dihapus") }
                    muat()
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
