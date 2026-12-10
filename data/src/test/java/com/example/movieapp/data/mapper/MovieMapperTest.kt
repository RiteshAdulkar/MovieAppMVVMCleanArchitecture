package com.example.movieapp.data.mapper

import com.example.movieapp.data.remote.dto.MovieDetailDto
import com.example.movieapp.data.remote.dto.MovieDto
import com.example.movieapp.domain.model.Movie
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieMapperTest {

    @Test
    fun `MovieDto mapToDomain converts DTO to Movie model correctly`() {
        val dto = MovieDto(
            imdbID = "tt0372784",
            title = "Batman Begins",
            year = "2005",
            poster = "http://poster.jpg",
            type = "movie"
        )

        val domain = dto.mapToDomain(isFavorite = true)

        assertEquals("tt0372784", domain.id)
        assertEquals("Batman Begins", domain.title)
        assertEquals("2005", domain.year)
        assertEquals("http://poster.jpg", domain.poster)
        assertEquals("movie", domain.type)
        assertTrue(domain.isFavorite)
    }

    @Test
    fun `MovieDetailDto mapToDomain converts Detail DTO to MovieDetail model correctly`() {
        val dto = MovieDetailDto(
            imdbID = "tt0372784",
            title = "Batman Begins",
            year = "2005",
            rated = "PG-13",
            released = "15 Jun 2005",
            runtime = "140 min",
            genre = "Action",
            director = "Christopher Nolan",
            writer = "David S. Goyer",
            actors = "Christian Bale, Michael Caine",
            plot = "After training...",
            poster = "http://poster.jpg",
            imdbRating = "8.2",
            imdbVotes = "1,450,000",
            type = "movie",
            response = "True",
            error = null
        )

        val domain = dto.mapToDomain(isFavorite = false)

        assertEquals("tt0372784", domain.id)
        assertEquals("Christian Bale, Michael Caine", domain.actors)
        assertEquals("Christopher Nolan", domain.director)
        assertEquals("8.2", domain.imdbRating)
    }

    @Test
    fun `FavoriteMovieEntity mapToDomain and Movie mapToEntity convert bidirectionally`() {
        val movie = Movie("tt0372784", "Batman Begins", "2005", "http://poster.jpg", "movie", true)

        val entity = movie.mapToEntity()
        val mappedMovie = entity.mapToDomain()

        assertEquals(movie.id, entity.id)
        assertEquals(movie.id, mappedMovie.id)
        assertTrue(mappedMovie.isFavorite)
    }
}
