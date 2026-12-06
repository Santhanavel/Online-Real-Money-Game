package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class da {
    private final com.google.android.gms.common.util.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3875b;

    public da(com.google.android.gms.common.util.f fVar) {
        com.google.android.gms.common.internal.r.k(fVar);
        this.a = fVar;
    }

    public final void a() {
        this.f3875b = 0L;
    }

    public final void b() {
        this.f3875b = this.a.c();
    }

    public final boolean c(long j) {
        return this.f3875b == 0 || this.a.c() - this.f3875b >= 3600000;
    }
}
