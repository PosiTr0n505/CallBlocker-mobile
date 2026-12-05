package com.example.callblocker.models

import android.telecom.TelecomManager

class CallBlockPolicy(private val settings: BlockerSettings, private val prefixes: PrefixRepository) {
    fun shouldBlock(number: String?, presentation: Int): Boolean {
        if (!settings.isEnabled) return false
        return if (isHidden(number, presentation)) {
            settings.blockPrivateNumbers
        } else {
            number != null && prefixes.isBlocked(number)
        }
    }

    private fun isHidden(number: String?, presentation: Int): Boolean =
        number.isNullOrBlank() ||
                presentation == TelecomManager.PRESENTATION_RESTRICTED ||
                presentation == TelecomManager.PRESENTATION_UNKNOWN
}