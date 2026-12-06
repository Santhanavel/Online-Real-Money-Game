package com.google.android.gms.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.legacy.content.WakefulBroadcastReceiver;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zze extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Binder f3640b;
    private int d;
    final ExecutorService a = p1.c.a.c.b.h.b.a().a(new com.google.android.gms.common.util.r.b("EnhancedIntentService"), 9);
    private final Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3641e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.b(intent);
        }
        synchronized (this.c) {
            int i = this.f3641e - 1;
            this.f3641e = i;
            if (i == 0) {
                stopSelfResult(this.d);
            }
        }
    }

    public abstract void a(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f3640b == null) {
            this.f3640b = new j(this);
        }
        return this.f3640b;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.c) {
            this.d = i2;
            this.f3641e++;
        }
        if (intent == null) {
            c(intent);
            return 2;
        }
        this.a.execute(new i(this, intent, intent));
        return 3;
    }
}
