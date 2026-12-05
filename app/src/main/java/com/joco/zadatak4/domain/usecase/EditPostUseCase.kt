package com.joco.zadatak4.domain.usecase

import com.joco.zadatak4.domain.Post
import com.joco.zadatak4.data.repository.PostRepository
import javax.inject.Inject

class EditPostUseCase @Inject constructor (
    private val postRepository: PostRepository
){
    suspend fun editPost(id: String, body: Post): Post {
        return postRepository.editPost(id, body)
    }
}