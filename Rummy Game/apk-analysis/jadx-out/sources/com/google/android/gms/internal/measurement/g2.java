package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3702e;
    final /* synthetic */ Object f;
    final /* synthetic */ a3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g2(a3 a3Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(a3Var, false);
        this.g = a3Var;
        this.f3702e = str;
        this.f = obj;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.g.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.logHealthData(5, this.f3702e, com.google.android.gms.dynamic.b.x(this.f), com.google.android.gms.dynamic.b.x(null), com.google.android.gms.dynamic.b.x(null));
    }
}
