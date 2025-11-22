package com.example.taskapp.ui.task

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.taskapp.data.Task
import com.example.taskapp.databinding.FragmentFormTaskBinding
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class FormTaskFragment : Fragment() {
    private var _binding: FragmentFormTaskBinding? = null
    private val binding get() = _binding!!
    private var newTask = true
    private lateinit var task: Task

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentFormTaskBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            val description = binding.etDescription.text.toString().trim()
            if (description.isEmpty()) {
                Toast.makeText(requireContext(), "Informe a descrição", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.progressBar.visibility = View.VISIBLE

            val dbRef = Firebase.database.reference.child("tasks").child(Firebase.auth.currentUser?.uid ?: "")
            if (newTask) {
                val key = dbRef.push().key ?: ""
                val t = Task(id = key, description = description)
                dbRef.child(key).setValue(t).addOnCompleteListener { r ->
                    binding.progressBar.visibility = View.GONE
                    if (r.isSuccessful) {
                        Toast.makeText(requireContext(), "Tarefa salva", Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    } else {
                        Toast.makeText(requireContext(), "Erro ao salvar", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                dbRef.child(task.id).setValue(task.apply { this.description = description }).addOnCompleteListener { r ->
                    binding.progressBar.visibility = View.GONE
                    if (r.isSuccessful) {
                        Toast.makeText(requireContext(), "Tarefa atualizada", Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    } else {
                        Toast.makeText(requireContext(), "Erro ao atualizar", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
