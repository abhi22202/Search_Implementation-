package com.example.neso_search.repository

import com.example.neso_search.network.RetrofitInstance

class UserRepository {

    suspend fun getUsers() = RetrofitInstance.api.getUsers()
}