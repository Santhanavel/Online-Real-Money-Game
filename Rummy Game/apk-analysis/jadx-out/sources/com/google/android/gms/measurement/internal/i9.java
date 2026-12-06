package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i9 implements Runnable {
    final /* synthetic */ u3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l9 f3919b;

    i9(l9 l9Var, u3 u3Var) {
        this.f3919b = l9Var;
        this.a = u3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f3919b) {
            this.f3919b.a = false;
            if (!this.f3919b.c.z()) {
                this.f3919b.c.a.b().q().a("Connected to remote service");
                this.f3919b.c.x(this.a);
            }
        }
    }
}
