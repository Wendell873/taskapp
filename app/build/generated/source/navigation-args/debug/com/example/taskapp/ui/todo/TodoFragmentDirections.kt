package com.example.taskapp.ui.todo

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.taskapp.R

public class TodoFragmentDirections private constructor() {
  public companion object {
    public fun actionTodoToForm(): NavDirections = ActionOnlyNavDirections(R.id.action_todo_to_form)
  }
}
