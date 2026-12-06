package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t1 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f3773e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ a3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t1(a3 a3Var, Activity activity, String str, String str2) {
        super(a3Var, true);
        this.h = a3Var;
        this.f3773e = activity;
        this.f = str;
        this.g = str2;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.h.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.setCurrentScreen(com.google.android.gms.dynamic.b.x(this.f3773e), this.f, this.g, this.a);
    }
}
