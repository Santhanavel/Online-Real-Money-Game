package com.facebook.imagepipeline.c;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.s;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.producers.a1;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.b1;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.c1;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.e1;
import com.facebook.imagepipeline.producers.f0;
import com.facebook.imagepipeline.producers.g0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.l0;
import com.facebook.imagepipeline.producers.m0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.q;
import com.facebook.imagepipeline.producers.r;
import com.facebook.imagepipeline.producers.s0;
import com.facebook.imagepipeline.producers.t;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.producers.u;
import com.facebook.imagepipeline.producers.w0;
import com.facebook.imagepipeline.producers.x0;
import com.facebook.imagepipeline.producers.y0;

/* JADX INFO: compiled from: ProducerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    protected ContentResolver a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Resources f2803b;
    protected AssetManager c;
    protected final com.facebook.common.memory.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.facebook.imagepipeline.decoder.b f2804e;
    protected final com.facebook.imagepipeline.decoder.d f;
    protected final boolean g;
    protected final boolean h;
    protected final boolean i;
    protected final f j;
    protected final com.facebook.common.memory.g k;
    protected final com.facebook.imagepipeline.cache.e l;
    protected final com.facebook.imagepipeline.cache.e m;
    protected final s<com.facebook.cache.common.b, PooledByteBuffer> n;
    protected final s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> o;
    protected final com.facebook.imagepipeline.cache.f p;
    protected final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> q;
    protected final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> r;
    protected final com.facebook.imagepipeline.b.f s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final int f2805t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final int f2806u;
    protected boolean v;
    protected final a w;
    protected final int x;
    protected final boolean y;

    public o(Context context, com.facebook.common.memory.a aVar, com.facebook.imagepipeline.decoder.b bVar, com.facebook.imagepipeline.decoder.d dVar, boolean z, boolean z2, boolean z3, f fVar, com.facebook.common.memory.g gVar, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, s<com.facebook.cache.common.b, PooledByteBuffer> sVar2, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar2, com.facebook.imagepipeline.b.f fVar3, int i, int i2, boolean z4, int i3, a aVar2, boolean z5, int i4) {
        this.a = context.getApplicationContext().getContentResolver();
        this.f2803b = context.getApplicationContext().getResources();
        this.c = context.getApplicationContext().getAssets();
        this.d = aVar;
        this.f2804e = bVar;
        this.f = dVar;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = fVar;
        this.k = gVar;
        this.o = sVar;
        this.n = sVar2;
        this.l = eVar;
        this.m = eVar2;
        this.p = fVar2;
        this.s = fVar3;
        this.q = new com.facebook.imagepipeline.cache.d<>(i4);
        this.r = new com.facebook.imagepipeline.cache.d<>(i4);
        this.f2805t = i;
        this.f2806u = i2;
        this.v = z4;
        this.x = i3;
        this.w = aVar2;
        this.y = z5;
    }

    public static com.facebook.imagepipeline.producers.a a(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new com.facebook.imagepipeline.producers.a(n0Var);
    }

    public static com.facebook.imagepipeline.producers.k h(n0<com.facebook.imagepipeline.image.d> n0Var, n0<com.facebook.imagepipeline.image.d> n0Var2) {
        return new com.facebook.imagepipeline.producers.k(n0Var, n0Var2);
    }

    public l0 A(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new l0(this.o, this.p, n0Var);
    }

    public m0 B(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new m0(n0Var, this.s, this.j.c());
    }

    public s0 C() {
        return new s0(this.j.e(), this.k, this.a);
    }

    public t0 D(n0<com.facebook.imagepipeline.image.d> n0Var, boolean z, com.facebook.imagepipeline.k.d dVar) {
        return new t0(this.j.c(), this.k, n0Var, z, dVar);
    }

    public <T> w0<T> E(n0<T> n0Var) {
        return new w0<>(n0Var);
    }

    public <T> a1<T> F(n0<T> n0Var) {
        return new a1<>(5, this.j.b(), n0Var);
    }

    public b1 G(c1<com.facebook.imagepipeline.image.d>[] c1VarArr) {
        return new b1(c1VarArr);
    }

    public e1 H(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new e1(this.j.c(), this.k, n0Var);
    }

    public <T> n0<T> b(n0<T> n0Var, y0 y0Var) {
        return new x0(n0Var, y0Var);
    }

    public com.facebook.imagepipeline.producers.f c(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.f(this.o, this.p, n0Var);
    }

    public com.facebook.imagepipeline.producers.g d(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.g(this.p, n0Var);
    }

    public com.facebook.imagepipeline.producers.h e(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.h(this.o, this.p, n0Var);
    }

    public com.facebook.imagepipeline.producers.i f(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.i(n0Var, this.f2805t, this.f2806u, this.v);
    }

    public com.facebook.imagepipeline.producers.j g(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.j(this.n, this.l, this.m, this.p, this.q, this.r, n0Var);
    }

    public n0<com.facebook.imagepipeline.image.d> i(j0 j0Var) {
        return null;
    }

    public com.facebook.imagepipeline.producers.m j() {
        return new com.facebook.imagepipeline.producers.m(this.k);
    }

    public com.facebook.imagepipeline.producers.n k(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new com.facebook.imagepipeline.producers.n(this.d, this.j.a(), this.f2804e, this.f, this.g, this.h, this.i, n0Var, this.x, this.w, null, p1.b.d.c.o.a);
    }

    public com.facebook.imagepipeline.producers.o l(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return new com.facebook.imagepipeline.producers.o(n0Var, this.j.g());
    }

    public q m(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new q(this.l, this.m, this.p, n0Var);
    }

    public r n(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new r(this.l, this.m, this.p, n0Var);
    }

    public com.facebook.imagepipeline.producers.s o(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new com.facebook.imagepipeline.producers.s(this.p, this.y, n0Var);
    }

    public t p(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new t(this.n, this.p, n0Var);
    }

    public u q(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new u(this.l, this.m, this.p, this.q, this.r, n0Var);
    }

    public a0 r() {
        return new a0(this.j.e(), this.k, this.c);
    }

    public b0 s() {
        return new b0(this.j.e(), this.k, this.a);
    }

    public c0 t() {
        return new c0(this.j.e(), this.k, this.a);
    }

    public LocalExifThumbnailProducer u() {
        return new LocalExifThumbnailProducer(this.j.f(), this.k, this.a);
    }

    public e0 v() {
        return new e0(this.j.e(), this.k);
    }

    public f0 w() {
        return new f0(this.j.e(), this.k, this.f2803b);
    }

    public g0 x() {
        return new g0(this.j.e(), this.a);
    }

    public n0<com.facebook.imagepipeline.image.d> y(j0 j0Var) {
        return new i0(this.k, this.d, j0Var);
    }

    public k0 z(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return new k0(this.l, this.p, this.k, this.d, n0Var);
    }
}
