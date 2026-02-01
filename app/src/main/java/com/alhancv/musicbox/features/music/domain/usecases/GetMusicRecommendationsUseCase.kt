package com.alhancv.musicbox.features.music.domain.usecases

import com.alhancv.musicbox.features.music.domain.entities.ArtistEntity
import com.alhancv.musicbox.features.music.domain.repositories.MusicRepository

class GetMusicRecommendationsUseCase(private val repository: MusicRepository) {
    suspend operator fun invoke(artistName: String): List<ArtistEntity> {
        val tags = repository.getTagsForArtist(artistName)
        return if (tags.isNotEmpty()) {
            repository.getArtistsByTag(tags[0])
        } else {
            emptyList()
        }
    }
}
