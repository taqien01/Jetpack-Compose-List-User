# UserList Android App

A modern Android application built with Jetpack Compose that displays a list of users fetched from a REST API using Retrofit and Kotlin Coroutines, following the MVVM architecture pattern.

<img src="preview/preview.png" width="500em" />

## API

The app fetches user data from [JSONPlaceholder](https://jsonplaceholder.typicode.com/):
- Endpoint: `https://jsonplaceholder.typicode.com/users`
- Returns a list of user objects with information like id, name, email.

## Building and Running

1. Clone or open the project in Android Studio
2. Sync Gradle dependencies
3. Run the app on an emulator or physical device
4. The app will automatically fetch and display users from the API

### MVVM Pattern Implementation
- **Model**: User data classes with Retrofit annotations
- **View**: Jetpack Compose UI components
- **ViewModel**: State management with Kotlin Coroutines and StateFlow