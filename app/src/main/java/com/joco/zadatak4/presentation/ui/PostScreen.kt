package com.joco.zadatak4.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.unit.dp
import com.joco.zadatak4.data.State
import com.joco.zadatak4.presentation.viewmodel.PostsViewModel

@Composable
fun PostScreen(viewModel: PostsViewModel) {
    val state = viewModel.posts.collectAsState().value

    when (state) {
        is State.Loading -> {
            CircularProgressIndicator()
        }

        is State.Success -> {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.data) { post ->
                    Text(text = post.title)
                }
            }
        }

        is State.Error -> {
            Text(text = state.message)
        }
    }
}