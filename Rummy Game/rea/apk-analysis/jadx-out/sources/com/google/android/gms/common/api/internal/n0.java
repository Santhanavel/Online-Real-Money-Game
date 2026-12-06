package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n0 extends p1.c.a.c.e.b.d {
    private final WeakReference<s0> a;

    n0(s0 s0Var) {
        this.a = new WeakReference<>(s0Var);
    }

    @Override // p1.c.a.c.e.b.f
    public final void U(p1.c.a.c.e.b.l lVar) {
        s0 s0Var = this.a.get();
        if (s0Var == null) {
            return;
        }
        s0Var.a.q(new m0(this, s0Var, s0Var, lVar));
    }
}
