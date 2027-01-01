package com.hidayet.app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.app.Notification;

public final class PrayerAlarmReceiver extends BroadcastReceiver {
    public static final String CHANNEL_ALERTS = "hidayet_prayer_alerts";
    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_TEXT = "text";
    public static final String EXTRA_ID = "notif_id";

    @Override
    public void onReceive(Context context, Intent intent) {
        String title = intent.getStringExtra(EXTRA_TITLE);
        String text = intent.getStringExtra(EXTRA_TEXT);
        int id = intent.getIntExtra(EXTRA_ID, 2001);
        if (title == null || text == null) return;

        NotificationManager nm = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CHANNEL_ALERTS,
                    "Namaz ve Keraat Bildirimleri",
                    NotificationManager.IMPORTANCE_HIGH
            );
            ch.setDescription("Vakit girdiğinde ve keraate 30 dakika kala uyarı gönderir.");
            nm.createNotificationChannel(ch);
        }

        Intent openIntent = new Intent(context, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                context,
                id,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(context, CHANNEL_ALERTS)
                : new Notification.Builder(context);

        builder.setSmallIcon(R.drawable.notification_mark)
                .setColor(android.graphics.Color.rgb(36, 87, 71))
                .setCustomContentView(PrayerNotificationViews.compact(context, title, text))
                .setCustomBigContentView(PrayerNotificationViews.expanded(context, title, text))
                .setContentTitle(title)
                .setContentText(text)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);

        nm.notify(id, builder.build());
    }
}
