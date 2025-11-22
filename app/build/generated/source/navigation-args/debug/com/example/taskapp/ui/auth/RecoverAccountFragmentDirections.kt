package com.example.taskapp.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.taskapp.R

public class RecoverAccountFragmentDirections private constructor() {
  public companion object {
    public fun actionRecoverToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_recover_to_login)
  }
}
