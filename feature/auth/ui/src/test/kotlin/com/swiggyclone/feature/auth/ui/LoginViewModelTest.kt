package com.swiggyclone.feature.auth.ui

import app.cash.turbine.test
import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.testing.MainDispatcherRule
import com.swiggyclone.core.ui.text.UiText
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge
import com.swiggyclone.feature.auth.api.domain.usecase.SendOtpUseCase
import com.swiggyclone.feature.auth.ui.state.LoginEvent
import com.swiggyclone.core.ui.R as CoreUiR
import com.swiggyclone.feature.auth.ui.viewmodel.LoginViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    private val sendOtp = mockk<SendOtpUseCase>()

    @Test fun `continue stays disabled until a valid 10-digit indian mobile is entered`() {
        val viewModel = LoginViewModel(sendOtp)
        assertFalse(viewModel.uiState.value.canSubmit)
        viewModel.onPhoneChange("98765")
        assertFalse(viewModel.uiState.value.canSubmit)
        assertNull(viewModel.uiState.value.error)
        viewModel.onPhoneChange("+91 98765 43210")
        assertEquals("9876543210", viewModel.uiState.value.phone)
        assertTrue(viewModel.uiState.value.canSubmit)
    }

    @Test fun `a number that cannot be an indian mobile shows the rule error`() {
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("1234567890")
        assertFalse(viewModel.uiState.value.canSubmit)
        assertEquals(UiText.Res(R.string.auth_login_invalid_phone), viewModel.uiState.value.error)
    }

    @Test fun `submit with an invalid number does not call the backend`() = runTest {
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("98765")
        viewModel.submit()
        coVerify(exactly = 0) { sendOtp(any()) }
    }

    @Test fun `successful send shows loading then emits OtpSent`() = runTest {
        val gate = CompletableDeferred<Unit>()
        coEvery { sendOtp("9876543210") } coAnswers {
            gate.await()
            AppResult.Success(OtpChallenge("9876543210", 300, 30))
        }
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("9876543210")

        viewModel.events.test {
            viewModel.submit()
            assertTrue(viewModel.uiState.value.loading)
            assertFalse(viewModel.uiState.value.canSubmit)
            gate.complete(Unit)
            assertEquals(LoginEvent.OtpSent("9876543210"), awaitItem())
        }
        assertFalse(viewModel.uiState.value.loading)
    }

    @Test fun `offline shows the offline message and keeps the number`() = runTest {
        coEvery { sendOtp(any()) } returns AppResult.Failure(AppError(ErrorKind.Offline, AppError.defaultMessage(ErrorKind.Offline)))
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("9876543210")

        viewModel.submit()

        assertEquals(UiText.Res(CoreUiR.string.core_ui_error_offline), viewModel.uiState.value.error)
        assertEquals("9876543210", viewModel.uiState.value.phone)
        assertTrue(viewModel.uiState.value.canSubmit)
    }

    @Test fun `a message the server wrote itself is shown as it is`() = runTest {
        coEvery { sendOtp(any()) } returns AppResult.Failure(AppError(ErrorKind.Forbidden, "Number blocked by support"))
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("9876543210")

        viewModel.submit()

        assertEquals(UiText.Plain("Number blocked by support"), viewModel.uiState.value.error)
    }

    @Test fun `server error shows the generic send failure`() = runTest {
        coEvery { sendOtp(any()) } returns AppResult.Failure(AppError(ErrorKind.Server, "boom"))
        val viewModel = LoginViewModel(sendOtp)
        viewModel.onPhoneChange("9876543210")

        viewModel.submit()

        assertEquals(UiText.Res(R.string.auth_login_send_failed), viewModel.uiState.value.error)
    }
}
