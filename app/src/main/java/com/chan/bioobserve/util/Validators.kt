package com.chan.bioobserve.util

/** Validasi form (sesuai kebutuhan pada SRS). Mengembalikan pesan error, atau null bila valid. */
object Validators {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun name(value: String): String? =
        if (value.isBlank()) "Nama wajib diisi" else null

    fun email(value: String): String? = when {
        value.isBlank() -> "Email wajib diisi"
        !EMAIL_REGEX.matches(value.trim()) -> "Format email tidak valid"
        else -> null
    }

    fun password(value: String): String? = when {
        value.isBlank() -> "Password wajib diisi"
        value.length < 8 -> "Password minimal 8 karakter"
        else -> null
    }

    fun confirmPassword(password: String, confirm: String): String? = when {
        confirm.isBlank() -> "Konfirmasi password wajib diisi"
        confirm != password -> "Konfirmasi password tidak sama"
        else -> null
    }

    fun wajib(value: String, label: String): String? =
        if (value.isBlank()) "$label wajib diisi" else null

    fun latitude(value: String): String? {
        val n = value.trim().replace(',', '.').toDoubleOrNull()
        return if (n == null || n < -90 || n > 90) "Latitude harus angka antara -90 dan 90" else null
    }

    fun longitude(value: String): String? {
        val n = value.trim().replace(',', '.').toDoubleOrNull()
        return if (n == null || n < -180 || n > 180) "Longitude harus angka antara -180 dan 180" else null
    }

    fun jumlahIndividu(value: String): String? {
        val n = value.trim().toIntOrNull()
        return if (n == null || n < 1) "Jumlah individu minimal 1" else null
    }
}
