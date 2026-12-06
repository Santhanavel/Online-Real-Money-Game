package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends p1.c.a.c.e.b.d implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {
    private static final com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> h = p1.c.a.c.e.f.c;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3502b;
    private final com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> c;
    private final Set<Scope> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.internal.e f3503e;
    private p1.c.a.c.e.g f;
    private j2 g;

    public k2(Context context, Handler handler, com.google.android.gms.common.internal.e eVar) {
        com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a = h;
        this.a = context;
        this.f3502b = handler;
        com.google.android.gms.common.internal.r.l(eVar, "ClientSettings must not be null");
        this.f3503e = eVar;
        this.d = eVar.g();
        this.c = abstractC0221a;
    }

    static /* bridge */ /* synthetic */ void Y0(k2 k2Var, p1.c.a.c.e.b.l lVar) {
        com.google.android.gms.common.b bVarG = lVar.G();
        if (bVarG.a0()) {
            com.google.android.gms.common.internal.x0 x0VarH = lVar.H();
            com.google.android.gms.common.internal.r.k(x0VarH);
            com.google.android.gms.common.internal.x0 x0Var = x0VarH;
            com.google.android.gms.common.b bVarG2 = x0Var.G();
            if (!bVarG2.a0()) {
                String strValueOf = String.valueOf(bVarG2);
                String.valueOf(strValueOf).length();
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(strValueOf)), new Exception());
                k2Var.g.b(bVarG2);
                k2Var.f.b();
                return;
            }
            k2Var.g.c(x0Var.H(), k2Var.d);
        } else {
            k2Var.g.b(bVarG);
        }
        k2Var.f.b();
    }

    @Override // p1.c.a.c.e.b.f
    public final void U(p1.c.a.c.e.b.l lVar) {
        this.f3502b.post(new i2(this, lVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.a$f, p1.c.a.c.e.g] */
    public final void c1(j2 j2Var) {
        p1.c.a.c.e.g gVar = this.f;
        if (gVar != null) {
            gVar.b();
        }
        this.f3503e.l(Integer.valueOf(System.identityHashCode(this)));
        com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a = this.c;
        Context context = this.a;
        Looper looper = this.f3502b.getLooper();
        com.google.android.gms.common.internal.e eVar = this.f3503e;
        this.f = abstractC0221a.c(context, looper, eVar, eVar.h(), this, this);
        this.g = j2Var;
        Set<Scope> set = this.d;
        if (set == null || set.isEmpty()) {
            this.f3502b.post(new h2(this));
        } else {
            this.f.t();
        }
    }

    public final void f1() {
        p1.c.a.c.e.g gVar = this.f;
        if (gVar != null) {
            gVar.b();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void j(int i) {
        this.f.b();
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void k(com.google.android.gms.common.b bVar) {
        this.g.b(bVar);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void m(Bundle bundle) {
        this.f.l(this);
    }
}
