package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t8 implements Runnable {
    final /* synthetic */ d8 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m9 f4012b;

    t8(m9 m9Var, d8 d8Var) {
        this.f4012b = m9Var;
        this.a = d8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.f4012b;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            d8 d8Var = this.a;
            if (d8Var == null) {
                u3Var.M0(0L, null, null, m9Var.a.f().getPackageName());
            } else {
                u3Var.M0(d8Var.c, d8Var.a, d8Var.f3871b, m9Var.a.f().getPackageName());
            }
            this.f4012b.E();
        } catch (RemoteException e2) {
            this.f4012b.a.b().r().b("Failed to send current screen to the service", e2);
        }
    }
}
