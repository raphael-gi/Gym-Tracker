package com.kenji.gym.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.kenji.gym.tracker.ui.AppNavigation
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme
import com.kenji.gym.tracker.update.setUpdatePolicy
import com.kenji.gym.tracker.update.updatePolicy
import com.kenji.libs.updater.core.UpdatePolicy
import com.kenji.libs.updater.core.github.GitHubUpdater
import com.kenji.libs.updater.ui.UpdateHandler
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    companion object {
        private val updater = GitHubUpdater("raphael-gi", "Gym-Tracker")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val updatePolicy by updatePolicy.collectAsStateWithLifecycle(initialValue = null)

            GymTrackerTheme {
                updatePolicy?.let { policy ->
                    UpdateHandler(updater, policy, onPolicyChange = ::onUpdatePolicyChange)
                }

                AppNavigation()
            }
        }
    }

    private fun onUpdatePolicyChange(policy: UpdatePolicy) {
        lifecycleScope.launch { setUpdatePolicy(policy) }
    }
}
