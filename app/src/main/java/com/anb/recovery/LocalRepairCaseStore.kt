package com.anb.recovery

import android.content.Context
import java.util.UUID

class LocalRepairCaseStore(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun save(summary: String): Boolean {
        val key = RECORD_PREFIX + System.currentTimeMillis() + "_" + UUID.randomUUID()
        return preferences.edit().putString(key, summary).commit()
    }

    fun records(): List<String> = preferences.all.entries
        .filter { it.key.startsWith(RECORD_PREFIX) }
        .sortedByDescending { entry ->
            entry.key.removePrefix(RECORD_PREFIX).substringBefore('_').toLongOrNull() ?: 0L
        }
        .mapNotNull { it.value as? String }

    fun clear(): Boolean = preferences.edit().clear().commit()

    private companion object {
        const val PREFERENCES_NAME = "local_repair_cases"
        const val RECORD_PREFIX = "record_"
    }
}
