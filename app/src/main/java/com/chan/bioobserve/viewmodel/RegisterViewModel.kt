package com.chan.bioobserve.viewmodel

import androidx.lifecycle.ViewModel
import com.chan.bioobserve.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmError: String? = null
)

class RegisterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChange(v: String) = _uiState.update { it.copy(name = v, nameError = null) }
    fun onEmailChange(v: String) = _uiState.update { it.copy(email = v, emailError = null) }
    fun onPasswordChange(v: String) = _uiState.update { it.copy(password = v, passwordError = null) }
    fun onConfirmChange(v: String) = _uiState.update { it.copy(confirmPassword = v, confirmError = null) }

    fun submit(onSuccess: () -> Unit) {
        val s = _uiState.value
        val nameError = Validators.name(s.name)
        val emailError = Validators.email(s.email)
        val passwordError = Validators.password(s.password)
        val confirmError = Validators.confirmPassword(s.password, s.confirmPassword)
        if (listOf(nameError, emailError, passwordError, confirmError).any { it != null }) {
            _uiState.update {
                it.copy(nameError = nameError, emailError = emailError,
                    passwordError = passwordError, confirmError = confirmError)
            }
            return
        }
        // TODO: panggil REST API POST /api/auth/register (setelah repo API siap)
        onSuccess()
    }
}
