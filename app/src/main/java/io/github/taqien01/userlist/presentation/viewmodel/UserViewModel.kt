package io.github.taqien01.userlist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.taqien01.userlist.data.model.User
import io.github.taqien01.userlist.data.repository.UserRepository
import io.github.taqien01.userlist.presentation.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class UserViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<User>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<User>>> = _uiState.asStateFlow()

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            userRepository.getUsers()
                .catch { exception ->
                    _uiState.value = UiState.Error(
                        exception.message ?: "An unexpected error occurred"
                    )
                }
                .collect { result ->
                    result.fold(
                        onSuccess = { users ->
                            _uiState.value = UiState.Success(users)
                        },
                        onFailure = { exception ->
                            _uiState.value = UiState.Error(
                                exception.message ?: "An unexpected error occurred"
                            )
                        }
                    )
                }
        }
    }

    fun retry() {
        fetchUsers()
    }
}