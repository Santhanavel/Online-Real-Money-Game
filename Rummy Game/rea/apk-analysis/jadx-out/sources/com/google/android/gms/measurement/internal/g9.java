package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g9 implements Runnable {
    final /* synthetic */ ComponentName a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l9 f3900b;

    g9(l9 l9Var, ComponentName componentName) {
        this.f3900b = l9Var;
        this.a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9.M(this.f3900b.c, this.a);
    }
}
