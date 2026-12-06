package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class p0 implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {
    final /* synthetic */ s0 a;

    /* synthetic */ p0(s0 s0Var, o0 o0Var) {
        this.a = s0Var;
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void j(int i) {
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void k(com.google.android.gms.common.b bVar) {
        this.a.f3522b.lock();
        try {
            if (this.a.q(bVar)) {
                this.a.i();
                this.a.n();
            } else {
                this.a.l(bVar);
            }
        } finally {
            this.a.f3522b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void m(Bundle bundle) {
        com.google.android.gms.common.internal.r.k(this.a.r);
        p1.c.a.c.e.g gVar = this.a.k;
        com.google.android.gms.common.internal.r.k(gVar);
        gVar.l(new n0(this.a));
    }
}
