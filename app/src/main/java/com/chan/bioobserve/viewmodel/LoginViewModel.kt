package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chan.bioobserve.repositori.AuthRepositori
import com.chan.bioobserve.repositori.saatGagal
import com.chan.bioobserve.repositori.saatSukses
import com.chan.bioobserve.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class LoginViewModel(private val auth: AuthRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) = _uiState.update { it.copy(email = value, emailError = null) }
    fun onPasswordChange(value: String) = _uiState.update { it.copy(password = value, passwordError = null) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun login(onSukses: (peran: String) -> Unit) {
        val s = _uiState.value
        val emailError = Validators.email(s.email)
        val passwordError = Validators.password(s.password)
        if (emailError != null || passwordError != null) {
            _uiState.update { it.copy(emailError = emailError, passwordError = passwordError) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            auth.login(s.email, s.password)
                .saatSukses { data, _ ->
                    _uiState.update { it.copy(memuat = false) }
                    onSukses(data.user.role)
                }
                .saatGagal { gagal -> _uiState.update { it.copy(memuat = false, pesan = gagal.pesan) } }
        }
    }
}
