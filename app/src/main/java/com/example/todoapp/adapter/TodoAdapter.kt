package com.example.todoapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.data.Priority
import com.example.todoapp.data.Todo
import java.text.SimpleDateFormat
import java.util.*

class TodoAdapter(
    private var todos: List<Todo>,
    private val onTodoClick: (Todo) -> Unit,
    private val onEditClick: (Todo) -> Unit,
    private val onDeleteClick: (Todo) -> Unit,
    private val onCheckboxClick: (Todo, Boolean) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBoxCompleted: CheckBox = itemView.findViewById(R.id.checkBoxCompleted)
        val textViewTitle: TextView = itemView.findViewById(R.id.textViewTitle)
        val textViewDescription: TextView = itemView.findViewById(R.id.textViewDescription)
        val textViewDueDate: TextView = itemView.findViewById(R.id.textViewDueDate)
        val priorityIndicator: View = itemView.findViewById(R.id.priorityIndicator)
        val buttonEdit: ImageButton = itemView.findViewById(R.id.buttonEdit)
        val buttonDelete: ImageButton = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todos[position]
        val context = holder.itemView.context

        holder.textViewTitle.text = todo.title
        holder.textViewDescription.text = todo.description
        holder.checkBoxCompleted.isChecked = todo.isCompleted

        // Set priority indicator color
        val priorityColor = when (todo.priority) {
            Priority.HIGH -> context.getColor(R.color.priority_high)
            Priority.MEDIUM -> context.getColor(R.color.priority_medium)
            Priority.LOW -> context.getColor(R.color.priority_low)
        }
        holder.priorityIndicator.setBackgroundColor(priorityColor)

        // Format and display due date
        if (todo.dueDate != null) {
            val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            holder.textViewDueDate.text = "Due: ${dateFormat.format(todo.dueDate)}"
            holder.textViewDueDate.visibility = View.VISIBLE
        } else {
            holder.textViewDueDate.visibility = View.GONE
        }

        // Apply completed styling
        if (todo.isCompleted) {
            holder.textViewTitle.setTextColor(context.getColor(R.color.completed_todo))
            holder.textViewDescription.setTextColor(context.getColor(R.color.completed_todo))
            holder.textViewTitle.paintFlags = holder.textViewTitle.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.textViewTitle.setTextColor(context.getColor(R.color.black))
            holder.textViewDescription.setTextColor(context.getColor(R.color.black))
            holder.textViewTitle.paintFlags = holder.textViewTitle.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        // Set click listeners
        holder.itemView.setOnClickListener { onTodoClick(todo) }
        holder.checkBoxCompleted.setOnClickListener { 
            onCheckboxClick(todo, holder.checkBoxCompleted.isChecked)
        }
        holder.buttonEdit.setOnClickListener { onEditClick(todo) }
        holder.buttonDelete.setOnClickListener { onDeleteClick(todo) }
    }

    override fun getItemCount() = todos.size

    fun updateTodos(newTodos: List<Todo>) {
        todos = newTodos
        notifyDataSetChanged()
    }
}
