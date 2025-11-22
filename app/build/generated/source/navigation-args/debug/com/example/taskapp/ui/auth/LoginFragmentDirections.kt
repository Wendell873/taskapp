package com.example.taskapp.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.taskapp.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginToRegister(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_register)

    public fun actionLoginToRecover(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_recover)

    public fun actionLoginToTodo(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_todo)
  }
}
