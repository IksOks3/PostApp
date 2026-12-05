package com.joco.zadatak4.domain.usecase

import com.joco.zadatak4.domain.Post
import com.joco.zadatak4.data.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun getPosts() : List<Post>{
        return postRepository.getPosts()
    }
}