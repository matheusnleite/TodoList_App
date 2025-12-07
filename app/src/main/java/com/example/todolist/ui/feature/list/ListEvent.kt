package com.example.todolist.ui.feature.list

sealed interface ListEvent {
    data class DeleteTodo(val id: Long) : ListEvent
    data class CompleteChaged(val id: Long, val isCompleted: Boolean) : ListEvent
    data class AddEditTodo(val id: Long?) : ListEvent
}