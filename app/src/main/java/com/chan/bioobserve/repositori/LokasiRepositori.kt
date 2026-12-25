package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*

class LokasiRepositori(private val api: ApiService) {

    suspend fun daftar(cari: String?, halaman: Int, batas: Int = 20): Hasil<List<Lokasi>> =
        panggilApi { api.daftarLokasi(cari?.takeIf { it.isNotBlank() }, halaman, batas) }

    suspend fun detail(id: Int): Hasil<Lokasi> = panggilApi { api.detailLokasi(id) }

    suspend fun simpan(id: Int, nama: String, latitude: Double, longitude: Double, habitat: String): Hasil<Lokasi> {
        val body = LokasiRequest(nama.trim(), latitude, longitude, habitat.trim().ifBlank { null })
        return if (id == 0) panggilApi { api.tambahLokasi(body) } else panggilApi { api.ubahLokasi(id, body) }
    }

    suspend fun hapus(id: Int): Hasil<Any> = panggilApi { api.hapusLokasi(id) }
}
