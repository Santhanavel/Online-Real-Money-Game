package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g6 {
    private long A;
    private long B;
    private String C;
    private boolean D;
    private long E;
    private long F;
    private final q5 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3893b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3894e;
    private String f;
    private long g;
    private long h;
    private long i;
    private String j;
    private long k;
    private String l;
    private long m;
    private long n;
    private boolean o;
    private long p;
    private boolean q;
    private String r;
    private Boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3895t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f3896u;
    private String v;
    private long w;
    private long x;
    private long y;
    private long z;

    g6(q5 q5Var, String str) {
        com.google.android.gms.common.internal.r.k(q5Var);
        com.google.android.gms.common.internal.r.g(str);
        this.a = q5Var;
        this.f3893b = str;
        q5Var.a().h();
    }

    public final long A() {
        this.a.a().h();
        return this.p;
    }

    public final void B(long j) {
        this.a.a().h();
        this.D |= this.i != j;
        this.i = j;
    }

    public final void C(long j) {
        com.google.android.gms.common.internal.r.a(j >= 0);
        this.a.a().h();
        this.D = (this.g != j) | this.D;
        this.g = j;
    }

    public final void D(long j) {
        this.a.a().h();
        this.D |= this.h != j;
        this.h = j;
    }

    public final void E(boolean z) {
        this.a.a().h();
        this.D |= this.o != z;
        this.o = z;
    }

    public final void F(Boolean bool) {
        this.a.a().h();
        this.D |= !g5.a(this.s, bool);
        this.s = bool;
    }

    public final void G(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.f3894e, str);
        this.f3894e = str;
    }

    public final void H(List list) {
        this.a.a().h();
        if (g5.a(this.f3896u, list)) {
            return;
        }
        this.D = true;
        this.f3896u = list != null ? new ArrayList(list) : null;
    }

    public final void I(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.v, str);
        this.v = str;
    }

    public final boolean J() {
        this.a.a().h();
        return this.q;
    }

    public final boolean K() {
        this.a.a().h();
        return this.o;
    }

    public final boolean L() {
        this.a.a().h();
        return this.D;
    }

    public final long M() {
        this.a.a().h();
        return this.k;
    }

    public final long N() {
        this.a.a().h();
        return this.E;
    }

    public final long O() {
        this.a.a().h();
        return this.z;
    }

    public final long P() {
        this.a.a().h();
        return this.A;
    }

    public final long Q() {
        this.a.a().h();
        return this.y;
    }

    public final long R() {
        this.a.a().h();
        return this.x;
    }

    public final long S() {
        this.a.a().h();
        return this.B;
    }

    public final long T() {
        this.a.a().h();
        return this.w;
    }

    public final long U() {
        this.a.a().h();
        return this.n;
    }

    public final long V() {
        this.a.a().h();
        return this.f3895t;
    }

    public final long W() {
        this.a.a().h();
        return this.F;
    }

    public final long X() {
        this.a.a().h();
        return this.m;
    }

    public final long Y() {
        this.a.a().h();
        return this.i;
    }

    public final long Z() {
        this.a.a().h();
        return this.g;
    }

    public final String a() {
        this.a.a().h();
        return this.f3894e;
    }

    public final long a0() {
        this.a.a().h();
        return this.h;
    }

    public final String b() {
        this.a.a().h();
        return this.v;
    }

    public final Boolean b0() {
        this.a.a().h();
        return this.s;
    }

    public final List c() {
        this.a.a().h();
        return this.f3896u;
    }

    public final String c0() {
        this.a.a().h();
        return this.r;
    }

    public final void d() {
        this.a.a().h();
        this.D = false;
    }

    public final String d0() {
        this.a.a().h();
        String str = this.C;
        z(null);
        return str;
    }

    public final void e() {
        this.a.a().h();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.a.b().w().b("Bundle index overflow. appId", f4.z(this.f3893b));
            j = 0;
        }
        this.D = true;
        this.g = j;
    }

    public final String e0() {
        this.a.a().h();
        return this.f3893b;
    }

    public final void f(String str) {
        this.a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ g5.a(this.r, str);
        this.r = str;
    }

    public final String f0() {
        this.a.a().h();
        return this.c;
    }

    public final void g(boolean z) {
        this.a.a().h();
        this.D |= this.q != z;
        this.q = z;
    }

    public final String g0() {
        this.a.a().h();
        return this.l;
    }

    public final void h(long j) {
        this.a.a().h();
        this.D |= this.p != j;
        this.p = j;
    }

    public final String h0() {
        this.a.a().h();
        return this.j;
    }

    public final void i(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.c, str);
        this.c = str;
    }

    public final String i0() {
        this.a.a().h();
        return this.f;
    }

    public final void j(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.l, str);
        this.l = str;
    }

    public final String j0() {
        this.a.a().h();
        return this.d;
    }

    public final void k(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.j, str);
        this.j = str;
    }

    public final String k0() {
        this.a.a().h();
        return this.C;
    }

    public final void l(long j) {
        this.a.a().h();
        this.D |= this.k != j;
        this.k = j;
    }

    public final void m(long j) {
        this.a.a().h();
        this.D |= this.E != j;
        this.E = j;
    }

    public final void n(long j) {
        this.a.a().h();
        this.D |= this.z != j;
        this.z = j;
    }

    public final void o(long j) {
        this.a.a().h();
        this.D |= this.A != j;
        this.A = j;
    }

    public final void p(long j) {
        this.a.a().h();
        this.D |= this.y != j;
        this.y = j;
    }

    public final void q(long j) {
        this.a.a().h();
        this.D |= this.x != j;
        this.x = j;
    }

    public final void r(long j) {
        this.a.a().h();
        this.D |= this.B != j;
        this.B = j;
    }

    public final void s(long j) {
        this.a.a().h();
        this.D |= this.w != j;
        this.w = j;
    }

    public final void t(long j) {
        this.a.a().h();
        this.D |= this.n != j;
        this.n = j;
    }

    public final void u(long j) {
        this.a.a().h();
        this.D |= this.f3895t != j;
        this.f3895t = j;
    }

    public final void v(long j) {
        this.a.a().h();
        this.D |= this.F != j;
        this.F = j;
    }

    public final void w(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.f, str);
        this.f = str;
    }

    public final void x(String str) {
        this.a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ g5.a(this.d, str);
        this.d = str;
    }

    public final void y(long j) {
        this.a.a().h();
        this.D |= this.m != j;
        this.m = j;
    }

    public final void z(String str) {
        this.a.a().h();
        this.D |= !g5.a(this.C, str);
        this.C = str;
    }
}
