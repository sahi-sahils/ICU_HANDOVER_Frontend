package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val tasks: MutableList<TaskItem>,
    private val onEditClick: (TaskItem) -> Unit,
    private val onStatusToggle: (TaskItem) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDescription: TextView = view.findViewById(R.id.tvTaskDescription)
        val ivStatus: ImageView = view.findViewById(R.id.ivTaskStatus)
        val btnEdit: ImageView = view.findViewById(R.id.btnEditTask)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.tvDescription.text = task.description
        
        // Simple status symbol logic: star if completed, empty circle or something else if not
        // Using ic_star for now as a toggle
        if (task.isCompleted) {
            holder.ivStatus.setImageResource(R.drawable.ic_task_completed)
            holder.ivStatus.setColorFilter(holder.itemView.context.getColor(R.color.icu_green))
        } else {
            holder.ivStatus.setImageResource(R.drawable.ic_task_pending)
            holder.ivStatus.setColorFilter(android.graphics.Color.GRAY)
        }

        holder.ivStatus.setOnClickListener {
            task.isCompleted = !task.isCompleted
            onStatusToggle(task)
            notifyItemChanged(position)
        }

        holder.btnEdit.setOnClickListener {
            onEditClick(task)
        }
    }

    override fun getItemCount() = tasks.size
}
