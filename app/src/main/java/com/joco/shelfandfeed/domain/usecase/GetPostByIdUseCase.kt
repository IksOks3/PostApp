package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.data.repository.PostRepository
import javax.inject.Inject

class GetPostByIdUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun getPostById(id: String) : Post{
        return postRepository.getPostById(id)
    }
}