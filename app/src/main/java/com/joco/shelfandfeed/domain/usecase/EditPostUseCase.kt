package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.data.repository.PostRepository
import javax.inject.Inject

class EditPostUseCase @Inject constructor (
    private val postRepository: PostRepository
){
    suspend fun editPost(id: String, body: Post): Post {
        return postRepository.editPost(id, body)
    }
}