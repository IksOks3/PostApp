package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.data.repository.PostRepository
import javax.inject.Inject

class CreatePostUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun createPost(
        title: String,
        body: String,
        userId: Int
    ): Post {
        return postRepository.createPost(title, body, userId)
    }
}