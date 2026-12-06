package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o8 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f3961b;
    final /* synthetic */ xa c;
    final /* synthetic */ m9 d;

    o8(m9 m9Var, hb hbVar, boolean z, xa xaVar) {
        this.d = m9Var;
        this.a = hbVar;
        this.f3961b = z;
        this.c = xaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.d;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        com.google.android.gms.common.internal.r.k(this.a);
        this.d.r(u3Var, this.f3961b ? null : this.c, this.a);
        this.d.E();
    }
}
