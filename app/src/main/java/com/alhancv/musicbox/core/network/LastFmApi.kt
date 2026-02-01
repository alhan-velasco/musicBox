package com.alhancv.musicbox.core.network

import com.alhancv.musicbox.features.music.data.datasources.remote.model.ArtistTagsResponse
import com.alhancv.musicbox.features.music.data.datasources.remote.model.TopArtistsResponse
import com.alhancv.musicbox.features.music.data.datasources.remote.model.ArtistInfoResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface LastFmApi {
    @GET("2.0/")
    suspend fun getArtistTags(
        @Query("artist") artistName: String,
        @Query("api_key") apiKey: String,
        @Query("method") method: String = "artist.getTopTags",
        @Query("format") format: String = "json"
    ): ArtistTagsResponse

    @GET("2.0/")
    suspend fun getArtistsByTag(
        @Query("tag") tagName: String,
        @Query("api_key") apiKey: String,
        @Query("method") method: String = "tag.getTopArtists",
        @Query("format") format: String = "json"
    ): TopArtistsResponse

    @GET("2.0/")
    suspend fun getArtistInfo(
        @Query("artist") artistName: String,
        @Query("api_key") apiKey: String,
        @Query("method") method: String = "artist.getInfo",
        @Query("format") format: String = "json"
    ): ArtistInfoResponse
}
