package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c6 implements Runnable {
    final /* synthetic */ w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3860b;
    final /* synthetic */ j6 c;

    c6(j6 j6Var, w wVar, String str) {
        this.c = j6Var;
        this.a = wVar;
        this.f3860b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        this.c.a.j(this.a, this.f3860b);
    }
}
