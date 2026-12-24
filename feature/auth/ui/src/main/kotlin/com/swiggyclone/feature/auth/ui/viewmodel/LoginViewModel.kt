package com.swiggyclone.feature.auth.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.feature.auth.api.domain.usecase.SendOtpUseCase
import com.swiggyclone.feature.auth.ui.state.AuthCopy
import com.swiggyclone.feature.auth.ui.state.LoginEvent
import com.swiggyclone.feature.auth.ui.state.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val sendOtp: SendOtpUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _events = Channel<LoginEvent>(Channel.BUFFERED)
    val events: Flow<LoginEvent> = _events.receiveAsFlow()

    fun onPhoneChange(raw: String) {
        if (_uiState.value.loading) return
        _uiState.update { it.copy(phone = InputValidator.normalizePhone(raw), serverError = null) }
    }

    fun submit() {
        val state = _uiState.value
        if (!state.canSubmit) return
        _uiState.update { it.copy(loading = true, serverError = null) }
        viewModelScope.launch {
            when (val result = sendOtp(state.phone)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(loading = false) }
                    _events.send(LoginEvent.OtpSent(state.phone))
                }
                is AppResult.Failure -> _uiState.update {
                    it.copy(loading = false, serverError = AuthCopy.sendOtpError(result.error))
                }
            }
        }
    }
}
