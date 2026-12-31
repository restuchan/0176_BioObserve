package com.chan.bioobserve.ui.theme

import androidx.compose.ui.graphics.Color

// Palet hijau alam untuk layar lama dan tema aplikasi dasar.
val HijauUtama = Color(0xFF2E7D32)
val HijauTua = Color(0xFF1B5E20)
val HijauMuda = Color(0xFF66BB6A)
val HijauKontainer = Color(0xFFC8E6C9)
val CoklatTanah = Color(0xFF8D6E63)
val KrimLatar = Color(0xFFF4F8F1)

// Palet tema gelap lama.
val HijauUtamaGelap = Color(0xFF81C784)
val HijauKontainerGelap = Color(0xFF1F4D24)
val LatarGelap = Color(0xFF101A12)
val PermukaanGelap = Color(0xFF17221A)

/** Warna status validasi observasi. */
object WarnaStatus {
    val Menunggu = Color(0xFFEF6C00)
    val Valid = Color(0xFF2E7D32)
    val Ditolak = Color(0xFFC62828)

    fun untuk(status: String): Color = when (status.lowercase()) {
        "valid" -> Valid
        "ditolak" -> Ditolak
        else -> Menunggu
    }
}

/** Palet konservasi sesuai panduan: nilai dipisahkan dari latar chip. */
object WarnaKonservasi {
    fun teks(kode: String): Color = when (kode.uppercase()) {
        "LC" -> Color(0xFF2E7D32)
        "NT", "VU" -> Color(0xFF8A6500)
        "EN" -> Color(0xFFB35300)
        "CR" -> Color(0xFFC62828)
        else -> Color(0xFF66736B)
    }

    fun latar(kode: String): Color = when (kode.uppercase()) {
        "LC" -> Color(0xFFE3EDDF)
        "NT", "VU" -> Color(0xFFFFF3CC)
        "EN" -> Color(0xFFFFE3CC)
        "CR" -> Color(0xFFFBE3E3)
        else -> Color(0xFFE3EDDF)
    }
}

/** Dipertahankan sebagai helper warna teks agar pemanggil yang lama tetap kompatibel. */
fun warnaKonservasi(kode: String): Color = WarnaKonservasi.teks(kode)
