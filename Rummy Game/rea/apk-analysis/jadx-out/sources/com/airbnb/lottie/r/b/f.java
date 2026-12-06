package com.airbnb.lottie.r.b;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements m, com.airbnb.lottie.r.c.a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2092b;
    private final com.airbnb.lottie.g c;
    private final com.airbnb.lottie.r.c.a<?, PointF> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.r.c.a<?, PointF> f2093e;
    private final com.airbnb.lottie.model.content.a f;
    private boolean h;
    private final Path a = new Path();
    private b g = new b();

    public f(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        this.f2092b = aVar2.b();
        this.c = gVar;
        this.d = aVar2.d().a();
        this.f2093e = aVar2.c().a();
        this.f = aVar2;
        aVar.i(this.d);
        aVar.i(this.f2093e);
        this.d.a(this);
        this.f2093e.a(this);
    }

    private void e() {
        this.h = false;
        this.c.invalidateSelf();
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
                    this.g.a(sVar);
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
        if (t2 == com.airbnb.lottie.l.g) {
            this.d.m(cVar);
        } else if (t2 == com.airbnb.lottie.l.j) {
            this.f2093e.m(cVar);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.f2092b;
    }

    @Override // com.airbnb.lottie.r.b.m
    public Path getPath() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e()) {
            this.h = true;
            return this.a;
        }
        PointF pointFH = this.d.h();
        float f = pointFH.x / 2.0f;
        float f3 = pointFH.y / 2.0f;
        float f4 = f * 0.55228f;
        float f5 = 0.55228f * f3;
        this.a.reset();
        if (this.f.f()) {
            float f6 = -f3;
            this.a.moveTo(0.0f, f6);
            float f7 = 0.0f - f4;
            float f8 = -f;
            float f9 = 0.0f - f5;
            this.a.cubicTo(f7, f6, f8, f9, f8, 0.0f);
            float f10 = f5 + 0.0f;
            this.a.cubicTo(f8, f10, f7, f3, 0.0f, f3);
            float f11 = f4 + 0.0f;
            this.a.cubicTo(f11, f3, f, f10, f, 0.0f);
            this.a.cubicTo(f, f9, f11, f6, 0.0f, f6);
        } else {
            float f12 = -f3;
            this.a.moveTo(0.0f, f12);
            float f13 = f4 + 0.0f;
            float f14 = 0.0f - f5;
            this.a.cubicTo(f13, f12, f, f14, f, 0.0f);
            float f15 = f5 + 0.0f;
            this.a.cubicTo(f, f15, f13, f3, 0.0f, f3);
            float f16 = 0.0f - f4;
            float f17 = -f;
            this.a.cubicTo(f16, f3, f17, f15, f17, 0.0f);
            this.a.cubicTo(f17, f14, f16, f12, 0.0f, f12);
        }
        PointF pointFH2 = this.f2093e.h();
        this.a.offset(pointFH2.x, pointFH2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }
}
