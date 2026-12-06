package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3753e;
    final /* synthetic */ String f;
    final /* synthetic */ Bundle g;
    final /* synthetic */ a3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q1(a3 a3Var, String str, String str2, Bundle bundle) {
        super(a3Var, true);
        this.h = a3Var;
        this.f3753e = str;
        this.f = str2;
        this.g = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.h.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.clearConditionalUserProperty(this.f3753e, this.f, this.g);
    }
}
