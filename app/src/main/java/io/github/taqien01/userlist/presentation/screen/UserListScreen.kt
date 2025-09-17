package io.github.taqien01.userlist.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.taqien01.userlist.R
import io.github.taqien01.userlist.data.model.User
import io.github.taqien01.userlist.presentation.components.ErrorState
import io.github.taqien01.userlist.presentation.components.LoadingIndicator
import io.github.taqien01.userlist.presentation.components.UserItem
import io.github.taqien01.userlist.presentation.state.UiState
import io.github.taqien01.userlist.presentation.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(
    viewModel: UserViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {


        when (uiState) {
            is UiState.Loading -> {
                LoadingIndicator()
            }
            
            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp, horizontal = 8.dp)
                ) {
                    items(
                        items = (uiState as UiState.Success<List<User>>).data,
                        key = { user -> user.id }
                    ) { user ->
                        UserItem(user = user)
                    }
                }
            }
            
            is UiState.Error -> {
                ErrorState(
                    message = (uiState as UiState.Error).message,
                    onRetry = { viewModel.retry() }
                )
            }
        }
    }
}