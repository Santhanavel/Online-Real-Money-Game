package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f3742e;
    final /* synthetic */ String f;
    final /* synthetic */ Object g;
    final /* synthetic */ boolean h;
    final /* synthetic */ a3 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o2(a3 a3Var, String str, String str2, Object obj, boolean z) {
        super(a3Var, true);
        this.i = a3Var;
        this.f3742e = str;
        this.f = str2;
        this.g = obj;
        this.h = z;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        e1 e1Var = this.i.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.setUserProperty(this.f3742e, this.f, com.google.android.gms.dynamic.b.x(this.g), this.h, this.a);
    }
}
