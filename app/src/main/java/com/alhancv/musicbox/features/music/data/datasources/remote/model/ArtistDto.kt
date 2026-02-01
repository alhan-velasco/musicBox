package com.alhancv.musicbox.features.music.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class ArtistTagsResponse(val toptags: TopTagsList)
data class TopTagsList(val tag: List<TagDto>)
data class TagDto(val name: String)

data class TopArtistsResponse(val topartists: TopArtistsList)
data class TopArtistsList(val artist: List<ArtistDto>)

data class ArtistInfoResponse(val artist: ArtistDto)

data class ArtistDto(
    val name: String,
    val url: String,
    @SerializedName("image") val images: List<ImageDto>?
)

data class ImageDto(
    @SerializedName("#text") val url: String,
    val size: String
)