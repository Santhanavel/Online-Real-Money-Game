package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m9 f4047b;

    y8(m9 m9Var, hb hbVar) {
        this.f4047b = m9Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.f4047b;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.r.k(this.a);
            u3Var.r(this.a);
            this.f4047b.E();
        } catch (RemoteException e2) {
            this.f4047b.a.b().r().b("Failed to send measurementEnabled to the service", e2);
        }
    }
}
