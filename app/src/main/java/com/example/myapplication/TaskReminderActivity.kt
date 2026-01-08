package com.example.myapplication

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class TaskReminderActivity : AppCompatActivity() {

    private lateinit var pendingAdapter: TaskAdapter
    private lateinit var completedAdapter: TaskAdapter
    private val pendingTasks = mutableListOf<TaskItem>()
    private val completedTasks = mutableListOf<TaskItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_reminder)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnAddTask = findViewById<ImageView>(R.id.btnAddTask)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitTask)
        val rvPending = findViewById<RecyclerView>(R.id.rvPendingTasks)
        val rvCompleted = findViewById<RecyclerView>(R.id.rvCompletedTasks)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        btnBack.setOnClickListener { finish() }
        
        btnAddTask.setOnClickListener { showAddTaskDialog() }

        btnSubmit.setOnClickListener {
            Toast.makeText(this, "Refreshing tasks...", Toast.LENGTH_SHORT).show()
            fetchTasks()
        }

        pendingAdapter = TaskAdapter(pendingTasks, 
            onEditClick = { task -> showEditDialog(task) },
            onStatusToggle = { task -> saveTaskToBackend(task) }
        )

        completedAdapter = TaskAdapter(completedTasks,
            onEditClick = { task -> showEditDialog(task) },
            onStatusToggle = { task -> saveTaskToBackend(task) }
        )

        rvPending.layoutManager = LinearLayoutManager(this)
        rvPending.adapter = pendingAdapter

        rvCompleted.layoutManager = LinearLayoutManager(this)
        rvCompleted.adapter = completedAdapter

        fetchTasks()

        bottomNav.selectedItemId = R.id.navigation_home
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    finish()
                    true
                }
                else -> {
                    Toast.makeText(this, "Navigation item clicked", Toast.LENGTH_SHORT).show()
                    true
                }
            }
        }
    }

    private fun fetchTasks() {
        com.example.myapplication.network.RetrofitClient.instance.getTasks(null).enqueue(object : retrofit2.Callback<com.example.myapplication.network.TaskResponse> {
            override fun onResponse(call: retrofit2.Call<com.example.myapplication.network.TaskResponse>, response: retrofit2.Response<com.example.myapplication.network.TaskResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val backendTasks = response.body()!!.tasks
                    pendingTasks.clear()
                    completedTasks.clear()
                    backendTasks.forEach { bt ->
                         val item = TaskItem(bt.id, bt.patientId, bt.description, bt.isCompleted)
                         if (item.isCompleted) completedTasks.add(item) else pendingTasks.add(item)
                    }
                    pendingAdapter.notifyDataSetChanged()
                    completedAdapter.notifyDataSetChanged()
                } else {
                    Toast.makeText(this@TaskReminderActivity, "Failed to load tasks", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: retrofit2.Call<com.example.myapplication.network.TaskResponse>, t: Throwable) {
                Toast.makeText(this@TaskReminderActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun saveTaskToBackend(task: TaskItem) {
        com.example.myapplication.network.RetrofitClient.instance.saveTask(task).enqueue(object : retrofit2.Callback<com.example.myapplication.network.UserResponse> {
            override fun onResponse(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, response: retrofit2.Response<com.example.myapplication.network.UserResponse>) {
                if (response.isSuccessful) {
                    // Refresh from backend to ensure sections are correct
                    fetchTasks()
                }
            }

            override fun onFailure(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, t: Throwable) {
                 Toast.makeText(this@TaskReminderActivity, "Sync failed: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun showAddTaskDialog() {
        val builder = AlertDialog.Builder(this)
        val input = EditText(this)
        input.hint = "Enter task description"
        builder.setTitle("Add New Task")
        builder.setView(input)
        builder.setPositiveButton("Add") { _, _ ->
            val desc = input.text.toString().trim()
            if (desc.isNotEmpty()) {
                val newTask = TaskItem(0, "", desc, false)
                saveTaskToBackend(newTask)
            }
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }
        builder.show()
    }

    private fun showEditDialog(task: TaskItem) {
        val builder = AlertDialog.Builder(this)
        val input = EditText(this)
        input.setText(task.description)
        builder.setTitle("Edit Task")
        builder.setView(input)
        builder.setPositiveButton("Save") { _, _ ->
            task.description = input.text.toString()
            saveTaskToBackend(task)
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }
        builder.show()
    }
}
