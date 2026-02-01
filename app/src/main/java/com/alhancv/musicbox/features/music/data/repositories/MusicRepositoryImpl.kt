package com.alhancv.musicbox.features.music.data.repositories

import android.util.Log
import com.alhancv.musicbox.core.network.LastFmApi
import com.alhancv.musicbox.features.music.data.datasources.remote.mapper.toEntity
import com.alhancv.musicbox.features.music.domain.entities.ArtistEntity
import com.alhancv.musicbox.features.music.domain.repositories.MusicRepository

class MusicRepositoryImpl(private val api: LastFmApi) : MusicRepository {
    // NUEVA API KEY APLICADA
    private val apiKey = "86d3a4d610e7432b77b81dfe3cfd5034"

    override suspend fun getTagsForArtist(artistName: String): List<String> = try {
        val response = api.getArtistTags(artistName, apiKey)
        response.toptags.tag.map { it.name }
    } catch (e: Exception) {
        Log.e("REPO_ERROR", "Error Tags: ${e.message}")
        emptyList()
    }

    override suspend fun getArtistsByTag(tag: String): List<ArtistEntity> = try {
        val response = api.getArtistsByTag(tag, apiKey)
        response.topartists.artist.take(10).map { basic ->
            try {
                // Obtenemos info detallada para traer la imagen en alta resolución
                api.getArtistInfo(basic.name, apiKey).artist.toEntity()
            } catch (e: Exception) {
                basic.toEntity()
            }
        }
    } catch (e: Exception) {
        Log.e("REPO_ERROR", "Error Artistas: ${e.message}")
        emptyList()
    }
}