package com.alhancv.musicbox.features.music.di

import com.alhancv.musicbox.core.di.AppContainer
import com.alhancv.musicbox.features.music.presentation.viewmodels.MusicViewModelFactory

class MusicModule(private val appContainer: AppContainer) {
    fun provideMusicViewModelFactory(): MusicViewModelFactory {
        return MusicViewModelFactory(appContainer.getMusicRecommendationsUseCase)
    }
}