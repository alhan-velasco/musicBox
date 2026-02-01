package com.alhancv.musicbox.features.music.presentation.screens

import com.alhancv.musicbox.features.music.domain.entities.ArtistEntity

data class MusicUiState(
    val isLoading: Boolean = false,
    val artists: List<ArtistEntity> = emptyList(),
    val error: String? = null
)
