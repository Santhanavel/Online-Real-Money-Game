package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class a9 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f3845b;
    final /* synthetic */ w c;
    final /* synthetic */ m9 d;

    a9(m9 m9Var, boolean z, hb hbVar, boolean z2, w wVar, String str) {
        this.d = m9Var;
        this.a = hbVar;
        this.f3845b = z2;
        this.c = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.d;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        com.google.android.gms.common.internal.r.k(this.a);
        this.d.r(u3Var, this.f3845b ? null : this.c, this.a);
        this.d.E();
    }
}
