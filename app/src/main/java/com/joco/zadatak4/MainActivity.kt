package com.joco.zadatak4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.joco.zadatak4.presentation.ui.CreatePostScreen
import com.joco.zadatak4.presentation.ui.PostDetailsScreen
import com.joco.zadatak4.presentation.ui.PostScreen
import com.joco.zadatak4.presentation.ui.SplashScreen
import com.joco.zadatak4.presentation.viewmodel.CreatePostStatus
import com.joco.zadatak4.presentation.viewmodel.PostDetailsViewModel
import com.joco.zadatak4.presentation.viewmodel.PostsViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import com.joco.zadatak4.data.State
import com.joco.zadatak4.presentation.ui.book.BookScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val postsViewModel: PostsViewModel by viewModels()
    private val postDetailsViewModel: PostDetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var showSplash by rememberSaveable { mutableStateOf(true) }

            if (showSplash) {
                SplashScreen(onFinished = { showSplash = false })
                return@setContent
            }

            var selectedPostId by rememberSaveable { mutableStateOf("") }
            var showCreatePost by rememberSaveable { mutableStateOf(false) }
            var selectedTab by rememberSaveable { mutableStateOf("Posts") }

            val createPostStatus =
                postsViewModel.createPostStatus.collectAsState().value

            LaunchedEffect(createPostStatus) {
                if (createPostStatus == CreatePostStatus.SUCCESS) {
                    showCreatePost = false
                    postsViewModel.resetCreatePostStatus()
                }
            }

            BackHandler(enabled = showCreatePost || selectedPostId.isNotEmpty()) {
                if (showCreatePost) {
                    if (createPostStatus != CreatePostStatus.SAVING) {
                        showCreatePost = false
                    }
                } else {
                    selectedPostId = ""
                }
            }

            Scaffold(
                topBar = {
                    if (selectedTab == "Posts" && !showCreatePost && selectedPostId.isEmpty()) {
                        val postsState = postsViewModel.posts.collectAsState().value

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF93C8EF))
                                .statusBarsPadding()
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Posts",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF123B63),
                                modifier = Modifier.weight(1f)
                            )

                            Button(
                                onClick = {
                                    postsViewModel.resetCreatePostStatus()
                                    showCreatePost = true
                                },
                                enabled = postsState is State.Success,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFB7DDF5),
                                    contentColor = Color(0xFF123B63)
                                )
                            ) {
                                Text("+ Dodaj novi post")
                            }
                        }
                    }
                },
                bottomBar = {
                    if (!showCreatePost && selectedPostId.isEmpty()) {
                        NavigationBar {
                            NavigationBarItem(
                                selected = selectedTab == "Home",
                                onClick = { selectedTab = "Home" },
                                icon = { Text("⌂") },
                                label = { Text("Home") }
                            )

                            NavigationBarItem(
                                selected = selectedTab == "Posts",
                                onClick = { selectedTab = "Posts" },
                                icon = { Text("☰") },
                                label = { Text("Posts") }
                            )

                            NavigationBarItem(
                                selected = selectedTab == "Books",
                                onClick = { selectedTab = "Books" },
                                icon = { Text("▤") },
                                label = { Text("Knjige") }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when {
                        showCreatePost -> {
                            CreatePostScreen(
                                onCreatePost = { title, body ->
                                    postsViewModel.createPost(title, body)
                                },
                                onBack = { showCreatePost = false },
                                isSaving = createPostStatus == CreatePostStatus.SAVING,
                                showError = createPostStatus == CreatePostStatus.ERROR
                            )
                        }

                        selectedPostId.isNotEmpty() -> {
                            PostDetailsScreen(
                                postId = selectedPostId,
                                viewModel = postDetailsViewModel,
                                onBack = { selectedPostId = "" }
                            )
                        }

                        selectedTab == "Home" -> {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Button(
                                    onClick = { selectedTab = "Posts" },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF93C8EF),
                                        contentColor = Color(0xFF123B63)
                                    )
                                ) {
                                    Text("Otvori postove")
                                }
                            }
                        }

                        selectedTab == "Books" -> {
                            BookScreen()
                        }

                        else -> {
                            PostScreen(
                                viewModel = postsViewModel,
                                onPostClick = { postId ->
                                    selectedPostId = postId
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}