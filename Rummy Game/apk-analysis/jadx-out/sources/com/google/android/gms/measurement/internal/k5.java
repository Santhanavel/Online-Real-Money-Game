package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k5 implements Thread.UncaughtExceptionHandler {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n5 f3932b;

    public k5(n5 n5Var, String str) {
        this.f3932b = n5Var;
        com.google.android.gms.common.internal.r.k(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f3932b.a.b().r().b(this.a, th);
    }
}
