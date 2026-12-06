package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements y0 {
    private final b1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3484b = false;

    public f0(b1 b1Var) {
        this.a = b1Var;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b() {
        if (this.f3484b) {
            this.f3484b = false;
            this.a.q(new e0(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void d(int i) {
        this.a.p(null);
        this.a.o.b(i, this.f3484b);
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void e() {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T f(T t2) {
        h(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final boolean g() {
        if (this.f3484b) {
            return false;
        }
        Set<r2> set = this.a.n.w;
        if (set == null || set.isEmpty()) {
            this.a.p(null);
            return true;
        }
        this.f3484b = true;
        Iterator<r2> it = set.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2) {
        try {
            this.a.n.x.a(t2);
            x0 x0Var = this.a.n;
            com.google.android.gms.common.api.a.f fVar = x0Var.o.get(t2.s());
            com.google.android.gms.common.internal.r.l(fVar, "Appropriate Api was not requested.");
            if (fVar.isConnected() || !this.a.g.containsKey(t2.s())) {
                t2.u(fVar);
            } else {
                t2.w(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.a.q(new d0(this, this));
        }
        return t2;
    }

    final void j() {
        if (this.f3484b) {
            this.f3484b = false;
            this.a.n.x.b();
            g();
        }
    }
}
