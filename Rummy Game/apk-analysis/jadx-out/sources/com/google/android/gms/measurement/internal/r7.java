package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.he;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r7 implements Runnable {
    final /* synthetic */ i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3994b;
    final /* synthetic */ long c;
    final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i f3995e;
    final /* synthetic */ w7 f;

    r7(w7 w7Var, i iVar, int i, long j, boolean z, i iVar2) {
        this.f = w7Var;
        this.a = iVar;
        this.f3994b = i;
        this.c = j;
        this.d = z;
        this.f3995e = iVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.L(this.a);
        w7.f0(this.f, this.a, this.f3994b, this.c, false, this.d);
        he.b();
        if (this.f.a.z().B(null, r3.G0)) {
            w7.e0(this.f, this.a, this.f3995e);
        }
    }
}
