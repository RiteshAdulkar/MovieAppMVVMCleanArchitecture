package com.example.movieapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MovieSearchResponseDto(
    @SerializedName("Search") val search: List<MovieDto>?,
    @SerializedName("totalResults") val totalResults: String?,
    @SerializedName("Response") val response: String?,
    @SerializedName("Error") val error: String?
)
