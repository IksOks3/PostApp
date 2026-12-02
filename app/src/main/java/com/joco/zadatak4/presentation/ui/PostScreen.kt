package com.joco.zadatak4.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joco.zadatak4.data.State
import com.joco.zadatak4.presentation.viewmodel.PostsViewModel

@Composable
fun PostScreen(
    viewModel: PostsViewModel,
    onPostClick: (String) -> Unit
) {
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
                    Card(
                        onClick = { onPostClick(post.id) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = post.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(text = post.body)
                        }
                    }
                }
            }
        }

        is State.Error -> {
            Text(text = state.message)
        }
    }
}