package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o implements Runnable {
    final /* synthetic */ m6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f3956b;

    o(p pVar, m6 m6Var) {
        this.f3956b = pVar;
        this.a = m6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d();
        if (c.a()) {
            this.a.a().z(this);
            return;
        }
        boolean zE = this.f3956b.e();
        this.f3956b.c = 0L;
        if (zE) {
            this.f3956b.c();
        }
    }
}
