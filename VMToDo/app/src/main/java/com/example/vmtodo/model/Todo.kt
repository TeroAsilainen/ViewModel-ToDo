package com.example.vmtodo.model

import retrofit2.http.GET

data class Success(
    val todos: List<Todo>
)

data class Todo(
    var userId: Int,
    var id: Int,
    var title: String,
    var completed: Boolean
)
