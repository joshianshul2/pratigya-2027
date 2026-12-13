package com.anshul.pratigya;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import java.util.Calendar;

public class ReminderReceiver extends BroadcastReceiver {
    static final String PREFS = "pratigya";
    static final String CHANNEL = "study";
    static final String[] LINES = {
        "Reel 30 second ki hai. Offer letter saalon ka.",
        "Bas ek pomodoro. Phir dekhte hain.",
        "Every reel you skip is a query you write.",
        "Aaj ka ek ghanta, kal ka confidence.",
        "Interview mein luck nahi, reps kaam aate hain.",
        "The feed is endless. Your evenings are not."
    };

    @Override
    public void onReceive(Context c, Intent i) {
        SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) {
            schedule(c, p.getInt("h", 21), p.getInt("m", 0));
            return;
        }
        int day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR);
        show(c, "Study time — your vow is waiting", LINES[day % LINES.length]);
    }

    static void schedule(Context c, int h, int m) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt("h", h).putInt("m", m).apply();
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, h);
        cal.set(Calendar.MINUTE, m);
        cal.set(Calendar.SECOND, 0);
        if (cal.getTimeInMillis() <= System.currentTimeMillis()) cal.add(Calendar.DAY_OF_YEAR, 1);
        PendingIntent pi = PendingIntent.getBroadcast(c, 0, new Intent(c, ReminderReceiver.class),
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am != null) am.setInexactRepeating(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pi);
    }

    static void show(Context c, String title, String body) {
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        nm.createNotificationChannel(new NotificationChannel(CHANNEL, "Study reminders", NotificationManager.IMPORTANCE_DEFAULT));
        Intent open = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent pi = PendingIntent.getActivity(c, 1, open, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        Notification n = new Notification.Builder(c, CHANNEL)
                .setSmallIcon(R.drawable.ic_stat)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new Notification.BigTextStyle().bigText(body))
                .setAutoCancel(true)
                .setContentIntent(pi)
                .build();
        try { nm.notify((int) (System.currentTimeMillis() % 100000), n); } catch (SecurityException ignored) { }
    }
}
