package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r9 implements Runnable {
    final /* synthetic */ ua a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f3997b;

    r9(t9 t9Var, ua uaVar, Runnable runnable) {
        this.a = uaVar;
        this.f3997b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e();
        this.a.j0(this.f3997b);
        this.a.B();
    }
}
