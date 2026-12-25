package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*

class PetaLaporanRepositori(private val api: ApiService) {

    suspend fun titikPeta(kategoriId: Int?, spesiesId: Int?): Hasil<List<TitikPeta>> =
        panggilApi { api.titikPeta(kategoriId, spesiesId) }

    suspend fun ringkasan(): Hasil<RingkasanLaporan> = panggilApi { api.ringkasan() }

    suspend fun spesiesPerKategori(): Hasil<List<SpesiesPerKategori>> = panggilApi { api.spesiesPerKategori() }

    suspend fun observasiPerBulan(tahun: Int): Hasil<ObservasiPerBulan> = panggilApi { api.observasiPerBulan(tahun) }

    suspend fun spesiesTeratas(): Hasil<List<SpesiesTeratas>> = panggilApi { api.spesiesTeratas(10) }
}
