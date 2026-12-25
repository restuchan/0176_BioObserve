package com.chan.bioobserve.repositori

import com.chan.bioobserve.modeldata.*

class AuthRepositori(private val api: ApiService, private val penyimpan: PenyimpanTokenSesi) {

    suspend fun register(nama: String, email: String, password: String, konfirmasi: String): Hasil<Pengguna> =
        panggilApi { api.register(RegisterRequest(nama.trim(), email.trim(), password, konfirmasi)) }

    suspend fun login(email: String, password: String): Hasil<DataLogin> {
        val hasil = panggilApi { api.login(LoginRequest(email.trim(), password)) }
        if (hasil is Hasil.Sukses) {
            penyimpan.simpan(hasil.data.accessToken, hasil.data.refreshToken, hasil.data.user)
        }
        return hasil
    }

    /** Memuat sesi tersimpan (auto-login). Null bila belum login. */
    suspend fun muatSesi(): Sesi? = penyimpan.muat()

    suspend fun logout() {
        val refresh = penyimpan.refreshTokenCache
        if (refresh != null) panggilApi { api.logout(RefreshRequest(refresh)) }
        penyimpan.hapus()
    }
}
