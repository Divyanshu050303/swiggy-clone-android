package com.swiggyclone.core.ui.text

import androidx.annotation.StringRes
import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.ui.R

fun AppError.toUiText(): UiText =
    if (message.isBlank() || message == AppError.defaultMessage(kind)) UiText.Res(kind.messageRes) else UiText.Plain(message)

val ErrorKind.messageRes: Int
    @StringRes get() = when (this) {
        ErrorKind.Offline -> R.string.core_ui_error_offline
        ErrorKind.Timeout -> R.string.core_ui_error_timeout
        ErrorKind.Unauthorized -> R.string.core_ui_error_unauthorized
        ErrorKind.Forbidden -> R.string.core_ui_error_forbidden
        ErrorKind.NotFound -> R.string.core_ui_error_not_found
        ErrorKind.Conflict -> R.string.core_ui_error_conflict
        ErrorKind.Validation -> R.string.core_ui_error_validation
        ErrorKind.RateLimited -> R.string.core_ui_error_rate_limited
        ErrorKind.Server -> R.string.core_ui_error_server
        ErrorKind.Unknown -> R.string.core_ui_error_unknown
    }
