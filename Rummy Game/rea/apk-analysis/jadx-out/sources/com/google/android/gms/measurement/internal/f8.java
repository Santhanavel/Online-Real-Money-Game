package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f8 implements Runnable {
    final /* synthetic */ Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d8 f3887b;
    final /* synthetic */ d8 c;
    final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m8 f3888e;

    f8(m8 m8Var, Bundle bundle, d8 d8Var, d8 d8Var2, long j) {
        this.f3888e = m8Var;
        this.a = bundle;
        this.f3887b = d8Var;
        this.c = d8Var2;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m8.x(this.f3888e, this.a, this.f3887b, this.c, this.d);
    }
}
