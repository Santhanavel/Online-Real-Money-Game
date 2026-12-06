package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3711e;
    final /* synthetic */ a1 f;
    final /* synthetic */ a3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i2(a3 a3Var, String str, a1 a1Var) {
        super(a3Var, true);
        this.g = a3Var;
        this.f3711e = str;
        this.f = a1Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.g.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.getMaxUserProperties(this.f3711e, this.f);
    }

    @Override // com.google.android.gms.internal.measurement.p2
    protected final void b() {
        this.f.g(null);
    }
}
