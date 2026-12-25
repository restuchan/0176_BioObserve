package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Observasi
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.ObservasiRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

data class DetailObservasiUiState(
    val observasi: Observasi? = null,
    val userId: Int = 0,
    val adalahAdmin: Boolean = false,
    val memuat: Boolean = true,
    val memproses: Boolean = false,
    val pesan: String? = null
) {
    val pemilik: Boolean get() = observasi != null && observasi.userId == userId
    val terkunci: Boolean get() = observasi?.statusValidasi == "valid"
    /** Observer pemilik boleh mengubah selama observasi belum valid. */
    val bisaUbah: Boolean get() = pemilik && !adalahAdmin && !terkunci
    val bisaHapus: Boolean get() = adalahAdmin || (pemilik && !terkunci)
}

class DetailObservasiViewModel(
    private val auth: AuthRepositori,
    private val repo: ObservasiRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(DetailObservasiUiState())
    val uiState: StateFlow<DetailObservasiUiState> = _uiState.asStateFlow()

    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun muat(id: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            val sesi = auth.muatSesi()
            _uiState.update { it.copy(userId = sesi?.pengguna?.id ?: 0, adalahAdmin = sesi?.pengguna?.role == "admin") }
            repo.detail(id)
                .saatSukses { data, _ -> _uiState.update { it.copy(observasi = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun hapus(id: Int, onSukses: () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(memproses = true) }
            repo.hapus(id)
                .saatSukses { _, _ -> onSukses() }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memproses = false) }
        }
    }

    fun validasi(id: Int, valid: Boolean, alasan: String) {
        if (!valid && alasan.trim().length < 5) {
            _uiState.update { it.copy(pesan = "Alasan penolakan minimal 5 karakter") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(memproses = true) }
            repo.validasi(id, valid, alasan)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = if (valid) "Observasi divalidasi" else "Observasi ditolak") }
                    muat(id)
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memproses = false) }
        }
    }

    fun unggahFoto(id: Int, berkas: File, keterangan: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(memproses = true) }
            repo.unggahFoto(id, listOf(berkas), keterangan)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Foto berhasil diunggah") }
                    muat(id)
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memproses = false) }
        }
    }

    fun ubahKeterangan(idObservasi: Int, idFoto: Int, keterangan: String) {
        viewModelScope.launch {
            repo.ubahKeterangan(idFoto, keterangan)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Keterangan foto diperbarui") }
                    muat(idObservasi)
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }

    fun hapusFoto(idObservasi: Int, idFoto: Int) {
        viewModelScope.launch {
            repo.hapusFoto(idFoto)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Foto dihapus") }
                    muat(idObservasi)
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
