package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*
import com.chan.bioobserve.util.keBagianMultipart
import com.chan.bioobserve.util.keBody
import java.io.File

class PenggunaRepositori(private val api: ApiService, private val penyimpan: PenyimpanTokenSesi) {

    suspend fun profil(): Hasil<Pengguna> = panggilApi { api.profil() }

    suspend fun ubahProfil(nama: String, foto: File?): Hasil<Pengguna> {
        val hasil = panggilApi { api.ubahProfil(nama.trim().keBody(), foto?.keBagianMultipart("foto_profil")) }
        if (hasil is Hasil.Sukses) penyimpan.perbaruiPengguna(hasil.data)
        return hasil
    }

    suspend fun daftar(cari: String?, halaman: Int): Hasil<List<Pengguna>> =
        panggilApi { api.daftarPengguna(cari?.takeIf { it.isNotBlank() }, halaman, 20) }

    suspend fun ubahPeran(id: Int, peran: String): Hasil<Pengguna> =
        panggilApi { api.ubahPeran(id, PeranRequest(peran)) }

    suspend fun hapus(id: Int): Hasil<Any> = panggilApi { api.hapusPengguna(id) }
}
