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

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmError: String? = null,
    val memuat: Boolean = false,
    val pesan: String? = null
)

class RegisterViewModel(private val auth: AuthRepositori) : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(v: String) = _uiState.update { it.copy(name = v.filter { c -> !c.isDigit() }.take(100), nameError = null) }
    fun onEmailChange(v: String) = _uiState.update { it.copy(email = v, emailError = null) }
    fun onPasswordChange(v: String) = _uiState.update { it.copy(password = v, passwordError = null) }
    fun onConfirmChange(v: String) = _uiState.update { it.copy(confirmPassword = v, confirmError = null) }
    fun bersihkanPesan() = _uiState.update { it.copy(pesan = null) }

    fun daftar(onSukses: () -> Unit) {
        val s = _uiState.value
        val nameError = Validators.name(s.name)
        val emailError = Validators.email(s.email)
        val passwordError = Validators.password(s.password)
        val confirmError = Validators.confirmPassword(s.password, s.confirmPassword)
        if (listOf(nameError, emailError, passwordError, confirmError).any { it != null }) {
            _uiState.update {
                it.copy(nameError = nameError, emailError = emailError, passwordError = passwordError, confirmError = confirmError)
            }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(memuat = true) }
            auth.register(s.name, s.email, s.password, s.confirmPassword)
                .saatSukses { _, _ ->
                    _uiState.update { it.copy(memuat = false) }
                    onSukses()
                }
                .saatGagal { g ->
                    _uiState.update {
                        it.copy(
                            memuat = false, pesan = g.pesan,
                            nameError = g.galat["nama"], emailError = g.galat["email"],
                            passwordError = g.galat["password"], confirmError = g.galat["confirm_password"]
                        )
                    }
                }
        }
    }
}
