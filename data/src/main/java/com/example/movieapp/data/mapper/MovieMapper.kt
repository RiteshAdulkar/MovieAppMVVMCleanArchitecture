package com.example.movieapp.data.mapper

import com.example.movieapp.core.database.entity.FavoriteMovieEntity
import com.example.movieapp.data.remote.dto.MovieDetailDto
import com.example.movieapp.data.remote.dto.MovieDto
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.model.MovieDetail

fun MovieDto.mapToDomain(isFavorite: Boolean = false): Movie {
    return Movie(
        id = imdbID.orEmpty(),
        title = title.orEmpty(),
        year = year.orEmpty(),
        poster = poster.orEmpty(),
        type = type.orEmpty(),
        isFavorite = isFavorite
    )
}

fun MovieDetailDto.mapToDomain(isFavorite: Boolean = false): MovieDetail {
    return MovieDetail(
        id = imdbID.orEmpty(),
        title = title.orEmpty(),
        year = year.orEmpty(),
        rated = rated.orEmpty(),
        released = released.orEmpty(),
        runtime = runtime.orEmpty(),
        genre = genre.orEmpty(),
        director = director.orEmpty(),
        writer = writer.orEmpty(),
        actors = actors.orEmpty(),
        plot = plot.orEmpty(),
        poster = poster.orEmpty(),
        imdbRating = imdbRating.orEmpty(),
        imdbVotes = imdbVotes.orEmpty(),
        type = type.orEmpty(),
        isFavorite = isFavorite
    )
}

fun FavoriteMovieEntity.mapToDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        year = year,
        poster = poster,
        type = type,
        isFavorite = true
    )
}

fun Movie.mapToEntity(): FavoriteMovieEntity {
    return FavoriteMovieEntity(
        id = id,
        title = title,
        year = year,
        poster = poster,
        type = type
    )
}
