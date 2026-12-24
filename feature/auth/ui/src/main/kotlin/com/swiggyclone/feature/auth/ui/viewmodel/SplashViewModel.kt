package com.swiggyclone.feature.auth.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiggyclone.feature.auth.api.domain.model.LaunchDestination
import com.swiggyclone.feature.auth.api.domain.usecase.ResolveLaunchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.TimeSource

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val resolveLaunch: ResolveLaunchUseCase,
) : ViewModel() {

    private val _events = Channel<LaunchDestination>(Channel.BUFFERED)
    val events: Flow<LaunchDestination> = _events.receiveAsFlow()

    private var started = false

    fun start(locationGranted: Boolean) {
        if (started) return
        started = true
        viewModelScope.launch {
            val mark = TimeSource.Monotonic.markNow()
            val next = resolveLaunch(locationGranted)
            val remaining = MIN_SPLASH_MS - mark.elapsedNow().inWholeMilliseconds
            if (remaining > 0) delay(remaining)
            _events.send(next)
        }
    }

    companion object {
        const val MIN_SPLASH_MS = 1_200L
    }
}
