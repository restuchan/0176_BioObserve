package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class Lokasi(
    val id: Int = 0,
    @SerializedName("nama_lokasi") val namaLokasi: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    @SerializedName("tipe_habitat") val tipeHabitat: String? = null
)
