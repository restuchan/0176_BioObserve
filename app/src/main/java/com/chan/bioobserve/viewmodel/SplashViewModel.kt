package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.repositori.AuthRepositori
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel(private val auth: AuthRepositori) : ViewModel() {

    /** Memeriksa sesi tersimpan (auto-login). */
    fun periksaSesi(sudahLogin: (peran: String) -> Unit, belumLogin: () -> Unit) {
        viewModelScope.launch {
            val sesi = auth.muatSesi()
            delay(1000)
            if (sesi != null) sudahLogin(sesi.pengguna.role) else belumLogin()
        }
    }
}
