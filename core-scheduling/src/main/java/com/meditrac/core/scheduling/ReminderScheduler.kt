package com.meditrac.core.scheduling

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.meditrac.core.notifications.DoseReminderReceiver
import java.time.Instant

class ReminderScheduler(private val context: Context, private val alarmManager: AlarmManager) {
    fun scheduleDoseReminder(eventId: Long, triggerAt: Instant) {
        val intent = Intent(context, DoseReminderReceiver::class.java).putExtra("event_id", eventId)
        val pending = PendingIntent.getBroadcast(context, eventId.toInt(), intent, PendingIntent.FLAG_IMMUTABLE)
        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt.toEpochMilli(), pending)
    }
}
