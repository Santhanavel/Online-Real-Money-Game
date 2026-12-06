package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t1 implements ServiceConnection, x1 {
    private final Map<ServiceConnection, ServiceConnection> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3599b = 2;
    private boolean c;
    private IBinder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s1 f3600e;
    private ComponentName f;
    final /* synthetic */ w1 g;

    public t1(w1 w1Var, s1 s1Var) {
        this.g = w1Var;
        this.f3600e = s1Var;
    }

    public final int a() {
        return this.f3599b;
    }

    public final ComponentName b() {
        return this.f;
    }

    public final IBinder c() {
        return this.d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f3599b = 3;
        w1 w1Var = this.g;
        boolean zD = w1Var.j.d(w1Var.g, str, this.f3600e.c(w1Var.g), this, this.f3600e.a(), executor);
        this.c = zD;
        if (zD) {
            this.g.h.sendMessageDelayed(this.g.h.obtainMessage(1, this.f3600e), this.g.l);
        } else {
            this.f3599b = 2;
            try {
                w1 w1Var2 = this.g;
                w1Var2.j.c(w1Var2.g, this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.g.h.removeMessages(1, this.f3600e);
        w1 w1Var = this.g;
        w1Var.j.c(w1Var.g, this);
        this.c = false;
        this.f3599b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.a.isEmpty();
    }

    public final boolean j() {
        return this.c;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f) {
            this.g.h.removeMessages(1, this.f3600e);
            this.d = iBinder;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceConnected(componentName, iBinder);
            }
            this.f3599b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f) {
            this.g.h.removeMessages(1, this.f3600e);
            this.d = null;
            this.f = componentName;
            Iterator<ServiceConnection> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected(componentName);
            }
            this.f3599b = 2;
        }
    }
}
