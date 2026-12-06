package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f9 implements Runnable {
    final /* synthetic */ u3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l9 f3889b;

    f9(l9 l9Var, u3 u3Var) {
        this.f3889b = l9Var;
        this.a = u3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f3889b) {
            this.f3889b.a = false;
            if (!this.f3889b.c.z()) {
                this.f3889b.c.a.b().v().a("Connected to service");
                this.f3889b.c.x(this.a);
            }
        }
    }
}
