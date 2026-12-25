package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class StatusObservasi(val menunggu: Int = 0, val valid: Int = 0, val ditolak: Int = 0)

data class RingkasanLaporan(
    @SerializedName("total_spesies") val totalSpesies: Int = 0,
    @SerializedName("total_observasi") val totalObservasi: Int = 0,
    @SerializedName("total_individu") val totalIndividu: Int = 0,
    @SerializedName("total_lokasi") val totalLokasi: Int = 0,
    @SerializedName("per_status") val perStatus: StatusObservasi? = null
)

data class SpesiesPerKategori(
    @SerializedName("category_id") val categoryId: Int = 0,
    @SerializedName("nama_kategori") val namaKategori: String = "",
    @SerializedName("jumlah_spesies") val jumlahSpesies: Int = 0
)

data class BulanObservasi(
    val bulan: Int = 1,
    @SerializedName("jumlah_observasi") val jumlahObservasi: Int = 0,
    @SerializedName("jumlah_individu") val jumlahIndividu: Int = 0
)

data class ObservasiPerBulan(val tahun: Int = 0, val bulan: List<BulanObservasi> = emptyList())

data class SpesiesTeratas(
    @SerializedName("species_id") val speciesId: Int = 0,
    @SerializedName("nama_lokal") val namaLokal: String = "",
    @SerializedName("nama_ilmiah") val namaIlmiah: String = "",
    @SerializedName("jumlah_observasi") val jumlahObservasi: Int = 0,
    @SerializedName("jumlah_individu") val jumlahIndividu: Int = 0
)
