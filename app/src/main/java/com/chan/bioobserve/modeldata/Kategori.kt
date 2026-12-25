package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class Kategori(
    val id: Int = 0,
    @SerializedName("nama_kategori") val namaKategori: String = "",
    val deskripsi: String? = null,
    @SerializedName("jumlah_spesies") val jumlahSpesies: Int? = null
)
