package com.google.android.play.core.assetpacks;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
public class AssetPackExtractionService extends Service {
    private final com.google.android.play.core.internal.g a = new com.google.android.play.core.internal.g("AssetPackExtractionService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f4280b;
    v2 c;
    a0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f4281e;
    private NotificationManager f;

    private final synchronized void c(Bundle bundle) {
        String string = bundle.getString("notification_title");
        String string2 = bundle.getString("notification_subtext");
        long j = bundle.getLong("notification_timeout");
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("notification_on_click_intent");
        Notification.Builder timeoutAfter = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this.f4280b, "playcore-assetpacks-service-notification-channel").setTimeoutAfter(j) : new Notification.Builder(this.f4280b).setPriority(-2);
        if (pendingIntent != null) {
            timeoutAfter.setContentIntent(pendingIntent);
        }
        timeoutAfter.setSmallIcon(R.drawable.stat_sys_download).setOngoing(false).setContentTitle(string).setSubText(string2);
        if (Build.VERSION.SDK_INT >= 21) {
            timeoutAfter.setColor(bundle.getInt("notification_color")).setVisibility(-1);
        }
        Notification notificationBuild = timeoutAfter.build();
        this.a.d("Starting foreground service.", new Object[0]);
        this.c.a(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f.createNotificationChannel(new NotificationChannel("playcore-assetpacks-service-notification-channel", bundle.getString("notification_channel_name"), 2));
        }
        startForeground(-1883842196, notificationBuild);
    }

    public final synchronized Bundle a(Bundle bundle) {
        int i = bundle.getInt("action_type");
        com.google.android.play.core.internal.g gVar = this.a;
        Integer numValueOf = Integer.valueOf(i);
        gVar.a("updateServiceState: %d", numValueOf);
        if (i == 1) {
            c(bundle);
        } else if (i == 2) {
            b();
        } else {
            this.a.b("Unknown action type received: %d", numValueOf);
        }
        return new Bundle();
    }

    final synchronized void b() {
        this.a.d("Stopping service.", new Object[0]);
        this.c.a(false);
        stopForeground(true);
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f4281e;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.a.a("onCreate", new Object[0]);
        u1.h(getApplicationContext()).a(this);
        this.f4281e = new y(this.f4280b, this, this.d);
        this.f = (NotificationManager) this.f4280b.getSystemService("notification");
    }
}
