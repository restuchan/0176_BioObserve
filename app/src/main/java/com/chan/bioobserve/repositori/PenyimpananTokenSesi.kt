package com.chan.bioobserve.repositori

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.chan.bioobserve.modeldata.Pengguna
import com.chan.bioobserve.modeldata.Sesi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first

private val Context.sesiDataStore: DataStore<Preferences> by preferencesDataStore(name = "sesi_bioobserve")

/**
 * Menyimpan token JWT dan data pengguna di DataStore (bukan database).
 * Salinan di memori (cache) dipakai oleh interceptor OkHttp agar pembacaan token cepat.
 */
class PenyimpanTokenSesi(private val context: Context) {
    private object Kunci {
        val ACCESS = stringPreferencesKey("access_token")
        val REFRESH = stringPreferencesKey("refresh_token")
        val ID = intPreferencesKey("user_id")
        val NAMA = stringPreferencesKey("nama")
        val EMAIL = stringPreferencesKey("email")
        val ROLE = stringPreferencesKey("role")
        val FOTO = stringPreferencesKey("foto_profil")
    }

    @Volatile var accessTokenCache: String? = null
        private set
    @Volatile var refreshTokenCache: String? = null
        private set

    /** Peran pengguna yang sedang login (null bila belum login). Dipakai untuk tampilan berbasis peran. */
    val peran = MutableStateFlow<String?>(null)

    /** Dipancarkan ketika refresh token gagal sehingga pengguna harus login ulang. */
    val sesiBerakhir = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    suspend fun simpan(accessToken: String, refreshToken: String, pengguna: Pengguna) {
        context.sesiDataStore.edit {
            it[Kunci.ACCESS] = accessToken
            it[Kunci.REFRESH] = refreshToken
            it[Kunci.ID] = pengguna.id
            it[Kunci.NAMA] = pengguna.nama
            it[Kunci.EMAIL] = pengguna.email
            it[Kunci.ROLE] = pengguna.role
            val foto = pengguna.fotoProfil
            if (foto != null) {
                it[Kunci.FOTO] = foto
            } else {
                it.remove(Kunci.FOTO)
            }
        }
        accessTokenCache = accessToken
        refreshTokenCache = refreshToken
        peran.value = pengguna.role
    }

    suspend fun simpanAccessToken(accessToken: String) {
        context.sesiDataStore.edit { it[Kunci.ACCESS] = accessToken }
        accessTokenCache = accessToken
    }

    suspend fun perbaruiPengguna(pengguna: Pengguna) {
        context.sesiDataStore.edit {
            it[Kunci.NAMA] = pengguna.nama
            val foto = pengguna.fotoProfil
            if (foto != null) {
                it[Kunci.FOTO] = foto
            } else {
                it.remove(Kunci.FOTO)
            }
        }
    }

    /** Membaca sesi tersimpan, sekaligus mengisi cache. Mengembalikan null bila belum login. */
    suspend fun muat(): Sesi? {
        val data = context.sesiDataStore.data.first()
        val access = data[Kunci.ACCESS]
        val refresh = data[Kunci.REFRESH]
        val role = data[Kunci.ROLE]
        if (access == null || refresh == null || role == null) {
            accessTokenCache = null
            refreshTokenCache = null
            peran.value = null
            return null
        }
        accessTokenCache = access
        refreshTokenCache = refresh
        peran.value = role
        val pengguna = Pengguna(
            id = data[Kunci.ID] ?: 0,
            nama = data[Kunci.NAMA] ?: "",
            email = data[Kunci.EMAIL] ?: "",
            role = role,
            fotoProfil = data[Kunci.FOTO]
        )
        return Sesi(access, refresh, pengguna)
    }

    suspend fun hapus() {
        context.sesiDataStore.edit { it.clear() }
        accessTokenCache = null
        refreshTokenCache = null
        peran.value = null
    }
}
