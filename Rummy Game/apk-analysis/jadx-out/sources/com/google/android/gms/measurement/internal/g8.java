package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g8 implements Runnable {
    final /* synthetic */ d8 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d8 f3898b;
    final /* synthetic */ long c;
    final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m8 f3899e;

    g8(m8 m8Var, d8 d8Var, d8 d8Var2, long j, boolean z) {
        this.f3899e = m8Var;
        this.a = d8Var;
        this.f3898b = d8Var2;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3899e.p(this.a, this.f3898b, this.c, this.d, null);
    }
}
