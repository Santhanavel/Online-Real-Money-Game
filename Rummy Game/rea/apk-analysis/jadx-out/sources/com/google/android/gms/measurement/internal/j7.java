package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class j7 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3925b;
    final /* synthetic */ String c;
    final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ w7 f3926e;

    j7(w7 w7Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f3926e = w7Var;
        this.a = atomicReference;
        this.f3925b = str2;
        this.c = str3;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3926e.a.L().W(this.a, null, this.f3925b, this.c, this.d);
    }
}
