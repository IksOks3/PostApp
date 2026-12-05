package com.joco.zadatak4.domain.usecase

import com.joco.zadatak4.domain.Post
import com.joco.zadatak4.data.repository.PostRepository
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