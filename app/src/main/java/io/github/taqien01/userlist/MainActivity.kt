package io.github.taqien01.userlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.taqien01.userlist.presentation.screen.UserListScreen
import io.github.taqien01.userlist.presentation.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                val app = application as UserApplication
                val viewModel = viewModel<io.github.taqien01.userlist.presentation.viewmodel.UserViewModel>(
                    factory = UserViewModelFactory(app.userRepository)
                )

                UserListScreen(viewModel = viewModel)
            }
        }
    }
}