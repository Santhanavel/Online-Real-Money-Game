package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h6 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j6 f3905b;

    h6(j6 j6Var, hb hbVar) {
        this.f3905b = j6Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3905b.a.e();
        this.f3905b.a.p(this.a);
    }
}
