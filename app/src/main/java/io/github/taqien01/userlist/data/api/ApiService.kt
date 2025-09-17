package io.github.taqien01.userlist.data.api

import io.github.taqien01.userlist.data.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}