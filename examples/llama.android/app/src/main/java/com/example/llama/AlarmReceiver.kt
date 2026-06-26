package com.example.llama

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.provider.Settings

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val player = MediaPlayer.create(
            context,
            Settings.System.DEFAULT_ALARM_ALERT_URI
        )

        player.start()
    }
}
