package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends f3 {
    private final u.b.b<b<?>> f;
    private final g g;

    a0(i iVar, g gVar, com.google.android.gms.common.e eVar) {
        super(iVar, eVar);
        this.f = new u.b.b<>();
        this.g = gVar;
        this.a.b("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, g gVar, b<?> bVar) {
        i iVarC = LifecycleCallback.c(activity);
        a0 a0Var = (a0) iVarC.c("ConnectionlessLifecycleHelper", a0.class);
        if (a0Var == null) {
            a0Var = new a0(iVarC, gVar, com.google.android.gms.common.e.r());
        }
        com.google.android.gms.common.internal.r.l(bVar, "ApiKey cannot be null");
        a0Var.f.add(bVar);
        gVar.d(a0Var);
    }

    private final void v() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.d(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.g.e(this);
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void m(com.google.android.gms.common.b bVar, int i) {
        this.g.J(bVar, i);
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void n() {
        this.g.b();
    }

    final u.b.b<b<?>> t() {
        return this.f;
    }
}
