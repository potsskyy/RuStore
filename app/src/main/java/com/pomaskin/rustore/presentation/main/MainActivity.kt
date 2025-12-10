package com.pomaskin.rustore.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.core.content.edit
import com.pomaskin.rustore.navigation.AppNav


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val initialDone = prefs.getBoolean("onboarding_done", false)

        setContent {
            val onboardingDoneState = remember { mutableStateOf(initialDone) }

            MaterialTheme {
                AppNav(
                    onboardingDone = onboardingDoneState.value,
                    onOnboardingDone = {
                        prefs.edit { putBoolean("onboarding_done", true) }
                        onboardingDoneState.value = true
                    }
                )
            }
        }
    }
}
