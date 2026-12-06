package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f3801e;
    final /* synthetic */ a1 f;
    final /* synthetic */ z2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x2(z2 z2Var, Activity activity, a1 a1Var) {
        super(z2Var.a, true);
        this.g = z2Var;
        this.f3801e = activity;
        this.f = a1Var;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.g.a.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.onActivitySaveInstanceState(com.google.android.gms.dynamic.b.x(this.f3801e), this.f, this.f3746b);
    }
}
