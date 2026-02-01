package com.alhancv.musicbox.features.music.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alhancv.musicbox.features.music.domain.usecases.GetMusicRecommendationsUseCase
import com.alhancv.musicbox.features.music.presentation.screens.MusicUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MusicViewModel(
    private val getMusicRecommendationsUseCase: GetMusicRecommendationsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MusicUiState())
    val uiState = _uiState.asStateFlow()

    fun searchSimilarArtists(query: String) {
        if (query.isBlank()) return

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            try {
                val artists = getMusicRecommendationsUseCase(query)
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        artists = artists,
                        error = if (artists.isEmpty()) "No se encontraron recomendaciones" else null
                    ) 
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(isLoading = false, error = "Error al cargar datos: ${e.message}") 
                }
            }
        }
    }
}
