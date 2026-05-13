package com.example.pratham_chikitse.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pratham_chikitse.data.SettingsRepository
import com.example.pratham_chikitse.data.allEmergencies
import com.example.pratham_chikitse.data.models.Emergency
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val emergencies: List<Emergency> = allEmergencies,
    val language: String = "kn",
    val audioEnabled: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val settings = SettingsRepository(application)
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settings.language.collect { lang ->
                _uiState.value = _uiState.value.copy(language = lang)
            }
        }
        viewModelScope.launch {
            settings.audioEnabled.collect { enabled ->
                _uiState.value = _uiState.value.copy(audioEnabled = enabled)
            }
        }
    }

    fun toggleLanguage() {
        viewModelScope.launch {
            settings.setLanguage(if (_uiState.value.language == "kn") "en" else "kn")
        }
    }

    fun toggleAudio() {
        viewModelScope.launch {
            settings.setAudioEnabled(!_uiState.value.audioEnabled)
        }
    }
}
