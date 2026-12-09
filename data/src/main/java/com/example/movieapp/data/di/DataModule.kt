package com.example.movieapp.data.di

import com.example.movieapp.core.database.dao.FavoriteMovieDao
import com.example.movieapp.data.remote.OmdbApiService
import com.example.movieapp.data.repository.MovieRepositoryImpl
import com.example.movieapp.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideOmdbApiService(retrofit: Retrofit): OmdbApiService {
        return retrofit.create(OmdbApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideMovieRepository(
        apiService: OmdbApiService,
        favoriteMovieDao: FavoriteMovieDao
    ): MovieRepository {
        return MovieRepositoryImpl(apiService, favoriteMovieDao)
    }
}
