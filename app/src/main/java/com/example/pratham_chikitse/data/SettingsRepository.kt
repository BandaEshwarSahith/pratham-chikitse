package com.example.pratham_chikitse.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "pratham_settings")

class SettingsRepository(private val context: Context) {
    private val languageKey = stringPreferencesKey("language")
    private val audioKey = booleanPreferencesKey("audio_enabled")

    val language: Flow<String> = context.dataStore.data.map { it[languageKey] ?: "kn" }
    val audioEnabled: Flow<Boolean> = context.dataStore.data.map { it[audioKey] ?: true }

    suspend fun setLanguage(language: String) {
        context.dataStore.edit { it[languageKey] = language }
    }

    suspend fun setAudioEnabled(enabled: Boolean) {
        context.dataStore.edit { it[audioKey] = enabled }
    }
}
