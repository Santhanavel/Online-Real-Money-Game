package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v9 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ca f4031b;

    v9(ca caVar, long j) {
        this.f4031b = caVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca.q(this.f4031b, this.a);
    }
}
