package com.airbnb.lottie.r.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements e, com.airbnb.lottie.r.c.a.b, k {
    private final com.airbnb.lottie.model.layer.a c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2095e;
    private final com.airbnb.lottie.r.c.a<Integer, Integer> g;
    private final com.airbnb.lottie.r.c.a<Integer, Integer> h;
    private com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> i;
    private final com.airbnb.lottie.g j;
    private final Path a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2094b = new com.airbnb.lottie.r.a(1);
    private final List<m> f = new ArrayList();

    public g(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.i iVar) {
        this.c = aVar;
        this.d = iVar.d();
        this.f2095e = iVar.f();
        this.j = gVar;
        if (iVar.b() == null || iVar.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        this.a.setFillType(iVar.c());
        com.airbnb.lottie.r.c.a<Integer, Integer> aVarA = iVar.b().a();
        this.g = aVarA;
        aVarA.a(this);
        aVar.i(this.g);
        com.airbnb.lottie.r.c.a<Integer, Integer> aVarA2 = iVar.e().a();
        this.h = aVarA2;
        aVarA2.a(this);
        aVar.i(this.h);
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        this.j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.f.add((m) cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.e
    public void c(com.airbnb.lottie.model.d dVar, int i, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        com.airbnb.lottie.u.g.l(dVar, i, list, dVar2, this);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.f2095e) {
            return;
        }
        com.airbnb.lottie.c.a("FillContent#draw");
        this.f2094b.setColor(((com.airbnb.lottie.r.c.b) this.g).o());
        this.f2094b.setAlpha(com.airbnb.lottie.u.g.c((int) ((((i / 255.0f) * this.h.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> aVar = this.i;
        if (aVar != null) {
            this.f2094b.setColorFilter(aVar.h());
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(this.f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.f2094b);
        com.airbnb.lottie.c.b("FillContent#draw");
    }

    @Override // com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        if (t2 == com.airbnb.lottie.l.a) {
            this.g.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.d) {
            this.h.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.C) {
            com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> aVar = this.i;
            if (aVar != null) {
                this.c.C(aVar);
            }
            if (cVar == null) {
                this.i = null;
                return;
            }
            com.airbnb.lottie.r.c.p pVar = new com.airbnb.lottie.r.c.p(cVar);
            this.i = pVar;
            pVar.a(this);
            this.c.i(this.i);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.d;
    }
}
