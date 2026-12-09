package com.example.movieapp.domain.usecase

import com.example.movieapp.domain.repository.MovieRepository
import javax.inject.Inject

class CheckIsFavoriteUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(id: String): Boolean {
        return repository.isFavorite(id)
    }
}
