package com.swiggyclone.navigation

import androidx.lifecycle.ViewModel
import com.swiggyclone.core.security.authentication.SessionEndReason
import com.swiggyclone.core.security.authentication.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    session: SessionManager,
) : ViewModel() {
    val sessionEnded: Flow<SessionEndReason> = session.ended.filter { it != SessionEndReason.LoggedOut }
}
