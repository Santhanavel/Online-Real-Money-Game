package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s3 implements Runnable {
    final /* synthetic */ LifecycleCallback a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3526b;
    final /* synthetic */ t3 c;

    s3(t3 t3Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = t3Var;
        this.a = lifecycleCallback;
        this.f3526b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t3 t3Var = this.c;
        if (t3Var.f3531b > 0) {
            this.a.f(t3Var.c != null ? t3Var.c.getBundle(this.f3526b) : null);
        }
        if (this.c.f3531b >= 2) {
            this.a.j();
        }
        if (this.c.f3531b >= 3) {
            this.a.h();
        }
        if (this.c.f3531b >= 4) {
            this.a.k();
        }
        if (this.c.f3531b >= 5) {
            this.a.g();
        }
    }
}
