package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 f3996b;
    final /* synthetic */ m9 c;

    r8(m9 m9Var, hb hbVar, com.google.android.gms.internal.measurement.h1 h1Var) {
        this.c = m9Var;
        this.a = hbVar;
        this.f3996b = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5 q5Var;
        String strR = null;
        try {
            if (this.c.a.F().q().i(zzah.ANALYTICS_STORAGE)) {
                m9 m9Var = this.c;
                u3 u3Var = m9Var.d;
                if (u3Var == null) {
                    m9Var.a.b().r().a("Failed to get app instance id");
                    q5Var = this.c.a;
                } else {
                    com.google.android.gms.common.internal.r.k(this.a);
                    strR = u3Var.R(this.a);
                    if (strR != null) {
                        this.c.a.I().D(strR);
                        this.c.a.F().g.b(strR);
                    }
                    this.c.E();
                    q5Var = this.c.a;
                }
            } else {
                this.c.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                this.c.a.I().D(null);
                this.c.a.F().g.b(null);
                q5Var = this.c.a;
            }
        } catch (RemoteException e2) {
            this.c.a.b().r().b("Failed to get app instance id", e2);
            q5Var = this.c.a;
        } finally {
            this.c.a.N().J(this.f3996b, null);
        }
        cb cbVarN = q5Var.N();
    }
}
