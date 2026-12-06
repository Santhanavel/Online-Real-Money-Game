package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements c {
    private final a3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.play.core.internal.f1<Context> f4334b;
    private com.google.android.play.core.internal.f1<f2> c;
    private com.google.android.play.core.internal.f1<a0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.play.core.internal.f1<w0> f4335e;
    private com.google.android.play.core.internal.f1<p> f;
    private com.google.android.play.core.internal.f1<String> g;
    private com.google.android.play.core.internal.f1<j3> h;
    private com.google.android.play.core.internal.f1<Executor> i;
    private com.google.android.play.core.internal.f1<k1> j;
    private com.google.android.play.core.internal.f1<u> k;
    private com.google.android.play.core.internal.f1<q0> l;
    private com.google.android.play.core.internal.f1<p2> m;
    private com.google.android.play.core.internal.f1<y1> n;
    private com.google.android.play.core.internal.f1<com.google.android.play.core.common.b> o;
    private com.google.android.play.core.internal.f1<d2> p;
    private com.google.android.play.core.internal.f1<i2> q;
    private com.google.android.play.core.internal.f1<h0> r;
    private com.google.android.play.core.internal.f1<n1> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.play.core.internal.f1<t0> f4336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.play.core.internal.f1<k0> f4337u;
    private com.google.android.play.core.internal.f1<Executor> v;
    private com.google.android.play.core.internal.f1<s1> w;
    private com.google.android.play.core.internal.f1<com.google.android.play.core.splitinstall.j> x;
    private com.google.android.play.core.internal.f1<v2> y;

    /* synthetic */ o0(a3 a3Var) {
        this.a = a3Var;
        f3 f3Var = new f3(a3Var);
        this.f4334b = f3Var;
        com.google.android.play.core.internal.f1<f2> f1VarB = com.google.android.play.core.internal.e1.b(new g2(f3Var));
        this.c = f1VarB;
        this.d = com.google.android.play.core.internal.e1.b(new b0(this.f4334b, f1VarB));
        com.google.android.play.core.internal.f1<w0> f1VarB2 = com.google.android.play.core.internal.e1.b(x0.a);
        this.f4335e = f1VarB2;
        this.f = com.google.android.play.core.internal.e1.b(new q(this.f4334b, f1VarB2));
        this.g = com.google.android.play.core.internal.e1.b(new g3(this.f4334b));
        this.h = new com.google.android.play.core.internal.d1();
        com.google.android.play.core.internal.f1<Executor> f1VarB3 = com.google.android.play.core.internal.e1.b(b3.a);
        this.i = f1VarB3;
        this.j = com.google.android.play.core.internal.e1.b(new l1(this.d, this.h, this.f4335e, f1VarB3));
        com.google.android.play.core.internal.d1 d1Var = new com.google.android.play.core.internal.d1();
        this.k = d1Var;
        this.l = com.google.android.play.core.internal.e1.b(new r0(this.d, this.h, d1Var, this.f4335e));
        this.m = com.google.android.play.core.internal.e1.b(new q2(this.d));
        this.n = com.google.android.play.core.internal.e1.b(new z1(this.d));
        com.google.android.play.core.internal.f1<com.google.android.play.core.common.b> f1VarB4 = com.google.android.play.core.internal.e1.b(com.google.android.play.core.common.d.b());
        this.o = f1VarB4;
        this.p = com.google.android.play.core.internal.e1.b(new e2(this.d, this.h, this.j, this.i, this.f4335e, f1VarB4));
        this.q = com.google.android.play.core.internal.e1.b(new j2(this.d, this.h));
        com.google.android.play.core.internal.f1<h0> f1VarB5 = com.google.android.play.core.internal.e1.b(new i0(this.h));
        this.r = f1VarB5;
        com.google.android.play.core.internal.f1<n1> f1VarB6 = com.google.android.play.core.internal.e1.b(new o1(this.j, this.d, f1VarB5));
        this.s = f1VarB6;
        this.f4336t = com.google.android.play.core.internal.e1.b(new u0(this.j, this.h, this.l, this.m, this.n, this.p, this.q, f1VarB6));
        this.f4337u = com.google.android.play.core.internal.e1.b(l0.a);
        com.google.android.play.core.internal.f1<Executor> f1VarB7 = com.google.android.play.core.internal.e1.b(h3.a);
        this.v = f1VarB7;
        com.google.android.play.core.internal.d1.b(this.k, com.google.android.play.core.internal.e1.b(new v(this.f4334b, this.j, this.f4336t, this.h, this.f4335e, this.f4337u, this.i, f1VarB7)));
        com.google.android.play.core.internal.f1<s1> f1VarB8 = com.google.android.play.core.internal.e1.b(new t1(this.g, this.k, this.f4335e, this.f4334b, this.c, this.i));
        this.w = f1VarB8;
        com.google.android.play.core.internal.d1.b(this.h, com.google.android.play.core.internal.e1.b(new e3(this.f4334b, this.f, f1VarB8)));
        com.google.android.play.core.internal.f1<com.google.android.play.core.splitinstall.j> f1VarB9 = com.google.android.play.core.internal.e1.b(com.google.android.play.core.splitinstall.k.b(this.f4334b));
        this.x = f1VarB9;
        com.google.android.play.core.internal.f1<v2> f1VarB10 = com.google.android.play.core.internal.e1.b(new w2(this.d, this.h, this.k, f1VarB9, this.j, this.f4335e, this.f4337u, this.i, this.o));
        this.y = f1VarB10;
        com.google.android.play.core.internal.e1.b(new d3(f1VarB10, this.f4334b));
    }

    @Override // com.google.android.play.core.assetpacks.c
    public final void a(AssetPackExtractionService assetPackExtractionService) {
        assetPackExtractionService.f4280b = f3.c(this.a);
        assetPackExtractionService.c = this.y.a();
        assetPackExtractionService.d = this.d.a();
    }
}
