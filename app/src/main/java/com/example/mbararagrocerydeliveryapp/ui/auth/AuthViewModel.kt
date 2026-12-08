package com.example.mbararagrocerydeliveryapp.ui.auth

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mbararagrocerydeliveryapp.data.model.User
import com.example.mbararagrocerydeliveryapp.data.model.UserRole
import com.example.mbararagrocerydeliveryapp.data.model.UserStatus
import com.example.mbararagrocerydeliveryapp.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class OtpSent(val phone: String) : AuthUiState()
    data class Authenticated(val user: User) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application)

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        val session = repository.getLocalSession()
        if (session != null) {
            _currentUser.value = session
            _uiState.value = AuthUiState.Authenticated(session)
        }
    }

    fun register(
        name: String,
        phone: String,
        pin: String,
        role: UserRole,
        ninOrId: String?,
        businessDetails: String?
    ) {
        if (name.isBlank() || phone.isBlank() || pin.length < 4) {
            _uiState.value = AuthUiState.Error("Please enter valid name, phone and 4-digit PIN.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            _uiState.value = AuthUiState.OtpSent(phone)

            repository.registerUser(name, phone, pin, role, ninOrId, businessDetails)
                .onSuccess { user ->
                    _currentUser.value = user
                    _uiState.value = AuthUiState.Authenticated(user)
                }
                .onFailure { error ->
                    _uiState.value = AuthUiState.Error(error.localizedMessage ?: "Registration failed")
                }
        }
    }

    fun login(phone: String, pin: String) {
        if (phone.isBlank() || pin.length < 4) {
            _uiState.value = AuthUiState.Error("Please enter a valid phone number and 4-digit PIN.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            repository.loginWithPhone(phone, pin)
                .onSuccess { user ->
                    _currentUser.value = user
                    _uiState.value = AuthUiState.Authenticated(user)
                }
                .onFailure { error ->
                    _uiState.value = AuthUiState.Error(error.localizedMessage ?: "Login failed")
                }
        }
    }

    fun verifyOtp(phone: String, code: String) {
        if (code.length < 4) {
            _uiState.value = AuthUiState.Error("Please enter valid OTP.")
            return
        }
        val user = _currentUser.value ?: User(
            name = "User $phone",
            phone = phone,
            role = UserRole.CUSTOMER,
            status = UserStatus.ACTIVE
        )
        repository.saveLocalSession(user)
        _uiState.value = AuthUiState.Authenticated(user)
    }

    fun logout() {
        repository.logout()
        _currentUser.value = null
        _uiState.value = AuthUiState.Idle
    }
}
