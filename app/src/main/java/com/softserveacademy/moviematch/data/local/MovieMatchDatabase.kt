package com.softserveacademy.moviematch.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.softserveacademy.moviematch.data.local.dao.FavoriteMovieDao
import com.softserveacademy.moviematch.data.local.entity.FavoriteMovie

@Database(entities = [FavoriteMovie::class], version = 1, exportSchema = false)
abstract class MovieMatchDatabase : RoomDatabase() {
    abstract fun favoriteMovieDao(): FavoriteMovieDao
}
