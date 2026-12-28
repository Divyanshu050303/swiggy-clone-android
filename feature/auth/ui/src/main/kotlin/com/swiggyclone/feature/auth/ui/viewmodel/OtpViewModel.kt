package com.swiggyclone.feature.auth.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.core.ui.text.UiText
import com.swiggyclone.feature.auth.api.OtpRoute
import com.swiggyclone.feature.auth.api.domain.usecase.SendOtpUseCase
import com.swiggyclone.feature.auth.api.domain.usecase.VerifyOtpUseCase
import com.swiggyclone.feature.auth.ui.state.AuthCopy
import com.swiggyclone.feature.auth.ui.state.OtpEvent
import com.swiggyclone.feature.auth.ui.state.OtpUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OtpViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val verifyOtp: VerifyOtpUseCase,
    private val sendOtp: SendOtpUseCase,
) : ViewModel() {

    private val phone: String = checkNotNull(savedStateHandle.get<String>(OtpRoute::phone.name))

    private val _uiState = MutableStateFlow(OtpUiState(phone = phone))
    val uiState: StateFlow<OtpUiState> = _uiState.asStateFlow()

    private val _events = Channel<OtpEvent>(Channel.BUFFERED)
    val events: Flow<OtpEvent> = _events.receiveAsFlow()

    private var resendTimer: Job? = null
    private var lockTimer: Job? = null

    init {
        startResendTimer()
    }

    fun onCodeChange(raw: String) {
        if (_uiState.value.verifying) return
        _uiState.update { it.copy(code = InputValidator.normalizeOtp(raw), error = null, info = null) }
    }

    fun verify() {
        val state = _uiState.value
        if (!state.canVerify) return
        _uiState.update { it.copy(verifying = true, error = null, info = null) }
        viewModelScope.launch {
            when (val result = verifyOtp(phone, state.code)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(verifying = false) }
                    _events.send(OtpEvent.Verified)
                }
                is AppResult.Failure -> onFailure(result.error, AuthCopy.verifyOtpError(result.error))
            }
        }
    }

    fun resend() {
        if (!_uiState.value.canResend) return
        _uiState.update { it.copy(resending = true, error = null, info = null, code = "") }
        viewModelScope.launch {
            when (val result = sendOtp(phone)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(resending = false, info = AuthCopy.resent) }
                    startResendTimer(result.data.resendAfterSec)
                }
                is AppResult.Failure -> onFailure(result.error, AuthCopy.sendOtpError(result.error))
            }
        }
    }

    private fun onFailure(error: AppError, message: UiText) {
        val lockSec = error.retryAfterSec?.takeIf { it > 0 }
        _uiState.update { it.copy(verifying = false, resending = false, error = if (lockSec == null) message else null) }
        if (lockSec != null) startLockTimer(lockSec)
    }

    private fun startResendTimer(fromSec: Int = InputValidator.OTP_RESEND_AFTER_SEC) {
        resendTimer?.cancel()
        resendTimer = viewModelScope.launch {
            for (seconds in fromSec downTo 0) {
                _uiState.update { it.copy(resendInSec = seconds) }
                if (seconds > 0) delay(1_000)
            }
        }
    }

    private fun startLockTimer(fromSec: Int) {
        lockTimer?.cancel()
        lockTimer = viewModelScope.launch {
            for (seconds in fromSec downTo 0) {
                _uiState.update { it.copy(lockedForSec = seconds) }
                if (seconds > 0) delay(1_000)
            }
        }
    }
}
