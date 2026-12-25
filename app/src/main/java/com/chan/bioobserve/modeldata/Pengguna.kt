package com.chan.bioobserve.modeldata

import com.google.gson.annotations.SerializedName

data class Pengguna(
    val id: Int = 0,
    val nama: String = "",
    val email: String = "",
    val role: String = "observer",
    @SerializedName("foto_profil") val fotoProfil: String? = null,
    @SerializedName("jumlah_observasi") val jumlahObservasi: Int? = null
)

data class DataLogin(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("refresh_token") val refreshToken: String,
    val user: Pengguna
)

/** Sesi login yang disimpan di DataStore. */
data class Sesi(
    val accessToken: String,
    val refreshToken: String,
    val pengguna: Pengguna
)
