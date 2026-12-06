package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d9 implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3873b;
    final /* synthetic */ hb c;
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m9 f3874e;

    d9(m9 m9Var, String str, String str2, hb hbVar, com.google.android.gms.internal.measurement.h1 h1Var) {
        this.f3874e = m9Var;
        this.a = str;
        this.f3873b = str2;
        this.c = hbVar;
        this.d = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5 q5Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                m9 m9Var = this.f3874e;
                u3 u3Var = m9Var.d;
                if (u3Var == null) {
                    m9Var.a.b().r().c("Failed to get conditional properties; not connected to service", this.a, this.f3873b);
                    q5Var = this.f3874e.a;
                } else {
                    com.google.android.gms.common.internal.r.k(this.c);
                    arrayList = cb.v(u3Var.C0(this.a, this.f3873b, this.c));
                    this.f3874e.E();
                    q5Var = this.f3874e.a;
                }
            } catch (RemoteException e2) {
                this.f3874e.a.b().r().d("Failed to get conditional properties; remote exception", this.a, this.f3873b, e2);
                q5Var = this.f3874e.a;
            }
            cb cbVarN = q5Var.N();
        } finally {
            this.f3874e.a.N().E(this.d, arrayList);
        }
    }
}
