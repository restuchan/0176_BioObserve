package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*
import com.chan.bioobserve.util.keBagianMultipart
import com.chan.bioobserve.util.keBody
import java.io.File

class ObservasiRepositori(private val api: ApiService) {

    /** Filter kosong tidak dikirim ke server. */
    suspend fun daftar(
        cari: String?, status: String?, urutLama: Boolean, halaman: Int, batas: Int = 20
    ): Hasil<List<Observasi>> {
        val filter = mutableMapOf("page" to halaman.toString(), "limit" to batas.toString())
        if (!cari.isNullOrBlank()) filter["search"] = cari
        if (!status.isNullOrBlank()) filter["status"] = status
        if (urutLama) filter["order"] = "asc"
        return panggilApi { api.daftarObservasi(filter) }
    }

    suspend fun detail(id: Int): Hasil<Observasi> = panggilApi { api.detailObservasi(id) }

    suspend fun simpan(
        id: Int, speciesId: Int, locationId: Int, tanggal: String, jumlah: Int, cuaca: String, catatan: String
    ): Hasil<Observasi> {
        val body = ObservasiRequest(speciesId, locationId, tanggal, jumlah, cuaca.ifBlank { null }, catatan.trim().ifBlank { null })
        return if (id == 0) panggilApi { api.tambahObservasi(body) } else panggilApi { api.ubahObservasi(id, body) }
    }

    suspend fun hapus(id: Int): Hasil<Any> = panggilApi { api.hapusObservasi(id) }

    suspend fun validasi(id: Int, valid: Boolean, alasan: String): Hasil<Observasi> =
        panggilApi { api.validasiObservasi(id, ValidasiRequest(if (valid) "valid" else "ditolak", alasan.trim().ifBlank { null })) }

    // ---------- Foto
    suspend fun unggahFoto(id: Int, berkas: List<File>, keterangan: String): Hasil<List<FotoObservasi>> {
        val bagian = berkas.map { it.keBagianMultipart("foto") }
        return panggilApi { api.unggahFoto(id, keterangan.trim().keBody(), bagian) }
    }

    suspend fun daftarFoto(cari: String?, halaman: Int): Hasil<List<FotoObservasi>> =
        panggilApi { api.daftarFoto(cari?.takeIf { it.isNotBlank() }, halaman, 20) }

    suspend fun ubahKeterangan(id: Int, keterangan: String): Hasil<FotoObservasi> =
        panggilApi { api.ubahKeteranganFoto(id, KeteranganRequest(keterangan.trim().ifBlank { null })) }

    suspend fun hapusFoto(id: Int): Hasil<Any> = panggilApi { api.hapusFoto(id) }
}
