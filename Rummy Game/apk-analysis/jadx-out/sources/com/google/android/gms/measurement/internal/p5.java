package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class p5 implements Runnable {
    final /* synthetic */ u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q5 f3966b;

    p5(q5 q5Var, u6 u6Var) {
        this.f3966b = q5Var;
        this.a = u6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5.e(this.f3966b, this.a);
        this.f3966b.m(this.a.g);
    }
}
