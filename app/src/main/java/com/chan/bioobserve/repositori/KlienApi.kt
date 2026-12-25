package com.chan.bioobserve.repositori

import com.chan.bioobserve.util.Konfigurasi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object KlienApi {
    fun buat(penyimpan: PenyimpanTokenSesi): ApiService {
        val klien = OkHttpClient.Builder()
            .addInterceptor { rantai ->
                val asli = rantai.request()
                val token = penyimpan.accessTokenCache
                val permintaan = if (token != null && asli.header("Authorization") == null) {
                    asli.newBuilder().header("Authorization", "Bearer $token").build()
                } else asli
                rantai.proceed(permintaan)
            }
            .authenticator(PembaruToken(penyimpan))
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(Konfigurasi.BASE_URL)
            .client(klien)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
