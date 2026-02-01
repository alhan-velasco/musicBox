package com.alhancv.musicbox.features.music.data.datasources.remote.mapper

import com.alhancv.musicbox.features.music.data.datasources.remote.model.ArtistDto
import com.alhancv.musicbox.features.music.domain.entities.ArtistEntity

fun ArtistDto.toEntity(): ArtistEntity {
    val imageFound = this.images?.find { it.size == "extralarge" }?.url
        ?: this.images?.find { it.size == "large" }?.url
        ?: ""
    return ArtistEntity(name = this.name, imageUrl = imageFound, url = this.url)
}