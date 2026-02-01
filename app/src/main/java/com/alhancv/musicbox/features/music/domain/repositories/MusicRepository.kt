package com.alhancv.musicbox.features.music.domain.repositories

import com.alhancv.musicbox.features.music.domain.entities.ArtistEntity

interface MusicRepository {
    suspend fun getTagsForArtist(artistName: String): List<String>
    suspend fun getArtistsByTag(tag: String): List<ArtistEntity>
}