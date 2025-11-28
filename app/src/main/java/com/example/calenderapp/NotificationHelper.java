package com.example.calenderapp;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;

public class NotificationHelper extends ContextWrapper {

    public static final String chan1id = "chan1id";
    public static final String chan1name = "chan1";
    public static final String chan2id = "chan2id";
    public static final String chan2name = "chan2";

    private NotificationManager man;

    private NotificationHelper(Context base) {
        super(base);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createchannels();
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void createchannels() {
        NotificationChannel channel1 = new NotificationChannel(chan1id, chan1name, NotificationManager.IMPORTANCE_DEFAULT);
        channel1.enableLights(true);
        channel1.enableVibration(true);
        channel1.setLightColor(R.color.yellow);
        channel1.setLockscreenVisibility(Notification.VISIBILITY_PRIVATE);

        getManager().createNotificationChannel(channel1);
    }

    public NotificationManager getManager() {
        if (man == null) {
            man = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        }
            return man;
    }
/*
    public NotificationCompat.Builder getChannelNotification(String title, String message)
    {
        return new NotificationCompat.Builder()
    }
*/
}

