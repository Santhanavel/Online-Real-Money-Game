package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e6 implements Runnable {
    final /* synthetic */ xa a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hb f3878b;
    final /* synthetic */ j6 c;

    e6(j6 j6Var, xa xaVar, hb hbVar) {
        this.c = j6Var;
        this.a = xaVar;
        this.f3878b = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        if (this.a.G() == null) {
            this.c.a.t(this.a, this.f3878b);
        } else {
            this.c.a.A(this.a, this.f3878b);
        }
    }
}
