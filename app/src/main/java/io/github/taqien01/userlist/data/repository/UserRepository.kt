package io.github.taqien01.userlist.data.repository

import io.github.taqien01.userlist.data.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getUsers(): Flow<Result<List<User>>>
}