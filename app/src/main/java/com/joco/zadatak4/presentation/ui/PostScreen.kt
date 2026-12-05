package com.joco.zadatak4.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joco.zadatak4.data.State
import com.joco.zadatak4.presentation.viewmodel.PostsViewModel
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.joco.zadatak4.domain.Post

@Composable
fun PostScreen(
    viewModel: PostsViewModel,
    onPostClick: (String) -> Unit,
    onAddPost: () -> Unit,
) {
    val state = viewModel.posts.collectAsState().value
    val isDeleting = viewModel.isDeleting.collectAsState().value
    val deleteError = viewModel.deleteError.collectAsState().value
    var editingPostId by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Posts",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = onAddPost,
                enabled = state is State.Success
            ) {
                Text("Dodaj novi post")
            }
        }

        if (deleteError.isNotEmpty()) {
            Text(
                text = deleteError,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        when (state) {
            is State.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            }

            is State.Success -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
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

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { viewModel.deletePost(post) },
                                    enabled = !isDeleting
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = null,
                                        tint = Color(0xFFFF0000)
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        viewModel.resetEditPostStatus()
                                        editingPostId = post.id
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = null,
                                        tint = Color(0xFF7054B6)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            is State.Error -> {
                Text(
                    text = state.message,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
    if (state is State.Success && editingPostId.isNotEmpty()) {
        val postToEdit = state.data.find { it.id == editingPostId }

        if (postToEdit != null) {
            EditablePostsScreen(
                post = postToEdit,
                viewModel = viewModel,
                onDismiss = { editingPostId = "" }
            )
        }
    }
}