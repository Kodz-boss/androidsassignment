package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val priority: Priority = Priority.MEDIUM,
    val dueDate: Date? = null,
    val isCompleted: Boolean = false,
    val createdAt: Date = Date()
)

enum class Priority {
    LOW, MEDIUM, HIGH
}

