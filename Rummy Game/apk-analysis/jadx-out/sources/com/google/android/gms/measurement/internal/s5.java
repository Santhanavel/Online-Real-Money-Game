package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s5 implements Runnable {
    final /* synthetic */ d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hb f4004b;
    final /* synthetic */ j6 c;

    s5(j6 j6Var, d dVar, hb hbVar) {
        this.c = j6Var;
        this.a = dVar;
        this.f4004b = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        if (this.a.c.G() == null) {
            this.c.a.s(this.a, this.f4004b);
        } else {
            this.c.a.y(this.a, this.f4004b);
        }
    }
}
