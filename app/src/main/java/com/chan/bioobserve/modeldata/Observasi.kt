package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class Observasi(
    val id: Int = 0,
    @SerializedName("user_id") val userId: Int = 0,
    @SerializedName("nama_pengamat") val namaPengamat: String = "",
    @SerializedName("species_id") val speciesId: Int = 0,
    @SerializedName("nama_lokal") val namaLokal: String = "",
    @SerializedName("nama_ilmiah") val namaIlmiah: String = "",
    @SerializedName("category_id") val categoryId: Int = 0,
    @SerializedName("nama_kategori") val namaKategori: String = "",
    @SerializedName("location_id") val locationId: Int = 0,
    @SerializedName("nama_lokasi") val namaLokasi: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val tanggal: String = "",
    @SerializedName("jumlah_individu") val jumlahIndividu: Int = 1,
    val cuaca: String? = null,
    val catatan: String? = null,
    @SerializedName("status_validasi") val statusValidasi: String = "menunggu",
    @SerializedName("catatan_validasi") val catatanValidasi: String? = null,
    @SerializedName("jumlah_foto") val jumlahFoto: Int = 0,
    @SerializedName("foto_utama") val fotoUtama: String? = null,
    /** Hanya terisi pada endpoint detail observasi. */
    val foto: List<FotoObservasi>? = null
)

data class FotoObservasi(
    val id: Int = 0,
    @SerializedName("observation_id") val observationId: Int = 0,
    @SerializedName("path_foto") val pathFoto: String = "",
    val keterangan: String? = null,
    @SerializedName("nama_lokal") val namaLokal: String? = null,
    @SerializedName("nama_ilmiah") val namaIlmiah: String? = null,
    val tanggal: String? = null
)

data class TitikPeta(
    @SerializedName("observation_id") val observationId: Int = 0,
    val tanggal: String = "",
    @SerializedName("jumlah_individu") val jumlahIndividu: Int = 1,
    @SerializedName("status_validasi") val statusValidasi: String = "valid",
    @SerializedName("species_id") val speciesId: Int = 0,
    @SerializedName("nama_lokal") val namaLokal: String = "",
    @SerializedName("nama_ilmiah") val namaIlmiah: String = "",
    @SerializedName("category_id") val categoryId: Int = 0,
    @SerializedName("nama_kategori") val namaKategori: String = "",
    @SerializedName("location_id") val locationId: Int = 0,
    @SerializedName("nama_lokasi") val namaLokasi: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)
