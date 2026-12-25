package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class Spesies(
    val id: Int = 0,
    @SerializedName("category_id") val categoryId: Int = 0,
    @SerializedName("nama_kategori") val namaKategori: String = "",
    @SerializedName("nama_lokal") val namaLokal: String = "",
    @SerializedName("nama_ilmiah") val namaIlmiah: String = "",
    val famili: String? = null,
    @SerializedName("status_konservasi") val statusKonservasi: String = "NE",
    val deskripsi: String? = null,
    @SerializedName("foto_referensi") val fotoReferensi: String? = null,
    @SerializedName("jumlah_observasi_valid") val jumlahObservasiValid: Int = 0
)
