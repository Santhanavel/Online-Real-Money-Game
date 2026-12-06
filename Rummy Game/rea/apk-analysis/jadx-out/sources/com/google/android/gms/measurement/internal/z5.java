package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class z5 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j6 f4050b;

    z5(j6 j6Var, hb hbVar) {
        this.f4050b = j6Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4050b.a.e();
        ua uaVar = this.f4050b.a;
        hb hbVar = this.a;
        uaVar.a().h();
        uaVar.g();
        com.google.android.gms.common.internal.r.g(hbVar.a);
        uaVar.R(hbVar);
    }
}
