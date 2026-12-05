package com.joco.zadatak4.domain.usecase

import com.joco.zadatak4.data.repository.PostRepository
import javax.inject.Inject

class DeletePostUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend fun deletePost(id: String) {
        postRepository.deletePost(id)
    }
}