package io.github.taqien01.userlist.data.repository

import io.github.taqien01.userlist.data.api.ApiService
import io.github.taqien01.userlist.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl(
    private val apiService: ApiService
) : UserRepository {

    override suspend fun getUsers(): Flow<Result<List<User>>> = flow {
        try {
            val users = apiService.getUsers()
            emit(Result.success(users))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}