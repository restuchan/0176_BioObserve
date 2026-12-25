package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*

class KategoriRepositori(private val api: ApiService) {

    suspend fun daftar(cari: String? = null): Hasil<List<Kategori>> =
        panggilApi { api.daftarKategori(cari?.takeIf { it.isNotBlank() }) }

    suspend fun simpan(id: Int, nama: String, deskripsi: String): Hasil<Kategori> {
        val body = KategoriRequest(nama.trim(), deskripsi.trim().ifBlank { null })
        return if (id == 0) panggilApi { api.tambahKategori(body) } else panggilApi { api.ubahKategori(id, body) }
    }

    suspend fun hapus(id: Int): Hasil<Any> = panggilApi { api.hapusKategori(id) }
}
