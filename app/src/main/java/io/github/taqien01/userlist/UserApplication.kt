package io.github.taqien01.userlist

import android.app.Application
import io.github.taqien01.userlist.data.api.NetworkService
import io.github.taqien01.userlist.data.repository.UserRepository
import io.github.taqien01.userlist.data.repository.UserRepositoryImpl

class UserApplication : Application() {
    
    // Manual dependency management
    val userRepository: UserRepository by lazy {
        UserRepositoryImpl(NetworkService.apiService)
    }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
    
    companion object {
        lateinit var instance: UserApplication
            private set
    }
}