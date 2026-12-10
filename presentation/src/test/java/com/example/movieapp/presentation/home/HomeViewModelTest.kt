package com.example.movieapp.presentation.home

import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.model.MovieDetail
import com.example.movieapp.domain.repository.MovieRepository
import com.example.movieapp.domain.usecase.GetPopularMoviesUseCase
import com.example.movieapp.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private lateinit var fakeRepository: FakeMovieRepository
    private lateinit var getPopularMoviesUseCase: GetPopularMoviesUseCase
    private lateinit var toggleFavoriteUseCase: ToggleFavoriteUseCase
    private lateinit var viewModel: HomeViewModel
    private val testDispatcher: TestDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakeRepository = FakeMovieRepository()
        getPopularMoviesUseCase = GetPopularMoviesUseCase(fakeRepository)
        toggleFavoriteUseCase = ToggleFavoriteUseCase(fakeRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadMovies updates state with movies when use case succeeds`() = runTest {
        val movies = listOf(
            Movie("tt0372784", "Batman Begins", "2005", "http://poster.jpg", "movie", false)
        )
        fakeRepository.popularMoviesResult = Result.success(movies)

        viewModel = HomeViewModel(getPopularMoviesUseCase, toggleFavoriteUseCase)

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(movies, state.movies)
        assertEquals("marvel", state.selectedCategory)
    }

    @Test
    fun `loadMovies updates state with error when use case fails`() = runTest {
        fakeRepository.popularMoviesResult = Result.failure(Exception("API Error"))

        viewModel = HomeViewModel(getPopularMoviesUseCase, toggleFavoriteUseCase)

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals("API Error", state.error)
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
