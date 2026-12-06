package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Boolean f3780e;
    final /* synthetic */ a3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u1(a3 a3Var, Boolean bool) {
        super(a3Var, true);
        this.f = a3Var;
        this.f3780e = bool;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        if (this.f3780e != null) {
            e1 e1Var = this.f.h;
            com.google.android.gms.common.internal.r.k(e1Var);
            e1Var.setMeasurementEnabled(this.f3780e.booleanValue(), this.a);
        } else {
            e1 e1Var2 = this.f.h;
            com.google.android.gms.common.internal.r.k(e1Var2);
            e1Var2.clearMeasurementEnabled(this.a);
        }
    }
}
