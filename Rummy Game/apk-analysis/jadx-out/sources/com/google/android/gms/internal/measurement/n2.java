package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Long f3737e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ Bundle h;
    final /* synthetic */ boolean i;
    final /* synthetic */ boolean j;
    final /* synthetic */ a3 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n2(a3 a3Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(a3Var, true);
        this.k = a3Var;
        this.f3737e = l;
        this.f = str;
        this.g = str2;
        this.h = bundle;
        this.i = z;
        this.j = z2;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        Long l = this.f3737e;
        long jLongValue = l == null ? this.a : l.longValue();
        e1 e1Var = this.k.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.logEvent(this.f, this.g, this.h, this.i, this.j, jLongValue);
    }
}
