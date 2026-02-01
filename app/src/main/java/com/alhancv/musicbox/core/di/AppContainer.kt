package com.alhancv.musicbox.core.di

import com.alhancv.musicbox.core.network.LastFmApi
import com.alhancv.musicbox.features.music.data.repositories.MusicRepositoryImpl
import com.alhancv.musicbox.features.music.domain.usecases.GetMusicRecommendationsUseCase
import okhttp3.OkHttpClient // IMPORTANTE
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {
    // Esto le dice a Last.fm que somos la app MuseBox
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("User-Agent", "MuseBox/1.0")
                .build()
            chain.proceed(request)
        }
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://ws.audioscrobbler.com/")
        .client(client) // Conectamos el escudo
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val lastFmApi = retrofit.create(LastFmApi::class.java)

    val musicRepository by lazy { MusicRepositoryImpl(lastFmApi) }
    val getMusicRecommendationsUseCase by lazy { GetMusicRecommendationsUseCase(musicRepository) }
}