package live.hms.video.services;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.preference.PreferenceManager;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Calendar;
import kotlin.u.d.l;
import live.hms.video.utils.p;

/* JADX INFO: compiled from: LogAlarmManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LogAlarmManager extends BroadcastReceiver {
    private final long a() {
        Calendar calendar = Calendar.getInstance();
        l.d(calendar, "getInstance()");
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }

    @SuppressLint({"UnspecifiedImmutableFlag", "WrongConstant"})
    public final void b(Context context, long j) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putLong("max_dir_size", j).apply();
        long jA = a();
        Intent intent = new Intent(context, (Class<?>) LogAlarmManager.class);
        PendingIntent broadcast = Build.VERSION.SDK_INT >= 31 ? PendingIntent.getBroadcast(context, 0, intent, 33554432) : PendingIntent.getBroadcast(context, 0, intent, 134217728);
        Object systemService = context.getSystemService("alarm");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.AlarmManager");
        }
        AlarmManager alarmManager = (AlarmManager) systemService;
        alarmManager.cancel(broadcast);
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(2, jA, broadcast);
        } else {
            alarmManager.setRepeating(0, jA, jA + 86400000, broadcast);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        p.a.c(context);
    }
}
