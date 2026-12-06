package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y9 {
    private x9 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ca f4048b;

    y9(ca caVar) {
        this.f4048b = caVar;
    }

    final void a(long j) {
        this.a = new x9(this, this.f4048b.a.c().a(), j);
        this.f4048b.c.postDelayed(this.a, 2000L);
    }

    final void b() {
        this.f4048b.h();
        x9 x9Var = this.a;
        if (x9Var != null) {
            this.f4048b.c.removeCallbacks(x9Var);
        }
        this.f4048b.a.F().q.a(false);
    }
}
