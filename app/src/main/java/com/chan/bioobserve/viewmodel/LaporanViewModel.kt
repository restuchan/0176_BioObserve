package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.modeldata.BulanObservasi
import com.chan.bioobserve.modeldata.RingkasanLaporan
import com.chan.bioobserve.modeldata.SpesiesPerKategori
import com.chan.bioobserve.modeldata.SpesiesTeratas
import com.chan.bioobserve.repositori.PetaLaporanRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class LaporanUiState(
    val ringkasan: RingkasanLaporan? = null,
    val perKategori: List<SpesiesPerKategori> = emptyList(),
    val perBulan: List<BulanObservasi> = emptyList(),
    val teratas: List<SpesiesTeratas> = emptyList(),
    val tahun: Int = Calendar.getInstance().get(Calendar.YEAR),
    val memuat: Boolean = false,
    val pesan: String? = null
)

class LaporanViewModel(private val repo: PetaLaporanRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(LaporanUiState())
    val uiState: StateFlow<LaporanUiState> = _uiState.asStateFlow()

    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun ubahTahun(selisih: Int) {
        _uiState.update { it.copy(tahun = it.tahun + selisih) }
        muatPerBulan()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            repo.ringkasan()
                .saatSukses { data, _ -> _uiState.update { it.copy(ringkasan = data) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
            repo.spesiesPerKategori().saatSukses { data, _ -> _uiState.update { it.copy(perKategori = data) } }
            repo.spesiesTeratas().saatSukses { data, _ -> _uiState.update { it.copy(teratas = data) } }
            repo.observasiPerBulan(_uiState.value.tahun).saatSukses { data, _ -> _uiState.update { it.copy(perBulan = data.bulan) } }
            _uiState.update { it.copy(memuat = false) }
        }
    }

    private fun muatPerBulan() {
        viewModelScope.launch {
            repo.observasiPerBulan(_uiState.value.tahun)
                .saatSukses { data, _ -> _uiState.update { it.copy(perBulan = data.bulan) } }
                .saatGagal { g -> _uiState.update { it.copy(pesan = g.pesan) } }
        }
    }
}
