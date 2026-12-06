package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b6 implements Runnable {
    final /* synthetic */ w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hb f3852b;
    final /* synthetic */ j6 c;

    b6(j6 j6Var, w wVar, hb hbVar) {
        this.c = j6Var;
        this.a = wVar;
        this.f3852b = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.J(this.c.m(this.a, this.f3852b), this.f3852b);
    }
}
