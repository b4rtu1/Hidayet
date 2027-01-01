package com.hidayet.app;

import android.content.Context;
import android.widget.RemoteViews;

final class PrayerNotificationViews {
    private PrayerNotificationViews() {}

    static RemoteViews compact(Context context, String title, String body) {
        return create(context, R.layout.notification_compact, title, body);
    }

    static RemoteViews expanded(Context context, String title, String body) {
        return create(context, R.layout.notification_expanded, title, body);
    }

    private static RemoteViews create(Context context, int layoutId, String title, String body) {
        RemoteViews views = new RemoteViews(context.getPackageName(), layoutId);
        views.setTextViewText(R.id.notificationTitle, title);
        views.setTextViewText(R.id.notificationBody, body);
        return views;
    }
}
