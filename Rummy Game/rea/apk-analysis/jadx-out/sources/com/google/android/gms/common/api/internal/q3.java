package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q3 implements Runnable {
    final /* synthetic */ LifecycleCallback a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3518b;
    final /* synthetic */ r3 c;

    q3(r3 r3Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = r3Var;
        this.a = lifecycleCallback;
        this.f3518b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.c;
        if (r3Var.f3521b > 0) {
            this.a.f(r3Var.c != null ? r3Var.c.getBundle(this.f3518b) : null);
        }
        if (this.c.f3521b >= 2) {
            this.a.j();
        }
        if (this.c.f3521b >= 3) {
            this.a.h();
        }
        if (this.c.f3521b >= 4) {
            this.a.k();
        }
        if (this.c.f3521b >= 5) {
            this.a.g();
        }
    }
}
