package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*
import com.chan.bioobserve.util.keBagianMultipart
import com.chan.bioobserve.util.keBody
import java.io.File

class SpesiesRepositori(private val api: ApiService) {

    suspend fun daftar(cari: String?, kategoriId: Int?, status: String?, halaman: Int, batas: Int = 20): Hasil<List<Spesies>> =
        panggilApi { api.daftarSpesies(cari?.takeIf { it.isNotBlank() }, kategoriId, status, halaman, batas) }

    suspend fun detail(id: Int): Hasil<Spesies> = panggilApi { api.detailSpesies(id) }

    /** id = 0 berarti tambah spesies baru, selain itu ubah spesies. */
    suspend fun simpan(
        id: Int, kategoriId: Int, namaLokal: String, namaIlmiah: String, famili: String,
        status: String, deskripsi: String, foto: File?
    ): Hasil<Spesies> {
        val data = mapOf(
            "category_id" to kategoriId.toString().keBody(),
            "nama_lokal" to namaLokal.trim().keBody(),
            "nama_ilmiah" to namaIlmiah.trim().keBody(),
            "famili" to famili.trim().keBody(),
            "status_konservasi" to status.keBody(),
            "deskripsi" to deskripsi.trim().keBody()
        )
        val bagianFoto = foto?.keBagianMultipart("foto_referensi")
        return if (id == 0) panggilApi { api.tambahSpesies(data, bagianFoto) }
        else panggilApi { api.ubahSpesies(id, data, bagianFoto) }
    }

    suspend fun hapus(id: Int): Hasil<Any> = panggilApi { api.hapusSpesies(id) }
}
