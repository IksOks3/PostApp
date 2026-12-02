package com.joco.zadatak4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.joco.zadatak4.presentation.ui.PostDetailsScreen
import com.joco.zadatak4.presentation.ui.PostScreen
import com.joco.zadatak4.presentation.viewmodel.PostDetailsViewModel
import com.joco.zadatak4.presentation.viewmodel.PostsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val postsViewModel: PostsViewModel by viewModels()
    private val postDetailsViewModel: PostDetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var selectedPostId by rememberSaveable { mutableStateOf("") }

            BackHandler(enabled = selectedPostId.isNotEmpty()) {
                selectedPostId = ""
            }

            Scaffold { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (selectedPostId.isEmpty()) {
                        PostScreen(
                            viewModel = postsViewModel,
                            onPostClick = { postId ->
                                selectedPostId = postId
                            }
                        )
                    } else {
                        PostDetailsScreen(
                            postId = selectedPostId,
                            viewModel = postDetailsViewModel,
                            onBack = { selectedPostId = "" }
                        )
                    }
                }
            }
        }
    }
}