package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b1 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c2 f3848b;

    b1(c2 c2Var, long j) {
        this.f3848b = c2Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3848b.q(this.a);
    }
}
