package com.swiggyclone.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userPreferencesStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@Singleton
class UserPreferences @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val store get() = context.userPreferencesStore

    val permissionsPromptShown: Flow<Boolean> = store.data.map { it[PERMISSIONS_PROMPT_SHOWN] ?: false }

    suspend fun setPermissionsPromptShown() {
        store.edit { it[PERMISSIONS_PROMPT_SHOWN] = true }
    }

    suspend fun deviceId(): String {
        store.data.first()[DEVICE_ID]?.let { return it }
        val id = UUID.randomUUID().toString()
        store.edit { it[DEVICE_ID] = id }
        return id
    }

    private companion object {
        val PERMISSIONS_PROMPT_SHOWN = booleanPreferencesKey("permissions_prompt_shown")
        val DEVICE_ID = stringPreferencesKey("device_id")
    }
}
