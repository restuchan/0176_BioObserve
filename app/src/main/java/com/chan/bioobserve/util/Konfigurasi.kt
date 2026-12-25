package com.chan.bioobserve.util

object Konfigurasi {
    /**
     * Alamat server REST API (diakhiri tanda "/").
     * - Emulator Android: 10.0.2.2 mengarah ke localhost komputer.
     * - HP fisik: ganti dengan IP laptop pada jaringan WiFi yang sama, contoh "http://192.168.1.5:3000/".
     */
    const val BASE_URL = "http://10.0.2.2:3000/"

    /** Mengubah path berkas dari API (contoh: uploads/species/x.png) menjadi URL lengkap. */
    fun urlBerkas(path: String?): String? = if (path.isNullOrBlank()) null else BASE_URL + path
}