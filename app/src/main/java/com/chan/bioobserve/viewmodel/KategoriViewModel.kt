package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Kategori
import com.chan.bioobserve.repositori.KategoriRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class KategoriUiState(
    val daftar: List<Kategori> = emptyList(),
    val cari: String = "",
    val memuat: Boolean = false,
    val menyimpan: Boolean = false,
    val galatNama: String? = null,
    val pesan: String? = null
)

class KategoriViewModel(private val repo: KategoriRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(KategoriUiState())
    val uiState: StateFlow<KategoriUiState> = _uiState.asStateFlow()

    fun onCariChange(v: String) = _uiState.update { it.copy(cari = v) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }
    fun bersihkanGalat() = _uiState.update { it.copy(galatNama = null) }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            repo.daftar(_uiState.value.cari)
                .saatSukses { data, _ -> _uiState.update { it.copy(daftar = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    /** id = 0 untuk tambah, selain itu ubah. */
    fun simpan(id: Int, nama: String, deskripsi: String, onSukses: () -> Unit) {
        if (nama.isBlank()) {
            _uiState.update { it.copy(galatNama = "Nama kategori wajib diisi") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(menyimpan = true) }
            repo.simpan(id, nama, deskripsi)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(menyimpan = false, galatNama = null, pesan = "Kategori berhasil disimpan") }
                    onSukses()
                    muat()
                }
                .saatGagal { g ->
                    _uiState.update { it.copy(menyimpan = false, galatNama = g.galat["nama_kategori"] ?: g.pesan) }
                }
        }
    }

    fun hapus(id: Int) {
        viewModelScope.launch {
            repo.hapus(id)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(pesan = "Kategori berhasil dihapus") }
                    muat()
                }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
