package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k8 implements Runnable {
    final /* synthetic */ d8 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f3933b;
    final /* synthetic */ m8 c;

    k8(m8 m8Var, d8 d8Var, long j) {
        this.c = m8Var;
        this.a = d8Var;
        this.f3933b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.q(this.a, false, this.f3933b);
        m8 m8Var = this.c;
        m8Var.f3946e = null;
        m8Var.a.L().u(null);
    }
}
