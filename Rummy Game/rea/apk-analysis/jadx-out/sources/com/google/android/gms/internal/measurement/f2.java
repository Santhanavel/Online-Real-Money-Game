package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3692e;
    final /* synthetic */ String f;
    final /* synthetic */ boolean g;
    final /* synthetic */ a1 h;
    final /* synthetic */ a3 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f2(a3 a3Var, String str, String str2, boolean z, a1 a1Var) {
        super(a3Var, true);
        this.i = a3Var;
        this.f3692e = str;
        this.f = str2;
        this.g = z;
        this.h = a1Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.i.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.getUserProperties(this.f3692e, this.f, this.g, this.h);
    }

    @Override // com.google.android.gms.internal.measurement.p2
    protected final void b() {
        this.h.g(null);
    }
}
