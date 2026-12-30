package com.chan.bioobserve.ui.theme

import androidx.compose.ui.graphics.Color

// Palet hijau alam BioObserve
val HijauUtama = Color(0xFF2E7D32)
val HijauTua = Color(0xFF1B5E20)
val HijauMuda = Color(0xFF66BB6A)
val HijauKontainer = Color(0xFFC8E6C9)
val CoklatTanah = Color(0xFF8D6E63)
val KrimLatar = Color(0xFFF4F8F1)

// Palet tema gelap
val HijauUtamaGelap = Color(0xFF81C784)
val HijauKontainerGelap = Color(0xFF1F4D24)
val LatarGelap = Color(0xFF101A12)
val PermukaanGelap = Color(0xFF17221A)

/** Warna status validasi observasi. */
object WarnaStatus {
    val Menunggu = Color(0xFFEF6C00)
    val Valid = Color(0xFF2E7D32)
    val Ditolak = Color(0xFFC62828)

    fun untuk(status: String): Color = when (status) {
        "valid" -> Valid
        "ditolak" -> Ditolak
        else -> Menunggu
    }
}

/** Warna status konservasi IUCN, dari aman (hijau) hingga punah (gelap). */
fun warnaKonservasi(kode: String): Color = when (kode) {
    "LC" -> Color(0xFF2E7D32)
    "NT" -> Color(0xFF7CB342)
    "VU" -> Color(0xFFF9A825)
    "EN" -> Color(0xFFEF6C00)
    "CR" -> Color(0xFFC62828)
    "EW" -> Color(0xFF6A1B9A)
    "EX" -> Color(0xFF424242)
    "DD" -> Color(0xFF607D8B)
    else -> Color(0xFF78909C)
}
