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

@HiltViewModel
class PostsViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase,
) : ViewModel(){
    private val _posts = MutableStateFlow<State<List<Post>>>(State.Loading())
    val posts = _posts.asStateFlow()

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
