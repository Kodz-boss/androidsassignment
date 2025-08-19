package com.example.todoapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.adapter.TodoAdapter
import com.example.todoapp.data.Priority
import com.example.todoapp.data.Todo
import com.example.todoapp.databinding.ActivityMainBinding
import com.example.todoapp.viewmodel.TodoViewModel
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var todoViewModel: TodoViewModel
    private lateinit var todoAdapter: TodoAdapter
    private var editingTodo: Todo? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupViewModel()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            emptyList(),
            onTodoClick = { todo -> showTodoDetails(todo) },
            onEditClick = { todo -> showAddEditDialog(todo) },
            onDeleteClick = { todo -> showDeleteConfirmation(todo) },
            onCheckboxClick = { todo, isChecked -> updateTodoCompletion(todo, isChecked) }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = todoAdapter
        }
    }

    private fun setupViewModel() {
        todoViewModel = ViewModelProvider(this)[TodoViewModel::class.java]
        todoViewModel.allTodos.observe(this) { todos ->
            todoAdapter.updateTodos(todos)
            updateEmptyState(todos.isEmpty())
        }
    }

    private fun setupClickListeners() {
        binding.fabAddTodo.setOnClickListener {
            showAddEditDialog()
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.emptyStateText.visibility = if (isEmpty) View.VISIBLE else View.GONE
    }

    private fun showAddEditDialog(todo: Todo? = null) {
        editingTodo = todo
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_edit_todo, null)
        
        val editTextTitle = dialogView.findViewById<EditText>(R.id.editTextTitle)
        val editTextDescription = dialogView.findViewById<EditText>(R.id.editTextDescription)
        val radioGroupPriority = dialogView.findViewById<RadioGroup>(R.id.radioGroupPriority)
        val radioButtonLow = dialogView.findViewById<RadioButton>(R.id.radioButtonLow)
        val radioButtonMedium = dialogView.findViewById<RadioButton>(R.id.radioButtonMedium)
        val radioButtonHigh = dialogView.findViewById<RadioButton>(R.id.radioButtonHigh)
        val buttonToday = dialogView.findViewById<Button>(R.id.buttonToday)
        val buttonTomorrow = dialogView.findViewById<Button>(R.id.buttonTomorrow)
        val buttonNextWeek = dialogView.findViewById<Button>(R.id.buttonNextWeek)
        val buttonCustomDate = dialogView.findViewById<Button>(R.id.buttonCustomDate)
        val textViewSelectedDate = dialogView.findViewById<TextView>(R.id.textViewSelectedDate)

        var selectedDate: Date? = null

        // Pre-fill fields if editing
        todo?.let {
            editTextTitle.setText(it.title)
            editTextDescription.setText(it.description)
            selectedDate = it.dueDate
            
            when (it.priority) {
                Priority.LOW -> radioButtonLow.isChecked = true
                Priority.MEDIUM -> radioButtonMedium.isChecked = true
                Priority.HIGH -> radioButtonHigh.isChecked = true
            }
        }

        // Date selection logic
        fun updateSelectedDateText() {
            if (selectedDate != null) {
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                textViewSelectedDate.text = "Selected: ${dateFormat.format(selectedDate!!)}"
                textViewSelectedDate.visibility = View.VISIBLE
            } else {
                textViewSelectedDate.visibility = View.GONE
            }
        }

        buttonToday.setOnClickListener {
            selectedDate = Calendar.getInstance().time
            updateSelectedDateText()
        }

        buttonTomorrow.setOnClickListener {
            val calendar = Calendar.getInstance()
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            selectedDate = calendar.time
            updateSelectedDateText()
        }

        buttonNextWeek.setOnClickListener {
            val calendar = Calendar.getInstance()
            calendar.add(Calendar.WEEK_OF_YEAR, 1)
            selectedDate = calendar.time
            updateSelectedDateText()
        }

        buttonCustomDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    calendar.set(year, month, dayOfMonth)
                    selectedDate = calendar.time
                    updateSelectedDateText()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        updateSelectedDateText()

        val dialog = AlertDialog.Builder(this)
            .setTitle(if (todo == null) getString(R.string.add_todo) else getString(R.string.edit_todo))
            .setView(dialogView)
            .setPositiveButton(getString(R.string.save)) { _, _ ->
                val title = editTextTitle.text.toString().trim()
                if (title.isEmpty()) {
                    Toast.makeText(this, getString(R.string.enter_title), Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val description = editTextDescription.text.toString().trim()
                val priority = when (radioGroupPriority.checkedRadioButtonId) {
                    R.id.radioButtonLow -> Priority.LOW
                    R.id.radioButtonMedium -> Priority.MEDIUM
                    R.id.radioButtonHigh -> Priority.HIGH
                    else -> Priority.MEDIUM
                }

                if (todo == null) {
                    // Add new todo
                    val newTodo = Todo(
                        title = title,
                        description = description,
                        priority = priority,
                        dueDate = selectedDate
                    )
                    todoViewModel.insert(newTodo)
                    showSnackbar(getString(R.string.todo_added))
                } else {
                    // Update existing todo
                    val updatedTodo = todo.copy(
                        title = title,
                        description = description,
                        priority = priority,
                        dueDate = selectedDate
                    )
                    todoViewModel.update(updatedTodo)
                    showSnackbar(getString(R.string.todo_updated))
                }
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .create()

        dialog.show()
    }

    private fun showDeleteConfirmation(todo: Todo) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.delete))
            .setMessage("Are you sure you want to delete '${todo.title}'?")
            .setPositiveButton(getString(R.string.delete)) { _, _ ->
                todoViewModel.delete(todo)
                showSnackbar(getString(R.string.todo_deleted))
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }

    private fun showTodoDetails(todo: Todo) {
        val message = buildString {
            append("Title: ${todo.title}\n")
            if (todo.description.isNotEmpty()) {
                append("Description: ${todo.description}\n")
            }
            append("Priority: ${todo.priority.name}\n")
            append("Status: ${if (todo.isCompleted) "Completed" else "Pending"}\n")
            if (todo.dueDate != null) {
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                append("Due Date: ${dateFormat.format(todo.dueDate)}")
            }
        }

        AlertDialog.Builder(this)
            .setTitle("Todo Details")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun updateTodoCompletion(todo: Todo, isCompleted: Boolean) {
        todoViewModel.updateTodoCompletion(todo.id, isCompleted)
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }
}

