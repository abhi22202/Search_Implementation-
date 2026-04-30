package com.example.neso_search.network

import com.example.neso_search.data.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers():List<User>
}