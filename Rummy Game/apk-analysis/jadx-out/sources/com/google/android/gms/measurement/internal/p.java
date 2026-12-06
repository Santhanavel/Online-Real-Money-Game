package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class p {
    private static volatile Handler d;
    private final m6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f3964b;
    private volatile long c;

    p(m6 m6Var) {
        com.google.android.gms.common.internal.r.k(m6Var);
        this.a = m6Var;
        this.f3964b = new o(this, m6Var);
    }

    private final Handler f() {
        Handler handler;
        if (d != null) {
            return d;
        }
        synchronized (p.class) {
            if (d == null) {
                d = new com.google.android.gms.internal.measurement.z0(this.a.f().getMainLooper());
            }
            handler = d;
        }
        return handler;
    }

    final void b() {
        this.c = 0L;
        f().removeCallbacks(this.f3964b);
    }

    public abstract void c();

    public final void d(long j) {
        b();
        if (j >= 0) {
            this.c = this.a.c().a();
            if (f().postDelayed(this.f3964b, j)) {
                return;
            }
            this.a.b().r().b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public final boolean e() {
        return this.c != 0;
    }
}
