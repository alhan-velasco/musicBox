package com.alhancv.musicbox.features.music.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.alhancv.musicbox.features.music.domain.usecases.GetMusicRecommendationsUseCase

class MusicViewModelFactory(private val useCase: GetMusicRecommendationsUseCase) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MusicViewModel(useCase) as T
    }
}