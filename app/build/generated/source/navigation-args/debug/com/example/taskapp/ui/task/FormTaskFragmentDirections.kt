package com.example.taskapp.ui.task

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.taskapp.R

public class FormTaskFragmentDirections private constructor() {
  public companion object {
    public fun actionFormToTodo(): NavDirections = ActionOnlyNavDirections(R.id.action_form_to_todo)
  }
}
