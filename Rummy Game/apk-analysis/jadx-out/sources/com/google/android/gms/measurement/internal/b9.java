package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b9 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f3855b;
    final /* synthetic */ d c;
    final /* synthetic */ d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m9 f3856e;

    b9(m9 m9Var, boolean z, hb hbVar, boolean z2, d dVar, d dVar2) {
        this.f3856e = m9Var;
        this.a = hbVar;
        this.f3855b = z2;
        this.c = dVar;
        this.d = dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.f3856e;
        u3 u3Var = m9Var.d;
        if (u3Var == null) {
            m9Var.a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        com.google.android.gms.common.internal.r.k(this.a);
        this.f3856e.r(u3Var, this.f3855b ? null : this.c, this.a);
        this.f3856e.E();
    }
}
