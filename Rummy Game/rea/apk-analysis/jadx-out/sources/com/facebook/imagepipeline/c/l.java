package com.facebook.imagepipeline.c;

import android.content.Context;
import android.os.Build;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.q;
import com.facebook.imagepipeline.producers.v;
import com.facebook.imagepipeline.producers.y0;
import com.facebook.imagepipeline.producers.z0;

/* JADX INFO: compiled from: ImagePipelineFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Class<?> f2797t = l.class;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static l f2798u;
    private static boolean v;
    private static h w;
    private final y0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f2799b;
    private final a c;
    private com.facebook.imagepipeline.cache.i<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.cache.p<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> f2800e;
    private com.facebook.imagepipeline.cache.i<com.facebook.cache.common.b, PooledByteBuffer> f;
    private com.facebook.imagepipeline.cache.p<com.facebook.cache.common.b, PooledByteBuffer> g;
    private com.facebook.imagepipeline.cache.e h;
    private p1.b.b.a.i i;
    private com.facebook.imagepipeline.decoder.b j;
    private h k;
    private com.facebook.imagepipeline.k.d l;
    private o m;
    private p n;
    private com.facebook.imagepipeline.cache.e o;
    private p1.b.b.a.i p;
    private com.facebook.imagepipeline.b.f q;
    private com.facebook.imagepipeline.platform.d r;
    private com.facebook.imagepipeline.a.a.a s;

    public l(j jVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ImagePipelineConfig()");
        }
        p1.b.d.c.k.g(jVar);
        j jVar2 = jVar;
        this.f2799b = jVar2;
        this.a = jVar2.C().t() ? new v(jVar.E().b()) : new z0(jVar.E().b());
        com.facebook.common.references.a.J(jVar.C().b());
        this.c = new a(jVar.f());
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    private h a() {
        return new h(r(), this.f2799b.k(), this.f2799b.b(), this.f2799b.d(), e(), h(), m(), s(), this.f2799b.l(), this.a, this.f2799b.C().i(), this.f2799b.C().v(), this.f2799b.z(), this.f2799b);
    }

    private com.facebook.imagepipeline.a.a.a c() {
        if (this.s == null) {
            this.s = com.facebook.imagepipeline.a.a.b.a(o(), this.f2799b.E(), d(), this.f2799b.C().A(), this.f2799b.t());
        }
        return this.s;
    }

    private com.facebook.imagepipeline.decoder.b i() {
        com.facebook.imagepipeline.decoder.b bVarC;
        if (this.j == null) {
            if (this.f2799b.B() != null) {
                this.j = this.f2799b.B();
            } else {
                com.facebook.imagepipeline.a.a.a aVarC = c();
                com.facebook.imagepipeline.decoder.b bVarB = null;
                if (aVarC != null) {
                    bVarB = aVarC.b();
                    bVarC = aVarC.c();
                } else {
                    bVarC = null;
                }
                if (this.f2799b.x() == null) {
                    this.j = new com.facebook.imagepipeline.decoder.a(bVarB, bVarC, p());
                } else {
                    this.j = new com.facebook.imagepipeline.decoder.a(bVarB, bVarC, p(), this.f2799b.x().a());
                    p1.b.h.d.d().f(this.f2799b.x().b());
                }
            }
        }
        return this.j;
    }

    private com.facebook.imagepipeline.k.d k() {
        if (this.l == null) {
            if (this.f2799b.v() == null && this.f2799b.u() == null && this.f2799b.C().w()) {
                this.l = new com.facebook.imagepipeline.k.h(this.f2799b.C().f());
            } else {
                this.l = new com.facebook.imagepipeline.k.f(this.f2799b.C().f(), this.f2799b.C().l(), this.f2799b.v(), this.f2799b.u(), this.f2799b.C().s());
            }
        }
        return this.l;
    }

    public static l l() {
        l lVar = f2798u;
        p1.b.d.c.k.h(lVar, "ImagePipelineFactory was not initialized!");
        return lVar;
    }

    private o q() {
        if (this.m == null) {
            this.m = this.f2799b.C().h().a(this.f2799b.getContext(), this.f2799b.a().k(), i(), this.f2799b.o(), this.f2799b.s(), this.f2799b.m(), this.f2799b.C().o(), this.f2799b.E(), this.f2799b.a().i(this.f2799b.c()), this.f2799b.a().j(), e(), h(), m(), s(), this.f2799b.l(), o(), this.f2799b.C().e(), this.f2799b.C().d(), this.f2799b.C().c(), this.f2799b.C().f(), f(), this.f2799b.C().B(), this.f2799b.C().j());
        }
        return this.m;
    }

    private p r() {
        boolean z = Build.VERSION.SDK_INT >= 24 && this.f2799b.C().k();
        if (this.n == null) {
            this.n = new p(this.f2799b.getContext().getApplicationContext().getContentResolver(), q(), this.f2799b.h(), this.f2799b.m(), this.f2799b.C().y(), this.a, this.f2799b.s(), z, this.f2799b.C().x(), this.f2799b.y(), k(), this.f2799b.C().r(), this.f2799b.C().p(), this.f2799b.C().C(), this.f2799b.C().a());
        }
        return this.n;
    }

    private com.facebook.imagepipeline.cache.e s() {
        if (this.o == null) {
            this.o = new com.facebook.imagepipeline.cache.e(t(), this.f2799b.a().i(this.f2799b.c()), this.f2799b.a().j(), this.f2799b.E().e(), this.f2799b.E().d(), this.f2799b.q());
        }
        return this.o;
    }

    public static synchronized void u(Context context) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ImagePipelineFactory#initialize");
        }
        v(i.J(context).K());
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    public static synchronized void v(j jVar) {
        if (f2798u != null) {
            p1.b.d.d.a.B(f2797t, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
        }
        f2798u = new l(jVar);
    }

    public com.facebook.imagepipeline.f.a b(Context context) {
        com.facebook.imagepipeline.a.a.a aVarC = c();
        if (aVarC == null) {
            return null;
        }
        return aVarC.a(context);
    }

    public com.facebook.imagepipeline.cache.i<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> d() {
        if (this.d == null) {
            this.d = this.f2799b.g().a(this.f2799b.A(), this.f2799b.w(), this.f2799b.n(), this.f2799b.r());
        }
        return this.d;
    }

    public com.facebook.imagepipeline.cache.p<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> e() {
        if (this.f2800e == null) {
            this.f2800e = q.a(d(), this.f2799b.q());
        }
        return this.f2800e;
    }

    public a f() {
        return this.c;
    }

    public com.facebook.imagepipeline.cache.i<com.facebook.cache.common.b, PooledByteBuffer> g() {
        if (this.f == null) {
            this.f = com.facebook.imagepipeline.cache.m.a(this.f2799b.D(), this.f2799b.w());
        }
        return this.f;
    }

    public com.facebook.imagepipeline.cache.p<com.facebook.cache.common.b, PooledByteBuffer> h() {
        if (this.g == null) {
            this.g = com.facebook.imagepipeline.cache.n.a(this.f2799b.i() != null ? this.f2799b.i() : g(), this.f2799b.q());
        }
        return this.g;
    }

    public h j() {
        if (!v) {
            if (this.k == null) {
                this.k = a();
            }
            return this.k;
        }
        if (w == null) {
            h hVarA = a();
            w = hVarA;
            this.k = hVarA;
        }
        return w;
    }

    public com.facebook.imagepipeline.cache.e m() {
        if (this.h == null) {
            this.h = new com.facebook.imagepipeline.cache.e(n(), this.f2799b.a().i(this.f2799b.c()), this.f2799b.a().j(), this.f2799b.E().e(), this.f2799b.E().d(), this.f2799b.q());
        }
        return this.h;
    }

    public p1.b.b.a.i n() {
        if (this.i == null) {
            this.i = this.f2799b.e().a(this.f2799b.j());
        }
        return this.i;
    }

    public com.facebook.imagepipeline.b.f o() {
        if (this.q == null) {
            this.q = com.facebook.imagepipeline.b.g.a(this.f2799b.a(), p(), f());
        }
        return this.q;
    }

    public com.facebook.imagepipeline.platform.d p() {
        if (this.r == null) {
            this.r = com.facebook.imagepipeline.platform.e.a(this.f2799b.a(), this.f2799b.C().u());
        }
        return this.r;
    }

    public p1.b.b.a.i t() {
        if (this.p == null) {
            this.p = this.f2799b.e().a(this.f2799b.p());
        }
        return this.p;
    }
}
