package com.swiggyclone.feature.auth.ui.state

data class LocationAccessUiState(
    val requesting: Boolean = false,
)

sealed interface LocationAccessEvent {
    data object Done : LocationAccessEvent
}
