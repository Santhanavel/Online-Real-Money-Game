package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3757e;
    final /* synthetic */ String f;
    final /* synthetic */ a1 g;
    final /* synthetic */ a3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r1(a3 a3Var, String str, String str2, a1 a1Var) {
        super(a3Var, true);
        this.h = a3Var;
        this.f3757e = str;
        this.f = str2;
        this.g = a1Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.h.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.getConditionalUserProperties(this.f3757e, this.f, this.g);
    }

    @Override // com.google.android.gms.internal.measurement.p2
    protected final void b() {
        this.g.g(null);
    }
}
