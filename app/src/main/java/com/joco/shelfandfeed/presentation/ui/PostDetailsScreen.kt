package com.joco.shelfandfeed.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.joco.shelfandfeed.data.State
import com.joco.shelfandfeed.presentation.viewmodel.PostDetailsViewModel

@Composable
fun PostDetailsScreen(
    postId: String,
    viewModel: PostDetailsViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(postId) {
        viewModel.loadPost(postId)
    }

    val state = viewModel.post.collectAsState().value

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextButton(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF93C8EF),
                    contentColor = Color(0xFF123B63)
                )
            ) {
                Text("← Nazad")
            }

            Text(
                text = "Detalji posta",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        when (state) {
            is State.Loading -> {
                CircularProgressIndicator()
            }

            is State.Success -> {
                val post = state.data

                Text(
                    text = post.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(text = "ID posta: ${post.id}")
                Text(text = "ID korisnika: ${post.userId}")
                Text(text = post.body)
            }

            is State.Error -> {
                Text(text = state.message)
            }
        }
    }
}