package com.swiggyclone.feature.auth.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiggyclone.feature.auth.api.domain.usecase.MarkLocationPromptShownUseCase
import com.swiggyclone.feature.auth.ui.state.LocationAccessEvent
import com.swiggyclone.feature.auth.ui.state.LocationAccessUiState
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
class LocationAccessViewModel @Inject constructor(
    private val markShown: MarkLocationPromptShownUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LocationAccessUiState())
    val uiState: StateFlow<LocationAccessUiState> = _uiState.asStateFlow()

    private val _events = Channel<LocationAccessEvent>(Channel.BUFFERED)
    val events: Flow<LocationAccessEvent> = _events.receiveAsFlow()

    fun onRequestStarted() {
        _uiState.update { it.copy(requesting = true) }
    }

    fun onPromptHandled() {
        viewModelScope.launch {
            markShown()
            _uiState.update { it.copy(requesting = false) }
            _events.send(LocationAccessEvent.Done)
        }
    }
}
