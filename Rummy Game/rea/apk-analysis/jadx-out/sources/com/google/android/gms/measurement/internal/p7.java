package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class p7 implements Runnable {
    final /* synthetic */ Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3968b;

    p7(w7 w7Var, Boolean bool) {
        this.f3968b = w7Var;
        this.a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3968b.R(this.a, true);
    }
}
