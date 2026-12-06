package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u9 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ca f4021b;

    u9(ca caVar, long j) {
        this.f4021b = caVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca.r(this.f4021b, this.a);
    }
}
