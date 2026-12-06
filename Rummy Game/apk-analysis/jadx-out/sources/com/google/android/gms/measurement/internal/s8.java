package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m9 f4006b;

    s8(m9 m9Var, hb hbVar) {
        this.f4006b = m9Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.f4006b;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            com.google.android.gms.common.internal.r.k(this.a);
            u3Var.A0(this.a);
            this.f4006b.a.C().t();
            this.f4006b.r(u3Var, null, this.a);
            this.f4006b.E();
        } catch (RemoteException e2) {
            this.f4006b.a.b().r().b("Failed to send app launch to the service", e2);
        }
    }
}
