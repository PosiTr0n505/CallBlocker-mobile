package com.example.callblocker.models

import android.content.Context

class BlockerSettings(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    var isEnabled: Boolean
        get() = prefs.getBoolean(KEY_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_ENABLED, value).apply()

    var blockPrivateNumbers: Boolean
        get() = prefs.getBoolean(KEY_BLOCK_PRIVATE, false)
        set(value) = prefs.edit().putBoolean(KEY_BLOCK_PRIVATE, value).apply()
    private companion object {
        const val FILE_NAME = "callblocker_settings"
        const val KEY_ENABLED = "enabled"
        const val KEY_BLOCK_PRIVATE = "block_private"
    }
}