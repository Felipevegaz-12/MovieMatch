package com.softserveacademy.moviematch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class FavoriteMovie(
    @PrimaryKey val movieId: String,
    val title: String,
    val posterUrl: String,
    val year: Int,
    val rating: Double
)
