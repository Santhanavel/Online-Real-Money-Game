package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f4020b;
    final /* synthetic */ m9 c;

    u8(m9 m9Var, hb hbVar, Bundle bundle) {
        this.c = m9Var;
        this.a = hbVar;
        this.f4020b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.c;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.r.k(this.a);
            u3Var.y(this.f4020b, this.a);
        } catch (RemoteException e2) {
            this.c.a.b().r().b("Failed to send default event parameters to service", e2);
        }
    }
}
