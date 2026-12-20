package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.data.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun getPosts() : List<Post>{
        return postRepository.getPosts()
    }
}