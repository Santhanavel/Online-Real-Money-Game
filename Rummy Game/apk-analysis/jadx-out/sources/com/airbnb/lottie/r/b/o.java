package com.airbnb.lottie.r.b;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements com.airbnb.lottie.r.c.a.b, k, m {
    private final String c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.g f2105e;
    private final com.airbnb.lottie.r.c.a<?, PointF> f;
    private final com.airbnb.lottie.r.c.a<?, PointF> g;
    private final com.airbnb.lottie.r.c.a<?, Float> h;
    private boolean j;
    private final Path a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f2104b = new RectF();
    private b i = new b();

    public o(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.f fVar) {
        this.c = fVar.c();
        this.d = fVar.f();
        this.f2105e = gVar;
        this.f = fVar.d().a();
        this.g = fVar.e().a();
        this.h = fVar.b().a();
        aVar.i(this.f);
        aVar.i(this.g);
        aVar.i(this.h);
        this.f.a(this);
        this.g.a(this);
        this.h.a(this);
    }

    private void e() {
        this.j = false;
        this.f2105e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        e();
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.i.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.e
    public void c(com.airbnb.lottie.model.d dVar, int i, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        com.airbnb.lottie.u.g.l(dVar, i, list, dVar2, this);
    }

    @Override // com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        if (t2 == com.airbnb.lottie.l.h) {
            this.g.m(cVar);
        } else if (t2 == com.airbnb.lottie.l.j) {
            this.f.m(cVar);
        } else if (t2 == com.airbnb.lottie.l.i) {
            this.h.m(cVar);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.c;
    }

    @Override // com.airbnb.lottie.r.b.m
    public Path getPath() {
        if (this.j) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.j = true;
            return this.a;
        }
        PointF pointFH = this.g.h();
        float f = pointFH.x / 2.0f;
        float f3 = pointFH.y / 2.0f;
        com.airbnb.lottie.r.c.a<?, Float> aVar = this.h;
        float fO = aVar == null ? 0.0f : ((com.airbnb.lottie.r.c.c) aVar).o();
        float fMin = Math.min(f, f3);
        if (fO > fMin) {
            fO = fMin;
        }
        PointF pointFH2 = this.f.h();
        this.a.moveTo(pointFH2.x + f, (pointFH2.y - f3) + fO);
        this.a.lineTo(pointFH2.x + f, (pointFH2.y + f3) - fO);
        if (fO > 0.0f) {
            RectF rectF = this.f2104b;
            float f4 = pointFH2.x;
            float f5 = fO * 2.0f;
            float f6 = pointFH2.y;
            rectF.set((f4 + f) - f5, (f6 + f3) - f5, f4 + f, f6 + f3);
            this.a.arcTo(this.f2104b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x - f) + fO, pointFH2.y + f3);
        if (fO > 0.0f) {
            RectF rectF2 = this.f2104b;
            float f7 = pointFH2.x;
            float f8 = pointFH2.y;
            float f9 = fO * 2.0f;
            rectF2.set(f7 - f, (f8 + f3) - f9, (f7 - f) + f9, f8 + f3);
            this.a.arcTo(this.f2104b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFH2.x - f, (pointFH2.y - f3) + fO);
        if (fO > 0.0f) {
            RectF rectF3 = this.f2104b;
            float f10 = pointFH2.x;
            float f11 = pointFH2.y;
            float f12 = fO * 2.0f;
            rectF3.set(f10 - f, f11 - f3, (f10 - f) + f12, (f11 - f3) + f12);
            this.a.arcTo(this.f2104b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x + f) - fO, pointFH2.y - f3);
        if (fO > 0.0f) {
            RectF rectF4 = this.f2104b;
            float f13 = pointFH2.x;
            float f14 = fO * 2.0f;
            float f15 = pointFH2.y;
            rectF4.set((f13 + f) - f14, f15 - f3, f13 + f, (f15 - f3) + f14);
            this.a.arcTo(this.f2104b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.j = true;
        return this.a;
    }
}
