package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.he;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class q7 implements Runnable {
    final /* synthetic */ i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f3983b;
    final /* synthetic */ int c;
    final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f3984e;
    final /* synthetic */ i f;
    final /* synthetic */ w7 g;

    q7(w7 w7Var, i iVar, long j, int i, long j2, boolean z, i iVar2) {
        this.g = w7Var;
        this.a = iVar;
        this.f3983b = j;
        this.c = i;
        this.d = j2;
        this.f3984e = z;
        this.f = iVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.L(this.a);
        this.g.A(this.f3983b, false);
        w7.f0(this.g, this.a, this.c, this.d, true, this.f3984e);
        he.b();
        if (this.g.a.z().B(null, r3.G0)) {
            w7.e0(this.g, this.a, this.f);
        }
    }
}
