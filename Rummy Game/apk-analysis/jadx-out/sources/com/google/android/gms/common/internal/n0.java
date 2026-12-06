package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements Handler.Callback {

    @NotOnlyInitialized
    private final m0 a;
    private final Handler h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.d.b> f3586b = new ArrayList<>();
    final ArrayList<com.google.android.gms.common.api.d.b> c = new ArrayList<>();
    private final ArrayList<com.google.android.gms.common.api.d.c> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f3587e = false;
    private final AtomicInteger f = new AtomicInteger(0);
    private boolean g = false;
    private final Object i = new Object();

    public n0(Looper looper, m0 m0Var) {
        this.a = m0Var;
        this.h = new p1.c.a.c.b.d.j(looper, this);
    }

    public final void a() {
        this.f3587e = false;
        this.f.incrementAndGet();
    }

    public final void b() {
        this.f3587e = true;
    }

    public final void c(com.google.android.gms.common.b bVar) {
        r.e(this.h, "onConnectionFailure must only be called on the Handler thread");
        this.h.removeMessages(1);
        synchronized (this.i) {
            ArrayList<com.google.android.gms.common.api.d.c> arrayList = new ArrayList(this.d);
            int i = this.f.get();
            for (com.google.android.gms.common.api.d.c cVar : arrayList) {
                if (this.f3587e && this.f.get() == i) {
                    if (this.d.contains(cVar)) {
                        cVar.k(bVar);
                    }
                }
                return;
            }
        }
    }

    public final void d(Bundle bundle) {
        r.e(this.h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.i) {
            r.n(!this.g);
            this.h.removeMessages(1);
            this.g = true;
            r.n(this.c.isEmpty());
            ArrayList<com.google.android.gms.common.api.d.b> arrayList = new ArrayList(this.f3586b);
            int i = this.f.get();
            for (com.google.android.gms.common.api.d.b bVar : arrayList) {
                if (!this.f3587e || !this.a.isConnected() || this.f.get() != i) {
                    break;
                    break;
                    break;
                } else if (!this.c.contains(bVar)) {
                    bVar.m(bundle);
                }
            }
            this.c.clear();
            this.g = false;
        }
    }

    public final void e(int i) {
        r.e(this.h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.h.removeMessages(1);
        synchronized (this.i) {
            this.g = true;
            ArrayList<com.google.android.gms.common.api.d.b> arrayList = new ArrayList(this.f3586b);
            int i2 = this.f.get();
            for (com.google.android.gms.common.api.d.b bVar : arrayList) {
                if (!this.f3587e || this.f.get() != i2) {
                    break;
                    break;
                } else if (this.f3586b.contains(bVar)) {
                    bVar.j(i);
                }
            }
            this.c.clear();
            this.g = false;
        }
    }

    public final void f(com.google.android.gms.common.api.d.b bVar) {
        r.k(bVar);
        synchronized (this.i) {
            if (this.f3586b.contains(bVar)) {
                String strValueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(strValueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f3586b.add(bVar);
            }
        }
        if (this.a.isConnected()) {
            Handler handler = this.h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    public final void g(com.google.android.gms.common.api.d.c cVar) {
        r.k(cVar);
        synchronized (this.i) {
            if (this.d.contains(cVar)) {
                String strValueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(strValueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.d.add(cVar);
            }
        }
    }

    public final void h(com.google.android.gms.common.api.d.c cVar) {
        r.k(cVar);
        synchronized (this.i) {
            if (!this.d.remove(cVar)) {
                String strValueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(strValueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        com.google.android.gms.common.api.d.b bVar = (com.google.android.gms.common.api.d.b) message.obj;
        synchronized (this.i) {
            if (this.f3587e && this.a.isConnected() && this.f3586b.contains(bVar)) {
                bVar.m(null);
            }
        }
        return true;
    }
}
