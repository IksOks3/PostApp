package com.joco.shelfandfeed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.joco.shelfandfeed.data.State
import com.joco.shelfandfeed.presentation.ui.CreatePostScreen
import com.joco.shelfandfeed.presentation.ui.PostDetailsScreen
import com.joco.shelfandfeed.presentation.ui.PostScreen
import com.joco.shelfandfeed.presentation.ui.SplashScreen
import com.joco.shelfandfeed.presentation.ui.book.AddBookScreen
import com.joco.shelfandfeed.presentation.ui.book.BookScreen
import com.joco.shelfandfeed.presentation.ui.category.AddCategoryScreen
import com.joco.shelfandfeed.presentation.ui.category.CategoriesScreen
import com.joco.shelfandfeed.presentation.viewmodel.CreatePostStatus
import com.joco.shelfandfeed.presentation.viewmodel.PostDetailsViewModel
import com.joco.shelfandfeed.presentation.viewmodel.PostsViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import android.util.Log
import com.joco.shelfandfeed.data.preferences.AppPreferences
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val postsViewModel: PostsViewModel by viewModels()
    private val postDetailsViewModel: PostDetailsViewModel by viewModels()

    @Inject
    lateinit var appPreferences: AppPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val firstLaunch = appPreferences.isFirstLaunch()
        Log.d("AppLaunch", "Prvo pokretanje: $firstLaunch")

        if (firstLaunch) {
            appPreferences.markFirstLaunchCompleted()
        }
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
            var showAddBook by rememberSaveable { mutableStateOf(false) }
            var showAddCategory by rememberSaveable { mutableStateOf(false) }

            val createPostStatus =
                postsViewModel.createPostStatus.collectAsState().value

            val showPostsTopBar =
                selectedTab == "Posts" && !showCreatePost && selectedPostId.isEmpty()

            val showBooksTopBar = selectedTab == "Books" && !showAddBook
            val showCategoriesTopBar = selectedTab == "Categories"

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

            BackHandler(enabled = showCategoriesTopBar && showAddCategory) {
                showAddCategory = false
            }

            Scaffold(
                topBar = {
                    if (showPostsTopBar || showBooksTopBar || showCategoriesTopBar) {
                        val canAdd = if (showPostsTopBar) {
                            postsViewModel.posts.collectAsState().value is State.Success
                        } else {
                            true
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF93C8EF))
                                .statusBarsPadding()
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when {
                                    showCategoriesTopBar -> "Kategorije"
                                    showBooksTopBar -> "Knjige"
                                    else -> "Posts"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF123B63),
                                modifier = Modifier.weight(1f)
                            )

                            if (showCategoriesTopBar) {
                                if (showAddCategory) {
                                    TextButton(onClick = { showAddCategory = false }) {
                                        Text("Nazad")
                                    }
                                }
                            } else {
                                FilledIconButton(
                                    onClick = {
                                        if (showBooksTopBar) {
                                            showAddBook = true
                                        } else {
                                            postsViewModel.resetCreatePostStatus()
                                            showCreatePost = true
                                        }
                                    },
                                    enabled = canAdd,
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = Color(0xFFB7DDF5),
                                        contentColor = Color(0xFF123B63)
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = if (showBooksTopBar) "Dodaj knjigu" else "Dodaj novi post"
                                    )
                                }
                            }
                        }
                    }
                },
                bottomBar = {
                    if (
                        !showCreatePost &&
                        selectedPostId.isEmpty() &&
                        !showAddBook &&
                        !showAddCategory
                    ) {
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

                            NavigationBarItem(
                                selected = selectedTab == "Categories",
                                onClick = { selectedTab = "Categories" },
                                icon = { Text("▦") },
                                label = { Text("Kategorije") }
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

                        selectedTab == "Books" && showAddBook -> {
                            AddBookScreen(onBack = { showAddBook = false })
                        }

                        selectedTab == "Books" -> {
                            BookScreen()
                        }

                        selectedTab == "Categories" -> {
                            if (showAddCategory) {
                                AddCategoryScreen(
                                    onCategorySaved = { showAddCategory = false }
                                )
                            } else {
                                CategoriesScreen(
                                    onAddCategoryClick = { showAddCategory = true }
                                )
                            }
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
