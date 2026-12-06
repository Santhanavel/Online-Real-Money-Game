package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n1 implements com.google.android.gms.common.internal.c.InterfaceC0224c, j2 {
    private final com.google.android.gms.common.api.a.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<?> f3511b;
    private com.google.android.gms.common.internal.k c = null;
    private Set<Scope> d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3512e = false;
    final /* synthetic */ g f;

    public n1(g gVar, com.google.android.gms.common.api.a.f fVar, b<?> bVar) {
        this.f = gVar;
        this.a = fVar;
        this.f3511b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.google.android.gms.common.internal.k kVar;
        if (!this.f3512e || (kVar = this.c) == null) {
            return;
        }
        this.a.d(kVar, this.d);
    }

    @Override // com.google.android.gms.common.internal.c.InterfaceC0224c
    public final void a(com.google.android.gms.common.b bVar) {
        this.f.p.post(new m1(this, bVar));
    }

    @Override // com.google.android.gms.common.api.internal.j2
    public final void b(com.google.android.gms.common.b bVar) {
        j1 j1Var = (j1) this.f.l.get(this.f3511b);
        if (j1Var != null) {
            j1Var.J(bVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.j2
    public final void c(com.google.android.gms.common.internal.k kVar, Set<Scope> set) {
        if (kVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new com.google.android.gms.common.b(4));
        } else {
            this.c = kVar;
            this.d = set;
            h();
        }
    }
}
