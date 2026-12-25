package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.ApiResponse
import com.chan.bioobserve.modeldata.Meta
import com.google.gson.JsonParser
import retrofit2.Response
import java.io.IOException

/** Hasil pemanggilan API: berhasil (membawa data) atau gagal (membawa pesan dan galat per kolom). */
sealed class Hasil<out T> {
    data class Sukses<T>(val data: T, val meta: Meta? = null) : Hasil<T>()
    data class Gagal(
        val pesan: String,
        val galat: Map<String, String> = emptyMap(),
        val kode: Int = 0
    ) : Hasil<Nothing>()
}

/** Membaca pesan dan galat kolom dari isi respons error: { message, data: { kolom: pesan } }. */
private fun bacaGalat(teks: String?): Pair<String, Map<String, String>> {
    if (teks.isNullOrBlank()) return "Terjadi kesalahan pada server" to emptyMap()
    return try {
        val json = JsonParser.parseString(teks).asJsonObject
        val pesan = if (json.has("message") && !json.get("message").isJsonNull) json.get("message").asString
        else "Terjadi kesalahan pada server"
        val galat = mutableMapOf<String, String>()
        if (json.has("data") && json.get("data").isJsonObject) {
            for ((kunci, nilai) in json.getAsJsonObject("data").entrySet()) {
                if (nilai.isJsonPrimitive) galat[kunci] = nilai.asString
            }
        }
        pesan to galat
    } catch (e: Exception) {
        "Terjadi kesalahan pada server" to emptyMap()
    }
}

/** Membungkus pemanggilan Retrofit menjadi Hasil, termasuk penanganan galat jaringan. */
@Suppress("UNCHECKED_CAST")
suspend fun <T> panggilApi(blok: suspend () -> Response<ApiResponse<T>>): Hasil<T> {
    return try {
        val respons = blok()
        if (respons.isSuccessful) {
            val badan = respons.body()
            Hasil.Sukses(badan?.data as T, badan?.meta)
        } else {
            val (pesan, galat) = bacaGalat(respons.errorBody()?.string())
            Hasil.Gagal(pesan, galat, respons.code())
        }
    } catch (e: IOException) {
        Hasil.Gagal("Tidak dapat terhubung ke server. Periksa koneksi internet dan alamat server.")
    } catch (e: Exception) {
        Hasil.Gagal("Terjadi kesalahan: ${e.message}")
    }
}

/** Menjalankan blok bila hasil berhasil. */
inline fun <T> Hasil<T>.saatSukses(blok: (T, Meta?) -> Unit): Hasil<T> {
    if (this is Hasil.Sukses) blok(data, meta)
    return this
}

/** Menjalankan blok bila hasil gagal. */
inline fun <T> Hasil<T>.saatGagal(blok: (Hasil.Gagal) -> Unit): Hasil<T> {
    if (this is Hasil.Gagal) blok(this)
    return this
}
