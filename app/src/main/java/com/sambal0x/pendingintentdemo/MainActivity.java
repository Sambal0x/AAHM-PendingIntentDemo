package com.sambal0x.pendingintentdemo;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

public class MainActivity extends Activity {

    private static final String CHANNEL_ID = "example_channel_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        showNotificationWithPendingIntent();
        finish();
    }

    private void showNotificationWithPendingIntent() {
        // 1. Create an intent to open a non-exported activity in the same app
        Intent intent = new Intent(this, NonExportedActivity.class);

        // 2. Wrap it in an immutable PendingIntent
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE
        );

        // 3. Create notification channel for Android 8+
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Example Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            notificationManager.createNotificationChannel(channel);
        }

        // 4. Build the notification
        Notification notification = new Notification.Builder(this, CHANNEL_ID)
                .setContentTitle("Open Secret Activity")
                .setContentText("Tap to open the hidden screen")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentIntent(pendingIntent) // Attach PendingIntent
                .setAutoCancel(true) // Dismiss notification after tap
                .build();

        // 5. Show the notification
        notificationManager.notify(1, notification);
    }
}
