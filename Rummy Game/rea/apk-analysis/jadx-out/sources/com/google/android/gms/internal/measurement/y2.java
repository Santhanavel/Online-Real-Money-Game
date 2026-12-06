package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f3807e;
    final /* synthetic */ z2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y2(z2 z2Var, Activity activity) {
        super(z2Var.a, true);
        this.f = z2Var;
        this.f3807e = activity;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.f.a.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.onActivityDestroyed(com.google.android.gms.dynamic.b.x(this.f3807e), this.f3746b);
    }
}
