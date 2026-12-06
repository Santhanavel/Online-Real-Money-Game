package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 extends a1 {
    private c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3584b;

    public k1(c cVar, int i) {
        this.a = cVar;
        this.f3584b = i;
    }

    @Override // com.google.android.gms.common.internal.m
    public final void E0(int i, IBinder iBinder, Bundle bundle) {
        r.l(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.a.R(i, iBinder, bundle, this.f3584b);
        this.a = null;
    }

    @Override // com.google.android.gms.common.internal.m
    public final void O0(int i, IBinder iBinder, o1 o1Var) {
        c cVar = this.a;
        r.l(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        r.k(o1Var);
        c.g0(cVar, o1Var);
        E0(i, iBinder, o1Var.a);
    }

    @Override // com.google.android.gms.common.internal.m
    public final void e0(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
