package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s7 implements Runnable {
    final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f4005b;

    s7(w7 w7Var, boolean z) {
        this.f4005b = w7Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.f4005b.a.o();
        boolean zN = this.f4005b.a.n();
        this.f4005b.a.k(this.a);
        if (zN == this.a) {
            this.f4005b.a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.a));
        }
        if (this.f4005b.a.o() == zO || this.f4005b.a.o() != this.f4005b.a.n()) {
            this.f4005b.a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.a), Boolean.valueOf(zO));
        }
        this.f4005b.S();
    }
}
