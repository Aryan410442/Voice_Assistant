package com.example.llama

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import java.util.Calendar

class AlarmScheduler(
    private val context: Context
) {

    private fun getPendingIntent(): PendingIntent {

        val intent = Intent(
            context,
            AlarmReceiver::class.java
        )

        return PendingIntent.getBroadcast(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun scheduleAlarm(
        hour: Int,
        minute: Int
    ) {

        val calendar = Calendar.getInstance()

        calendar.set(
            Calendar.HOUR_OF_DAY,
            hour
        )

        calendar.set(
            Calendar.MINUTE,
            minute
        )

        calendar.set(
            Calendar.SECOND,
            0
        )

        calendar.set(
            Calendar.MILLISECOND,
            0
        )

        if (calendar.timeInMillis <= System.currentTimeMillis()) {

            calendar.add(
                Calendar.DAY_OF_YEAR,
                1
            )
        }

        Log.d(
            "ALARM_DEBUG",
            "scheduleAlarm = ${calendar.time}"
        )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            getPendingIntent()
        )
    }

    fun scheduleTomorrow(
        hour: Int,
        minute: Int
    ) {

        val calendar = Calendar.getInstance()

        calendar.add(
            Calendar.DAY_OF_YEAR,
            1
        )

        calendar.set(
            Calendar.HOUR_OF_DAY,
            hour
        )

        calendar.set(
            Calendar.MINUTE,
            minute
        )

        calendar.set(
            Calendar.SECOND,
            0
        )

        calendar.set(
            Calendar.MILLISECOND,
            0
        )

        Log.d(
            "ALARM_DEBUG",
            "scheduleTomorrow = ${calendar.time}"
        )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            getPendingIntent()
        )
    }

    fun scheduleAfterMinutes(
        minutes: Int
    ) {

        val calendar = Calendar.getInstance()

        calendar.add(
            Calendar.MINUTE,
            minutes
        )

        Log.d(
            "ALARM_DEBUG",
            "scheduleAfterMinutes = ${calendar.time}"
        )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            getPendingIntent()
        )
    }

    fun scheduleWeekly(
        dayOfWeek: Int,
        hour: Int,
        minute: Int
    ) {

        val calendar = Calendar.getInstance()

        calendar.set(
            Calendar.HOUR_OF_DAY,
            hour
        )

        calendar.set(
            Calendar.MINUTE,
            minute
        )

        calendar.set(
            Calendar.SECOND,
            0
        )

        calendar.set(
            Calendar.MILLISECOND,
            0
        )

        calendar.set(
            Calendar.DAY_OF_WEEK,
            dayOfWeek
        )

        if (calendar.timeInMillis <= System.currentTimeMillis()) {

            calendar.add(
                Calendar.WEEK_OF_YEAR,
                1
            )
        }

        Log.d(
            "ALARM_DEBUG",
            "scheduleWeekly = ${calendar.time}"
        )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            AlarmManager.INTERVAL_DAY * 7,
            getPendingIntent()
        )
    }
}
