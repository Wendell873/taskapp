package com.example.taskapp.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.taskapp.R

public class RegisterFragmentDirections private constructor() {
  public companion object {
    public fun actionRegisterToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_register_to_login)
  }
}
