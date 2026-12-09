package com.example.movieapp.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.movieapp.core.database.dao.FavoriteMovieDao
import com.example.movieapp.core.database.entity.FavoriteMovieEntity

@Database(entities = [FavoriteMovieEntity::class], version = 1, exportSchema = false)
abstract class MovieDatabase : RoomDatabase() {
    abstract val favoriteMovieDao: FavoriteMovieDao

    companion object {
        const val DATABASE_NAME = "movie_db"
    }
}
