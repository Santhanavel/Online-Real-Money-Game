package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.p;
import com.facebook.imagepipeline.cache.s;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p1.b.d.c.j;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: PipelineDraweeController.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends com.facebook.drawee.controller.a<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.imagepipeline.image.f> {
    private static final Class<?> M = d.class;
    private final s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> A;
    private com.facebook.cache.common.b B;
    private n<com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>> C;
    private boolean D;
    private p1.b.d.c.f<com.facebook.imagepipeline.f.a> E;
    private com.facebook.drawee.backends.pipeline.i.g F;
    private Set<com.facebook.imagepipeline.h.e> G;
    private com.facebook.drawee.backends.pipeline.i.b H;
    private com.facebook.drawee.backends.pipeline.h.b I;
    private ImageRequest J;
    private ImageRequest[] K;
    private ImageRequest L;
    private final com.facebook.imagepipeline.f.a y;
    private final p1.b.d.c.f<com.facebook.imagepipeline.f.a> z;

    public d(Resources resources, com.facebook.drawee.components.a aVar, com.facebook.imagepipeline.f.a aVar2, Executor executor, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar) {
        super(aVar, executor, null, null);
        this.y = new a(resources, aVar2);
        this.z = fVar;
        this.A = sVar;
    }

    private void p0(n<com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>> nVar) {
        this.C = nVar;
        t0(null);
    }

    private Drawable s0(p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar, com.facebook.imagepipeline.image.b bVar) {
        Drawable drawableB;
        if (fVar == null) {
            return null;
        }
        for (com.facebook.imagepipeline.f.a aVar : fVar) {
            if (aVar.a(bVar) && (drawableB = aVar.b(bVar)) != null) {
                return drawableB;
            }
        }
        return null;
    }

    private void t0(com.facebook.imagepipeline.image.b bVar) {
        if (this.D) {
            if (s() == null) {
                com.facebook.drawee.a.a aVar = new com.facebook.drawee.a.a();
                com.facebook.drawee.a.b.a aVar2 = new com.facebook.drawee.a.b.a(aVar);
                this.I = new com.facebook.drawee.backends.pipeline.h.b();
                k(aVar2);
                Z(aVar);
            }
            if (this.H == null) {
                h0(this.I);
            }
            if (s() instanceof com.facebook.drawee.a.a) {
                B0(bVar, (com.facebook.drawee.a.a) s());
            }
        }
    }

    @Override // com.facebook.drawee.controller.a
    protected Uri A() {
        return com.facebook.fresco.ui.common.f.a(this.J, this.L, this.K, ImageRequest.w);
    }

    public void A0(boolean z) {
        this.D = z;
    }

    protected void B0(com.facebook.imagepipeline.image.b bVar, com.facebook.drawee.a.a aVar) {
        o oVarA;
        aVar.i(w());
        com.facebook.drawee.c.b bVarC = c();
        p.b bVarL = null;
        if (bVarC != null && (oVarA = p.a(bVarC.f())) != null) {
            bVarL = oVarA.l();
        }
        aVar.m(bVarL);
        int iB = this.I.b();
        aVar.l(com.facebook.drawee.backends.pipeline.i.d.b(iB), com.facebook.drawee.backends.pipeline.h.a.a(iB));
        if (bVar == null) {
            aVar.h();
        } else {
            aVar.j(bVar.b(), bVar.a());
            aVar.k(bVar.f());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.drawee.controller.a
    protected void O(Drawable drawable) {
        if (drawable instanceof p1.b.f.a.a) {
            ((p1.b.f.a.a) drawable).a();
        }
    }

    @Override // com.facebook.drawee.controller.a, com.facebook.drawee.c.a
    public void f(com.facebook.drawee.c.b bVar) {
        super.f(bVar);
        t0(null);
    }

    public synchronized void h0(com.facebook.drawee.backends.pipeline.i.b bVar) {
        if (this.H instanceof com.facebook.drawee.backends.pipeline.i.a) {
            ((com.facebook.drawee.backends.pipeline.i.a) this.H).b(bVar);
        } else if (this.H != null) {
            this.H = new com.facebook.drawee.backends.pipeline.i.a(this.H, bVar);
        } else {
            this.H = bVar;
        }
    }

    public synchronized void i0(com.facebook.imagepipeline.h.e eVar) {
        if (this.G == null) {
            this.G = new HashSet();
        }
        this.G.add(eVar);
    }

    protected void j0() {
        synchronized (this) {
            this.H = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public Drawable m(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("PipelineDraweeController#createDrawable");
            }
            k.i(com.facebook.common.references.a.s(aVar));
            com.facebook.imagepipeline.image.b bVarL = aVar.l();
            t0(bVarL);
            Drawable drawableS0 = s0(this.E, bVarL);
            if (drawableS0 != null) {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                return drawableS0;
            }
            Drawable drawableS1 = s0(this.z, bVarL);
            if (drawableS1 != null) {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                return drawableS1;
            }
            Drawable drawableB = this.y.b(bVarL);
            if (drawableB != null) {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                return drawableB;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + bVarL);
        } catch (Throwable th) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public com.facebook.common.references.a<com.facebook.imagepipeline.image.b> o() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            if (this.A != null && this.B != null) {
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.A.get(this.B);
                if (aVar == null || aVar.l().c().a()) {
                    return aVar;
                }
                aVar.close();
                return null;
            }
            return null;
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public int y(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
        if (aVar != null) {
            return aVar.m();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.image.f z(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
        k.i(com.facebook.common.references.a.s(aVar));
        return aVar.l();
    }

    public synchronized com.facebook.imagepipeline.h.e o0() {
        com.facebook.drawee.backends.pipeline.i.c cVar = this.H != null ? new com.facebook.drawee.backends.pipeline.i.c(w(), this.H) : null;
        if (this.G == null) {
            return cVar;
        }
        com.facebook.imagepipeline.h.c cVar2 = new com.facebook.imagepipeline.h.c(this.G);
        if (cVar != null) {
            cVar2.l(cVar);
        }
        return cVar2;
    }

    public void q0(n<com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>> nVar, String str, com.facebook.cache.common.b bVar, Object obj, p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar, com.facebook.drawee.backends.pipeline.i.b bVar2) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("PipelineDraweeController#initialize");
        }
        super.D(str, obj);
        p0(nVar);
        this.B = bVar;
        z0(fVar);
        j0();
        t0(null);
        h0(bVar2);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    protected synchronized void r0(com.facebook.drawee.backends.pipeline.i.f fVar, AbstractDraweeControllerBuilder<e, ImageRequest, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.imagepipeline.image.f> abstractDraweeControllerBuilder, n<Boolean> nVar) {
        if (this.F != null) {
            this.F.f();
        }
        if (fVar != null) {
            if (this.F == null) {
                this.F = new com.facebook.drawee.backends.pipeline.i.g(AwakeTimeSinceBootClock.get(), this, nVar);
            }
            this.F.c(fVar);
            this.F.g(true);
            this.F.i(abstractDraweeControllerBuilder);
        }
        this.J = abstractDraweeControllerBuilder.n();
        this.K = abstractDraweeControllerBuilder.m();
        this.L = abstractDraweeControllerBuilder.o();
    }

    @Override // com.facebook.drawee.controller.a
    protected com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> t() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("PipelineDraweeController#getDataSource");
        }
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.v(M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar = this.C.get();
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return bVar;
    }

    @Override // com.facebook.drawee.controller.a
    public String toString() {
        j.b bVarC = j.c(this);
        bVarC.b("super", super.toString());
        bVarC.b("dataSourceSupplier", this.C);
        return bVarC.toString();
    }

    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public Map<String, Object> J(com.facebook.imagepipeline.image.f fVar) {
        if (fVar == null) {
            return null;
        }
        return fVar.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void L(String str, com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
        super.L(str, aVar);
        synchronized (this) {
            if (this.H != null) {
                this.H.a(str, 6, true, "PipelineDraweeController");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void Q(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
        com.facebook.common.references.a.g(aVar);
    }

    public synchronized void x0(com.facebook.drawee.backends.pipeline.i.b bVar) {
        if (this.H instanceof com.facebook.drawee.backends.pipeline.i.a) {
            ((com.facebook.drawee.backends.pipeline.i.a) this.H).c(bVar);
        } else {
            if (this.H == bVar) {
                this.H = null;
            }
        }
    }

    public synchronized void y0(com.facebook.imagepipeline.h.e eVar) {
        if (this.G == null) {
            return;
        }
        this.G.remove(eVar);
    }

    public void z0(p1.b.d.c.f<com.facebook.imagepipeline.f.a> fVar) {
        this.E = fVar;
    }
}
