package com.example.movieapp.domain.usecase

import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.model.MovieDetail
import com.example.movieapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetPopularMoviesUseCaseTest {

    private lateinit var fakeRepository: FakeMovieRepository
    private lateinit var getPopularMoviesUseCase: GetPopularMoviesUseCase

    @Before
    fun setUp() {
        fakeRepository = FakeMovieRepository()
        getPopularMoviesUseCase = GetPopularMoviesUseCase(fakeRepository)
    }

    @Test
    fun `invoke should return list of popular movies when repository succeeds`() = runTest {
        val movies = listOf(
            Movie("tt0372784", "Batman Begins", "2005", "http://poster.jpg", "movie", false)
        )
        fakeRepository.popularMoviesResult = Result.success(movies)

        val result = getPopularMoviesUseCase("batman")

        assertTrue(result.isSuccess)
        assertEquals(movies, result.getOrNull())
    }

    @Test
    fun `invoke should return failure when repository fails`() = runTest {
        fakeRepository.popularMoviesResult = Result.failure(Exception("Network Error"))

        val result = getPopularMoviesUseCase("batman")

        assertTrue(result.isFailure)
        assertEquals("Network Error", result.exceptionOrNull()?.message)
    }
}

class FakeMovieRepository : MovieRepository {
    var popularMoviesResult: Result<List<Movie>> = Result.success(emptyList())
    var searchMoviesResult: Result<List<Movie>> = Result.success(emptyList())
    var movieDetailResult: Result<MovieDetail> = Result.failure(Exception("Not found"))

    override suspend fun getPopularMovies(query: String): Result<List<Movie>> = popularMoviesResult
    override suspend fun searchMovies(query: String): Result<List<Movie>> = searchMoviesResult
    override suspend fun getMovieDetails(id: String): Result<MovieDetail> = movieDetailResult

    override fun getFavoriteMovies(): Flow<List<Movie>> = flowOf(emptyList())
    override suspend fun toggleFavorite(movie: Movie) {}
    override suspend fun isFavorite(id: String): Boolean = false
}
