package com.joco.shelfandfeed.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.presentation.viewmodel.EditPostStatus
import com.joco.shelfandfeed.presentation.viewmodel.PostsViewModel

@Composable
fun EditablePostsScreen(
    post: Post,
    viewModel: PostsViewModel,
    onDismiss: () -> Unit
) {
    var title by rememberSaveable(post.id) { mutableStateOf(post.title) }
    var body by rememberSaveable(post.id) { mutableStateOf(post.body) }
    var userId by rememberSaveable(post.id) { mutableStateOf(post.userId) }

    val editStatus by viewModel.editPostStatus.collectAsState()
    val isSaving = editStatus == EditPostStatus.SAVING
    val isFormValid = title.isNotBlank() &&
            body.isNotBlank() &&
            userId.trim().toIntOrNull() != null

    LaunchedEffect(editStatus) {
        if (editStatus == EditPostStatus.SUCCESS) {
            onDismiss()
        }
    }

    AlertDialog(
        onDismissRequest = {
            if (!isSaving) onDismiss()
        },
        title = { Text("Uredi objavu") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Naslov") },
                    singleLine = true,
                    enabled = !isSaving
                )

                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Tekst") },
                    enabled = !isSaving
                )

                OutlinedTextField(
                    value = userId,
                    onValueChange = { userId = it },
                    label = { Text("ID korisnika") },
                    singleLine = true,
                    enabled = !isSaving
                )

                if (editStatus == EditPostStatus.ERROR) {
                    Text(
                        text = "Izmjena nije uspjela. Pokušaj ponovo.",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = !isSaving && isFormValid,
                onClick = {
                    val updatedPost = post.copy(
                        title = title.trim(),
                        body = body.trim(),
                        userId = userId.trim()
                    )
                    viewModel.editPost(post.id, updatedPost)
                }
            ) {
                Text(if (isSaving) "Čuvanje…" else "Submit")
            }
        },
        dismissButton = {
            TextButton(
                enabled = !isSaving,
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}