package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ q2 f3732e;
    final /* synthetic */ a3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m2(a3 a3Var, q2 q2Var) {
        super(a3Var, true);
        this.f = a3Var;
        this.f3732e = q2Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.f.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.registerOnMeasurementEventListener(this.f3732e);
    }
}
