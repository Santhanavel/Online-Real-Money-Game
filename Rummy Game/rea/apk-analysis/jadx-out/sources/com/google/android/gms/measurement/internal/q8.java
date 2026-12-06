package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q8 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hb f3985b;
    final /* synthetic */ m9 c;

    q8(m9 m9Var, AtomicReference atomicReference, hb hbVar) {
        this.c = m9Var;
        this.a = atomicReference;
        this.f3985b = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    if (!this.c.a.F().q().i(zzah.ANALYTICS_STORAGE)) {
                        this.c.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                        this.c.a.I().D(null);
                        this.c.a.F().g.b(null);
                        this.a.set(null);
                        this.a.notify();
                        return;
                    }
                    m9 m9Var = this.c;
                    u3 u3Var = m9Var.d;
                    if (u3Var == null) {
                        m9Var.a.b().r().a("Failed to get app instance id");
                        this.a.notify();
                        return;
                    }
                    com.google.android.gms.common.internal.r.k(this.f3985b);
                    this.a.set(u3Var.R(this.f3985b));
                    String str = (String) this.a.get();
                    if (str != null) {
                        this.c.a.I().D(str);
                        this.c.a.F().g.b(str);
                    }
                    this.c.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.c.a.b().r().b("Failed to get app instance id", e2);
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
