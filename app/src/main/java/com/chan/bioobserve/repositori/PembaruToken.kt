package com.chan.bioobserve.repositori

import com.chan.bioobserve.util.Konfigurasi
import com.google.gson.Gson
import com.google.gson.JsonParser
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.Route

/**
 * Dipanggil OkHttp ketika server membalas 401 (access token kedaluwarsa).
 * Meminta access token baru dengan refresh token, lalu mengulang permintaan semula satu kali.
 * Bila refresh token juga tidak valid, sesi dihapus dan pengguna diarahkan ke layar Login.
 */
class PembaruToken(private val penyimpan: PenyimpanTokenSesi) : Authenticator {
    private val klienPolos = OkHttpClient()
    private val gson = Gson()

    override fun authenticate(route: Route?, response: Response): Request? {
        val dipakai = response.request.header("Authorization") ?: return null
        if (jumlahPercobaan(response) >= 2) return null
        return synchronized(this) { perbarui(response, dipakai) }
    }

    private fun perbarui(response: Response, dipakai: String): Request? {
        // Bila token sudah diperbarui oleh permintaan lain, cukup ulangi dengan token terbaru
        val terkini = penyimpan.accessTokenCache
        if (terkini != null && "Bearer $terkini" != dipakai) {
            return response.request.newBuilder().header("Authorization", "Bearer $terkini").build()
        }
        val refresh = penyimpan.refreshTokenCache ?: return akhiriSesi()
        val tokenBaru = mintaTokenBaru(refresh) ?: return akhiriSesi()
        runBlocking { penyimpan.simpanAccessToken(tokenBaru) }
        return response.request.newBuilder().header("Authorization", "Bearer $tokenBaru").build()
    }

    private fun akhiriSesi(): Request? {
        runBlocking { penyimpan.hapus() }
        penyimpan.sesiBerakhir.tryEmit(Unit)
        return null
    }

    private fun mintaTokenBaru(refresh: String): String? {
        return try {
            val badan = gson.toJson(mapOf("refresh_token" to refresh)).toRequestBody("application/json".toMediaType())
            val permintaan = Request.Builder().url(Konfigurasi.BASE_URL + "api/auth/refresh").post(badan).build()
            klienPolos.newCall(permintaan).execute().use { r ->
                if (!r.isSuccessful) {
                    null
                } else {
                    val teks = r.body?.string()
                    if (teks == null) null
                    else JsonParser.parseString(teks).asJsonObject.getAsJsonObject("data").get("access_token").asString
                }
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun jumlahPercobaan(response: Response): Int {
        var jumlah = 1
        var sebelumnya = response.priorResponse
        while (sebelumnya != null) {
            jumlah++
            sebelumnya = sebelumnya.priorResponse
        }
        return jumlah
    }
}
