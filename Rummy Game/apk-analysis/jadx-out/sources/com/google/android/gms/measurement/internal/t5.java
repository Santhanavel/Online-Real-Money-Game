package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t5 implements Runnable {
    final /* synthetic */ d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j6 f4009b;

    t5(j6 j6Var, d dVar) {
        this.f4009b = j6Var;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4009b.a.e();
        if (this.a.c.G() == null) {
            this.f4009b.a.r(this.a);
        } else {
            this.f4009b.a.x(this.a);
        }
    }
}
