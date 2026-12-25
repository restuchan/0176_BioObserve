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
import java.io.File

data class ProfilUiState(
    val profil: Pengguna? = null,
    val nama: String = "",
    val fotoBaru: File? = null,
    val namaError: String? = null,
    val memuat: Boolean = true,
    val menyimpan: Boolean = false,
    val pesan: String? = null
)

class ProfilViewModel(
    private val auth: AuthRepositori,
    private val pengguna: PenggunaRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfilUiState())
    val uiState: StateFlow<ProfilUiState> = _uiState.asStateFlow()

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            pengguna.profil()
                .saatSukses { data, _ -> _uiState.update { it.copy(profil = data, nama = data.nama, fotoBaru = null) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    fun onNamaChange(v: String) = _uiState.update { it.copy(nama = v, namaError = null) }
    fun pilihFoto(berkas: File) = _uiState.update { it.copy(fotoBaru = berkas) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun simpan() {
        val s = _uiState.value
        val galat = com.chan.bioobserve.util.Validators.name(s.nama)
        if (galat != null) {
            _uiState.update { it.copy(namaError = galat) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(menyimpan = true) }
            pengguna.ubahProfil(s.nama, s.fotoBaru)
                .saatSukses { data, _ ->
                    _uiState.update { it.copy(profil = data, nama = data.nama, fotoBaru = null, pesan = "Profil berhasil diperbarui") }
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan, namaError = g.galat["nama"]) } }
            _uiState.update { it.copy(menyimpan = false) }
        }
    }

    fun logout(selesai: () -> Unit) {
        viewModelScope.launch {
            auth.logout()
            selesai()
        }
    }
}
