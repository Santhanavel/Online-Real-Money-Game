package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class w8 implements Runnable {
    final /* synthetic */ w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4037b;
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 c;
    final /* synthetic */ m9 d;

    w8(m9 m9Var, w wVar, String str, com.google.android.gms.internal.measurement.h1 h1Var) {
        this.d = m9Var;
        this.a = wVar;
        this.f4037b = str;
        this.c = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5 q5Var;
        byte[] bArrN = null;
        try {
            try {
                m9 m9Var = this.d;
                u3 u3Var = m9Var.d;
                if (u3Var == null) {
                    m9Var.a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    q5Var = this.d.a;
                } else {
                    bArrN = u3Var.N(this.a, this.f4037b);
                    this.d.E();
                    q5Var = this.d.a;
                }
            } catch (RemoteException e2) {
                this.d.a.b().r().b("Failed to send event to the service to bundle", e2);
                q5Var = this.d.a;
            }
            cb cbVarN = q5Var.N();
        } finally {
            this.d.a.N().G(this.c, bArrN);
        }
    }
}
