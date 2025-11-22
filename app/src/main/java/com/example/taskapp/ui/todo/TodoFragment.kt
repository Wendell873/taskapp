package com.example.taskapp.ui.todo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskapp.databinding.FragmentTodoBinding
import com.example.taskapp.data.Task
import com.example.taskapp.viewmodel.TaskViewModel
import com.example.taskapp.adapter.TaskAdapter
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import com.google.firebase.auth.ktx.auth

class TodoFragment : Fragment() {
    private var _binding: FragmentTodoBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private val adapter = TaskAdapter { task, action ->
        when(action) {
            "delete" -> deleteTask(task)
            "edit" -> {
                viewModel.setUpdateTask(task)
                // navigate to form fragment
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentTodoBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        getTask()
    }

    private fun getTask() {
        val ref = Firebase.database.reference.child("tasks").child(Firebase.auth.currentUser?.uid ?: "")
        binding.progressBar.visibility = View.VISIBLE
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Task>()
                for (ds in snapshot.children) {
                    val t = ds.getValue(Task::class.java)
                    if (t != null) list.add(t)
                }
                list.reverse()
                adapter.submitList(list)
                binding.progressBar.visibility = View.GONE
            }
            override fun onCancelled(error: DatabaseError) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(requireContext(), "Erro ao carregar tarefas", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun deleteTask(task: Task) {
        val ref = Firebase.database.reference.child("tasks").child(Firebase.auth.currentUser?.uid ?: "")
        ref.child(task.id).removeValue().addOnCompleteListener { r ->
            if (r.isSuccessful) {
                Toast.makeText(requireContext(), "Tarefa excluída", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Erro ao excluir", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
