package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class m1 implements Runnable {
    final /* synthetic */ com.google.android.gms.common.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n1 f3509b;

    m1(n1 n1Var, com.google.android.gms.common.b bVar) {
        this.f3509b = n1Var;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var = this.f3509b;
        j1 j1Var = (j1) n1Var.f.l.get(n1Var.f3511b);
        if (j1Var == null) {
            return;
        }
        if (!this.a.a0()) {
            j1Var.I(this.a, null);
            return;
        }
        this.f3509b.f3512e = true;
        if (this.f3509b.a.s()) {
            this.f3509b.h();
            return;
        }
        try {
            n1 n1Var2 = this.f3509b;
            n1Var2.a.d(null, n1Var2.a.c());
        } catch (SecurityException e2) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
            this.f3509b.a.e("Failed to get service from broker.");
            j1Var.I(new com.google.android.gms.common.b(10), null);
        }
    }
}
