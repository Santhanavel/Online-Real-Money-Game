package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class a7 implements Runnable {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3844b;

    a7(w7 w7Var, long j) {
        this.f3844b = w7Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3844b.a.F().k.b(this.a);
        this.f3844b.a.b().q().b("Session timeout duration set", Long.valueOf(this.a));
    }
}
