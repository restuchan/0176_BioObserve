package com.chan.bioobserve.util

/** Mengubah tanggal API (YYYY-MM-DD) menjadi tampilan DD-MM-YYYY. */
fun tampilTanggal(tanggal: String?): String {
    if (tanggal.isNullOrBlank()) return "-"
    val bagian = tanggal.take(10).split("-")
    return if (bagian.size == 3) "${bagian[2]}-${bagian[1]}-${bagian[0]}" else tanggal
}

val DAFTAR_STATUS_KONSERVASI = listOf(
    "LC" to "LC - Least Concern",
    "NT" to "NT - Near Threatened",
    "VU" to "VU - Vulnerable",
    "EN" to "EN - Endangered",
    "CR" to "CR - Critically Endangered",
    "EW" to "EW - Extinct in the Wild",
    "EX" to "EX - Extinct",
    "DD" to "DD - Data Deficient",
    "NE" to "NE - Not Evaluated"
)

val DAFTAR_CUACA = listOf("Cerah", "Berawan", "Mendung", "Hujan", "Berkabut")

val NAMA_BULAN = listOf(
    "Januari", "Februari", "Maret", "April", "Mei", "Juni",
    "Juli", "Agustus", "September", "Oktober", "November", "Desember"
)
