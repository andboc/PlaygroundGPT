package com.meditrac.core.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

class DoseReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(NotificationChannel("dose", "Dose Reminder", NotificationManager.IMPORTANCE_HIGH))
        val notification = NotificationCompat.Builder(context, "dose")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("È ora della tua dose")
            .setContentText("Segna come assunta o posticipa")
            .addAction(0, "Assunta", actionIntent(context, "ACTION_TAKEN"))
            .addAction(0, "Posticipa", actionIntent(context, "ACTION_SNOOZE"))
            .addAction(0, "Salta", actionIntent(context, "ACTION_SKIP"))
            .build()
        manager.notify(1001, notification)
    }

    private fun actionIntent(context: Context, action: String): PendingIntent {
        val intent = Intent(context, DoseReminderActionReceiver::class.java).setAction(action)
        return PendingIntent.getBroadcast(context, action.hashCode(), intent, PendingIntent.FLAG_IMMUTABLE)
    }
}

class DoseReminderActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // TODO wire action handlers to use-cases.
    }
}
