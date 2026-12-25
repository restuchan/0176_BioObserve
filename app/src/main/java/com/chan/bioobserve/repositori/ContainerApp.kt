package com.chan.bioobserve.repositori

import android.app.Application
import android.content.Context

/** Menyediakan seluruh repositori (dependency injection sederhana tanpa library). */
class ContainerApp(context: Context) {
    val penyimpan = PenyimpanTokenSesi(context)
    private val api: ApiService = KlienApi.buat(penyimpan)

    val authRepositori = AuthRepositori(api, penyimpan)
    val penggunaRepositori = PenggunaRepositori(api, penyimpan)
    val kategoriRepositori = KategoriRepositori(api)
    val spesiesRepositori = SpesiesRepositori(api)
    val lokasiRepositori = LokasiRepositori(api)
    val observasiRepositori = ObservasiRepositori(api)
    val petaLaporanRepositori = PetaLaporanRepositori(api)
}

class AplikasiBioObserve : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp(this)
    }
}
