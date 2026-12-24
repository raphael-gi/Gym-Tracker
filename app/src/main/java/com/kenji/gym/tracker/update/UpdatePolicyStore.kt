package com.kenji.gym.tracker.update

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.kenji.libs.updater.core.UpdatePolicy
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.updaterStore by preferencesDataStore(name = "updater")

private val POLICY = stringPreferencesKey("update_policy")

val Context.updatePolicy: Flow<UpdatePolicy>
    get() = updaterStore.data.map { preferences ->
        preferences[POLICY]
            ?.let { runCatching { UpdatePolicy.valueOf(it) }.getOrNull() }
            ?: UpdatePolicy.ASK
    }

suspend fun Context.setUpdatePolicy(policy: UpdatePolicy) {
    updaterStore.edit { it[POLICY] = policy.name }
}
