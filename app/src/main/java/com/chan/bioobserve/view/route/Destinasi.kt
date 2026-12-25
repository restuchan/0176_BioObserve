package com.chan.bioobserve.view.route

/** Daftar rute (destinasi) navigasi aplikasi. */
object Destinasi {
    const val ARG_ID = "id"

    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"

    const val BERANDA = "beranda"
    const val DASHBOARD = "dashboard"
    const val KATALOG = "katalog"
    const val DETAIL_SPESIES = "spesies/{id}"
    const val FORM_SPESIES = "form_spesies/{id}"
    const val KATEGORI = "kategori"

    const val DAFTAR_OBSERVASI = "observasi"
    const val ANTRIAN_VALIDASI = "validasi"
    const val DETAIL_OBSERVASI = "observasi/{id}"
    const val FORM_OBSERVASI = "form_observasi/{id}"
    const val GALERI = "galeri"

    const val DAFTAR_LOKASI = "lokasi"
    const val FORM_LOKASI = "form_lokasi/{id}"

    const val PETA = "peta"
    const val LAPORAN = "laporan"
    const val PENGGUNA = "pengguna"
    const val PROFIL = "profil"

    fun detailSpesies(id: Int) = "spesies/$id"
    fun formSpesies(id: Int = 0) = "form_spesies/$id"
    fun detailObservasi(id: Int) = "observasi/$id"
    fun formObservasi(id: Int = 0) = "form_observasi/$id"
    fun formLokasi(id: Int = 0) = "form_lokasi/$id"
}
