package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h7 implements Runnable {
    final /* synthetic */ AtomicReference a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3906b;
    final /* synthetic */ String c;
    final /* synthetic */ w7 d;

    h7(w7 w7Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.d = w7Var;
        this.a = atomicReference;
        this.f3906b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.L().U(this.a, null, this.f3906b, this.c);
    }
}
