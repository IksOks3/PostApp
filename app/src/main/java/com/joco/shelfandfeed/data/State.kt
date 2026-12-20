package com.joco.shelfandfeed.data

sealed class State<T>{
    class Loading<T> : State<T>()
    data class Success<T>(val data : T) : State<T>()
    data class Error<T>(val message : String) : State<T>()
}