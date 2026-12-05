package com.example.callblocker.service

import android.telecom.Call
import android.telecom.CallScreeningService
import com.example.callblocker.models.BlockerSettings
import com.example.callblocker.models.CallBlockPolicy
import com.example.callblocker.models.PrefixRepository

class BlockerService : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val policy = CallBlockPolicy(BlockerSettings(this), PrefixRepository(this))
        val number = callDetails.handle?.schemeSpecificPart


        val shouldBlock = callDetails.callDirection == Call.Details.DIRECTION_INCOMING &&
                policy.shouldBlock(number, callDetails.handlePresentation)

        respondToCall(callDetails, buildResponse(shouldBlock))
        if (shouldBlock) BlockedCallNotifier(this).notify(number)
    }

    private fun buildResponse(block: Boolean): CallResponse =
        CallResponse.Builder().apply {
            if (block) {
                setDisallowCall(true)
                setRejectCall(true)
                setSkipNotification(true)
            }
        }.build()
}