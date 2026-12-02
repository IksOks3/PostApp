package com.joco.zadatak4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joco.zadatak4.domain.Post
import com.joco.zadatak4.domain.usecase.GetPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.joco.zadatak4.data.State
import androidx.lifecycle.viewModelScope
import com.joco.zadatak4.domain.usecase.CreatePostUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

enum class CreatePostStatus {
    IDLE,
    SAVING,
    SUCCESS,
    ERROR
}

@HiltViewModel
class PostsViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase,
    private val createPostUseCase: CreatePostUseCase,
) : ViewModel(){
    private val _posts = MutableStateFlow<State<List<Post>>>(State.Loading())
    val posts = _posts.asStateFlow()

    private val _createPostStatus = MutableStateFlow(CreatePostStatus.IDLE)
    val createPostStatus = _createPostStatus.asStateFlow()

    fun createPost(title: String, body: String) {
        if (_createPostStatus.value == CreatePostStatus.SAVING) return

        _createPostStatus.value = CreatePostStatus.SAVING

        viewModelScope.launch {
            try {
                val newPost = createPostUseCase.createPost(
                    title = title,
                    body = body,
                    userId = 1
                )

                val currentState = _posts.value

                val currentPosts = if (currentState is State.Success) {
                    currentState.data
                } else {
                    emptyList<Post>()
                }

                _posts.value = State.Success(listOf(newPost) + currentPosts)
                _createPostStatus.value = CreatePostStatus.SUCCESS
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _createPostStatus.value = CreatePostStatus.ERROR
            }
        }
    }

    fun resetCreatePostStatus() {
        _createPostStatus.value = CreatePostStatus.IDLE
    }

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            _posts.value = State.Loading()
            try {
                val postsList = getPostsUseCase.getPosts()
                _posts.value = State.Success(postsList)
            } catch (e: Exception) {
                _posts.value = State.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
