package com.example.budgettextlogger

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import android.widget.Toast

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION == intent.action) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            for (msg in messages) {
                val sender = msg.originatingAddress
                val body = msg.messageBody

                Log.d("SMS_RECEIVED", "From: $sender, Body: $body")
                Toast.makeText(context, "From: $sender\n$body", Toast.LENGTH_LONG).show()
            }
        }
    }
}
