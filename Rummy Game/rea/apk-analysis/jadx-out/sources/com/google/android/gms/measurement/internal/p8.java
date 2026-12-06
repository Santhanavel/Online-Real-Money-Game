package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class p8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m9 f3969b;

    p8(m9 m9Var, hb hbVar) {
        this.f3969b = m9Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.f3969b;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.r.k(this.a);
            u3Var.r1(this.a);
        } catch (RemoteException e2) {
            this.f3969b.a.b().r().b("Failed to reset data on the service: remote exception", e2);
        }
        this.f3969b.E();
    }
}
