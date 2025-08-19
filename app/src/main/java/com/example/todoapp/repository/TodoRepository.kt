package com.example.todoapp.repository

import androidx.lifecycle.LiveData
import com.example.todoapp.data.Todo
import com.example.todoapp.data.TodoDao

class TodoRepository(private val todoDao: TodoDao) {

    val allTodos: LiveData<List<Todo>> = todoDao.getAllTodos()
    val activeTodos: LiveData<List<Todo>> = todoDao.getActiveTodos()
    val completedTodos: LiveData<List<Todo>> = todoDao.getCompletedTodos()

    suspend fun insert(todo: Todo): Long {
        return todoDao.insertTodo(todo)
    }

    suspend fun update(todo: Todo) {
        todoDao.updateTodo(todo)
    }

    suspend fun delete(todo: Todo) {
        todoDao.deleteTodo(todo)
    }

    suspend fun deleteCompletedTodos() {
        todoDao.deleteCompletedTodos()
    }

    suspend fun updateTodoCompletion(todoId: Long, isCompleted: Boolean) {
        todoDao.updateTodoCompletion(todoId, isCompleted)
    }
}

