package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
class bo implements bn.a {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f209a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f208a = null;
    private volatile long a = 0;

    public bo(Context context) {
        this.f209a = null;
        this.f209a = context;
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 2, Long.valueOf(j), pendingIntent);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] invoke setExact method meet error. " + e2);
        }
    }

    @Override // com.xiaomi.push.bn.a
    public void a() {
        if (this.f208a != null) {
            try {
                ((AlarmManager) this.f209a.getSystemService("alarm")).cancel(this.f208a);
            } catch (Exception unused) {
            } finally {
                this.f208a = null;
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
                this.a = 0L;
            }
        }
        this.a = 0L;
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f209a.getSystemService("alarm");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f209a, 0, intent, 0);
        this.f208a = broadcast;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            am.a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j), this.f208a);
        } else if (i >= 19) {
            a(alarmManager, j, broadcast);
        } else {
            alarmManager.set(2, j, broadcast);
        }
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] register timer " + j);
    }

    @Override // com.xiaomi.push.bn.a
    public void a(boolean z) {
        long jM538a = com.xiaomi.push.service.n.a(this.f209a).m538a();
        if (z || this.a != 0) {
            if (z) {
                a();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!z && this.a != 0) {
                if (this.a <= jElapsedRealtime) {
                    this.a += jM538a;
                    if (this.a < jElapsedRealtime) {
                    }
                }
                Intent intent = new Intent(com.xiaomi.push.service.bd.q);
                intent.setPackage(this.f209a.getPackageName());
                a(intent, this.a);
            }
            jM538a -= jElapsedRealtime % jM538a;
            this.a = jElapsedRealtime + jM538a;
            Intent intent2 = new Intent(com.xiaomi.push.service.bd.q);
            intent2.setPackage(this.f209a.getPackageName());
            a(intent2, this.a);
        }
    }

    @Override // com.xiaomi.push.bn.a
    /* JADX INFO: renamed from: a */
    public boolean mo215a() {
        return this.a != 0;
    }
}
