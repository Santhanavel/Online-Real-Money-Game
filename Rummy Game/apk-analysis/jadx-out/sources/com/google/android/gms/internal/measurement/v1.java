package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ a3 f3789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1(a3 a3Var) {
        super(a3Var, true);
        this.f3789e = a3Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.f3789e.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.resetAnalyticsData(this.a);
    }
}
