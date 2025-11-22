package com.example.taskapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.taskapp.data.Task
import com.example.taskapp.databinding.ItemTaskBinding

class TaskAdapter(val onAction: (Task, String) -> Unit) :
    ListAdapter<Task, TaskAdapter.TaskVH>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        TaskVH(ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: TaskVH, position: Int) = holder.bind(getItem(position))

    inner class TaskVH(private val b: ItemTaskBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(task: Task) {
            b.tvDescription.text = task.description
            b.btnDelete.setOnClickListener { onAction(task, "delete") }
            b.btnEdit.setOnClickListener { onAction(task, "edit") }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Task>() {
            override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
        }
    }
}
