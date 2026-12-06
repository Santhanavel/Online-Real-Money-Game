package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d7 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3870b;

    d7(w7 w7Var, long j) {
        this.f3870b = w7Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3870b.A(this.a, true);
        this.f3870b.a.L().S(new AtomicReference());
    }
}
