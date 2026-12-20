package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.data.repository.PostRepository
import javax.inject.Inject

class DeletePostUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun deletePost(id: String) {
        postRepository.deletePost(id)
    }
}