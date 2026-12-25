package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.Kategori
import com.chan.bioobserve.modeldata.TitikPeta
import com.chan.bioobserve.repositori.KategoriRepositori
import com.chan.bioobserve.repositori.PetaLaporanRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PetaUiState(
    val titik: List<TitikPeta> = emptyList(),
    val kategori: List<Kategori> = emptyList(),
    val kategoriId: Int? = null,
    val terpilih: TitikPeta? = null,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class PetaViewModel(
    private val peta: PetaLaporanRepositori,
    private val kategori: KategoriRepositori
) : ViewModel() {
    private val _uiState = MutableStateFlow(PetaUiState())
    val uiState: StateFlow<PetaUiState> = _uiState.asStateFlow()

    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }
    fun pilihTitik(titik: TitikPeta?) = _uiState.update { it.copy(terpilih = titik) }

    fun pilihKategori(id: Int?) {
        _uiState.update { it.copy(kategoriId = id, terpilih = null) }
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            if (_uiState.value.kategori.isEmpty()) {
                kategori.daftar().saatSukses { data, _ -> _uiState.update { it.copy(kategori = data) } }
            }
            peta.titikPeta(_uiState.value.kategoriId, null)
                .saatSukses { data, _ -> _uiState.update { it.copy(titik = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }
}
