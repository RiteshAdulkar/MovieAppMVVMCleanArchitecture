package com.example.movieapp.data.repository

import com.example.movieapp.core.database.dao.FavoriteMovieDao
import com.example.movieapp.data.mapper.mapToDomain
import com.example.movieapp.data.mapper.mapToEntity
import com.example.movieapp.data.remote.OmdbApiService
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.model.MovieDetail
import com.example.movieapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: OmdbApiService,
    private val favoriteMovieDao: FavoriteMovieDao
) : MovieRepository {

    override suspend fun getPopularMovies(query: String): Result<List<Movie>> {
        return try {
            val response = apiService.searchMovies(query)
            if (response.response == "True" && response.search != null) {
                val movies = response.search.map { dto ->
                    val isFav = favoriteMovieDao.isFavorite(dto.imdbID.orEmpty())
                    dto.mapToDomain(isFav)
                }
                Result.success(movies)
            } else {
                Result.failure(Exception(response.error ?: "Failed to fetch popular movies"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun searchMovies(query: String): Result<List<Movie>> {
        return try {
            val response = apiService.searchMovies(query)
            if (response.response == "True" && response.search != null) {
                val movies = response.search.map { dto ->
                    val isFav = favoriteMovieDao.isFavorite(dto.imdbID.orEmpty())
                    dto.mapToDomain(isFav)
                }
                Result.success(movies)
            } else {
                Result.failure(Exception(response.error ?: "No movies found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMovieDetails(id: String): Result<MovieDetail> {
        return try {
            val dto = apiService.getMovieDetails(id)
            if (dto.response == "True") {
                val isFav = favoriteMovieDao.isFavorite(id)
                val detail = dto.mapToDomain(isFav)
                Result.success(detail)
            } else {
                Result.failure(Exception(dto.error ?: "Failed to fetch movie details"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteMovies(): Flow<List<Movie>> {
        return favoriteMovieDao.getFavoriteMovies().map { entities ->
            entities.map { it.mapToDomain() }
        }
    }

    override suspend fun toggleFavorite(movie: Movie) {
        val isFav = favoriteMovieDao.isFavorite(movie.id)
        if (isFav) {
            favoriteMovieDao.deleteFavoriteById(movie.id)
        } else {
            favoriteMovieDao.insertFavorite(movie.mapToEntity())
        }
    }

    override suspend fun isFavorite(id: String): Boolean {
        return favoriteMovieDao.isFavorite(id)
    }
}
