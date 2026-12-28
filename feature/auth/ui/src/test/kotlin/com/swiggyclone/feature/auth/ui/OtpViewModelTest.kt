package com.swiggyclone.feature.auth.ui

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.testing.MainDispatcherRule
import com.swiggyclone.core.ui.text.UiText
import com.swiggyclone.core.ui.R as CoreUiR
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge
import com.swiggyclone.feature.auth.api.domain.usecase.SendOtpUseCase
import com.swiggyclone.feature.auth.api.domain.usecase.VerifyOtpUseCase
import com.swiggyclone.feature.auth.ui.state.OtpEvent
import com.swiggyclone.feature.auth.ui.viewmodel.OtpViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class OtpViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    private val verifyOtp = mockk<VerifyOtpUseCase>()
    private val sendOtp = mockk<SendOtpUseCase>()

    private fun viewModel() = OtpViewModel(SavedStateHandle(mapOf("phone" to PHONE)), verifyOtp, sendOtp)

    @Test fun `verify is enabled only once all six digits are entered`() = runTest(mainDispatcherRule.testDispatcher) {
        val vm = viewModel()
        vm.onCodeChange("48201")
        assertFalse(vm.uiState.value.canVerify)
        vm.onCodeChange("4 8 2 0 1 9 7")
        assertEquals("482019", vm.uiState.value.code)
        assertTrue(vm.uiState.value.canVerify)
    }

    @Test fun `correct code emits Verified`() = runTest(mainDispatcherRule.testDispatcher) {
        coEvery { verifyOtp(PHONE, "123456") } returns AppResult.Success(Unit)
        val vm = viewModel()
        vm.onCodeChange("123456")

        vm.events.test {
            vm.verify()
            assertEquals(OtpEvent.Verified, awaitItem())
        }
        assertFalse(vm.uiState.value.verifying)
    }

    @Test fun `wrong code shows the attempts message, keeps the digits and marks the boxes red`() = runTest(mainDispatcherRule.testDispatcher) {
        coEvery { verifyOtp(PHONE, "482019") } returns AppResult.Failure(
            AppError(
                ErrorKind.Validation, "Incorrect OTP. 2 attempts left.", code = AuthErrorCode.INVALID_CODE, status = 400,
                meta = mapOf("attempts_left" to "2"),
            ),
        )
        val vm = viewModel()
        vm.onCodeChange("482019")

        vm.verify()

        val state = vm.uiState.value
        assertEquals(UiText.Plural(R.plurals.auth_otp_attempts_left, 2), state.message)
        assertTrue(state.isError)
        assertEquals("482019", state.code)
        assertFalse(state.verifying)

        vm.onCodeChange("48201")
        assertFalse(vm.uiState.value.isError)
        assertNull(vm.uiState.value.message)
    }

    @Test fun `lockout disables verify and counts down`() = runTest(mainDispatcherRule.testDispatcher) {
        coEvery { verifyOtp(any(), any()) } returns AppResult.Failure(
            AppError(ErrorKind.RateLimited, "Too many incorrect attempts.", code = AuthErrorCode.CODE_LOCKED, retryAfterSec = 60),
        )
        val vm = viewModel()
        vm.onCodeChange("000000")

        vm.verify()

        assertEquals(60, vm.uiState.value.lockedForSec)
        assertFalse(vm.uiState.value.canVerify)
        assertEquals(UiText.Res(R.string.auth_otp_locked, listOf("01:00")), vm.uiState.value.message)
        advanceTimeBy(60_001)
        assertEquals(0, vm.uiState.value.lockedForSec)
        assertTrue(vm.uiState.value.canVerify)
    }

    @Test fun `resend timer counts down from 30 seconds and then enables resend`() = runTest(mainDispatcherRule.testDispatcher) {
        val vm = viewModel()
        assertEquals(30, vm.uiState.value.resendInSec)
        assertFalse(vm.uiState.value.canResend)

        vm.resend()
        coVerify(exactly = 0) { sendOtp(any()) }

        advanceTimeBy(6_001)
        assertEquals(24, vm.uiState.value.resendInSec)

        advanceTimeBy(24_000)
        assertEquals(0, vm.uiState.value.resendInSec)
        assertTrue(vm.uiState.value.canResend)
    }

    @Test fun `resend sends a new code and restarts the timer`() = runTest(mainDispatcherRule.testDispatcher) {
        coEvery { sendOtp(PHONE) } returns AppResult.Success(OtpChallenge(PHONE, 300, 30))
        val vm = viewModel()
        advanceTimeBy(30_001)
        vm.onCodeChange("111")

        vm.resend()

        coVerify(exactly = 1) { sendOtp(PHONE) }
        assertEquals(30, vm.uiState.value.resendInSec)
        assertEquals("", vm.uiState.value.code)
        assertEquals(UiText.Res(R.string.auth_otp_resent), vm.uiState.value.message)
        assertFalse(vm.uiState.value.isError)
    }

    @Test fun `offline verify shows the offline message`() = runTest(mainDispatcherRule.testDispatcher) {
        coEvery { verifyOtp(any(), any()) } returns AppResult.Failure(AppError(ErrorKind.Offline, AppError.defaultMessage(ErrorKind.Offline)))
        val vm = viewModel()
        vm.onCodeChange("123456")

        vm.verify()

        assertEquals(UiText.Res(CoreUiR.string.core_ui_error_offline), vm.uiState.value.message)
        assertTrue(vm.uiState.value.canVerify)
    }

    private companion object {
        const val PHONE = "9876543210"
    }
}
