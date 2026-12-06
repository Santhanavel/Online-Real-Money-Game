package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class j8 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m8 f3927b;

    j8(m8 m8Var, long j) {
        this.f3927b = m8Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3927b.a.y().n(this.a);
        this.f3927b.f3946e = null;
    }
}
