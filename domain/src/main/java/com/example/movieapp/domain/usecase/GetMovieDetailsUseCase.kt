package com.example.movieapp.domain.usecase

import com.example.movieapp.domain.model.MovieDetail
import com.example.movieapp.domain.repository.MovieRepository
import javax.inject.Inject

class GetMovieDetailsUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(id: String): Result<MovieDetail> {
        return repository.getMovieDetails(id)
    }
}
