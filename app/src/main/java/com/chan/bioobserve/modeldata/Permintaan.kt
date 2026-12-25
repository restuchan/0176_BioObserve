package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String,
    @SerializedName("confirm_password") val confirmPassword: String
)

data class LoginRequest(val email: String, val password: String)

data class RefreshRequest(@SerializedName("refresh_token") val refreshToken: String)

data class KategoriRequest(
    @SerializedName("nama_kategori") val namaKategori: String,
    val deskripsi: String?
)

data class LokasiRequest(
    @SerializedName("nama_lokasi") val namaLokasi: String,
    val latitude: Double,
    val longitude: Double,
    @SerializedName("tipe_habitat") val tipeHabitat: String?
)

data class ObservasiRequest(
    @SerializedName("species_id") val speciesId: Int,
    @SerializedName("location_id") val locationId: Int,
    val tanggal: String,
    @SerializedName("jumlah_individu") val jumlahIndividu: Int,
    val cuaca: String?,
    val catatan: String?
)

data class ValidasiRequest(
    val status: String,
    @SerializedName("catatan_validasi") val catatanValidasi: String?
)

data class PeranRequest(val role: String)

data class KeteranganRequest(val keterangan: String?)
