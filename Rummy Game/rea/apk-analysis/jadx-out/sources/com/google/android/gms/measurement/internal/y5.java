package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y5 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j6 f4044b;

    y5(j6 j6Var, hb hbVar) {
        this.f4044b = j6Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4044b.a.e();
        this.f4044b.a.u(this.a);
    }
}
