package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Observasi
import com.chan.bioobserve.modeldata.RingkasanLaporan
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.ObservasiRepositori
import com.chan.bioobserve.repositori.PetaLaporanRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BerandaUiState(
    val nama: String = "",
    val peran: String = "",
    val ringkasan: RingkasanLaporan? = null,
    val temuanTerbaru: List<Observasi> = emptyList(),
    val menunggu: Int = 0,
    val memuat: Boolean = true,
    val pesan: String? = null
)

/** Dipakai oleh Beranda Observer dan Dashboard Admin. */
class BerandaViewModel(
    private val auth: AuthRepositori,
    private val laporan: PetaLaporanRepositori,
    private val observasi: ObservasiRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(BerandaUiState())
    val uiState: StateFlow<BerandaUiState> = _uiState.asStateFlow()

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true, pesan = null) }
            val sesi = auth.muatSesi()
            _uiState.update { it.copy(nama = sesi?.pengguna?.nama ?: "", peran = sesi?.pengguna?.role ?: "") }
            laporan.ringkasan()
                .saatSukses { data, _ -> _uiState.update { it.copy(ringkasan = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            // Urutan bawaan API menampilkan observasi terbaru terlebih dahulu.
            observasi.daftar(null, null, false, 1, 2)
                .saatSukses { data, _ -> _uiState.update { it.copy(temuanTerbaru = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            if (sesi?.pengguna?.role == "admin") {
                observasi.daftar(null, "menunggu", true, 1, 1)
                    .saatSukses { _, meta -> _uiState.update { it.copy(menunggu = meta?.total ?: 0) } }
            }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }
}
