package com.facebook.drawee.backends.pipeline.i;

import android.graphics.Rect;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p1.b.d.c.n;
import p1.b.d.c.o;

/* JADX INFO: compiled from: ImagePerfMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements h {
    private final com.facebook.drawee.backends.pipeline.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.time.b f2711b;
    private final i c = new i();
    private final n<Boolean> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f2712e;
    private b f;
    private com.facebook.drawee.backends.pipeline.i.j.c g;
    private com.facebook.drawee.backends.pipeline.i.j.a h;
    private com.facebook.imagepipeline.h.c i;
    private List<f> j;
    private boolean k;

    public g(com.facebook.common.time.b bVar, com.facebook.drawee.backends.pipeline.d dVar, n<Boolean> nVar) {
        this.f2711b = bVar;
        this.a = dVar;
        this.d = nVar;
    }

    private void h() {
        if (this.h == null) {
            this.h = new com.facebook.drawee.backends.pipeline.i.j.a(this.f2711b, this.c, this, this.d, o.a);
        }
        if (this.g == null) {
            this.g = new com.facebook.drawee.backends.pipeline.i.j.c(this.f2711b, this.c);
        }
        if (this.f == null) {
            this.f = new com.facebook.drawee.backends.pipeline.i.j.b(this.c, this);
        }
        c cVar = this.f2712e;
        if (cVar == null) {
            this.f2712e = new c(this.a.w(), this.f);
        } else {
            cVar.l(this.a.w());
        }
        if (this.i == null) {
            this.i = new com.facebook.imagepipeline.h.c(this.g, this.f2712e);
        }
    }

    @Override // com.facebook.drawee.backends.pipeline.i.h
    public void a(i iVar, int i) {
        List<f> list;
        if (!this.k || (list = this.j) == null || list.isEmpty()) {
            return;
        }
        e eVarB = iVar.B();
        Iterator<f> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().b(eVarB, i);
        }
    }

    @Override // com.facebook.drawee.backends.pipeline.i.h
    public void b(i iVar, int i) {
        List<f> list;
        iVar.o(i);
        if (!this.k || (list = this.j) == null || list.isEmpty()) {
            return;
        }
        if (i == 3) {
            d();
        }
        e eVarB = iVar.B();
        Iterator<f> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(eVarB, i);
        }
    }

    public void c(f fVar) {
        if (fVar == null) {
            return;
        }
        if (this.j == null) {
            this.j = new CopyOnWriteArrayList();
        }
        this.j.add(fVar);
    }

    public void d() {
        com.facebook.drawee.c.b bVarC = this.a.c();
        if (bVarC == null || bVarC.f() == null) {
            return;
        }
        Rect bounds = bVarC.f().getBounds();
        this.c.v(bounds.width());
        this.c.u(bounds.height());
    }

    public void e() {
        List<f> list = this.j;
        if (list != null) {
            list.clear();
        }
    }

    public void f() {
        e();
        g(false);
        this.c.b();
    }

    public void g(boolean z) {
        this.k = z;
        if (!z) {
            b bVar = this.f;
            if (bVar != null) {
                this.a.x0(bVar);
            }
            com.facebook.drawee.backends.pipeline.i.j.a aVar = this.h;
            if (aVar != null) {
                this.a.R(aVar);
            }
            com.facebook.imagepipeline.h.c cVar = this.i;
            if (cVar != null) {
                this.a.y0(cVar);
                return;
            }
            return;
        }
        h();
        b bVar2 = this.f;
        if (bVar2 != null) {
            this.a.h0(bVar2);
        }
        com.facebook.drawee.backends.pipeline.i.j.a aVar2 = this.h;
        if (aVar2 != null) {
            this.a.l(aVar2);
        }
        com.facebook.imagepipeline.h.c cVar2 = this.i;
        if (cVar2 != null) {
            this.a.i0(cVar2);
        }
    }

    public void i(AbstractDraweeControllerBuilder<com.facebook.drawee.backends.pipeline.e, ImageRequest, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.imagepipeline.image.f> abstractDraweeControllerBuilder) {
        this.c.i(abstractDraweeControllerBuilder.n(), abstractDraweeControllerBuilder.o(), abstractDraweeControllerBuilder.m());
    }
}
