package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class j9 implements Runnable {
    final /* synthetic */ l9 a;

    j9(l9 l9Var) {
        this.a = l9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.a.c;
        Context contextF = m9Var.a.f();
        this.a.c.a.d();
        m9.M(m9Var, new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
