package com.airbnb.lottie.r.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements e, com.airbnb.lottie.r.c.a.b, k {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2096b;
    private final com.airbnb.lottie.model.layer.a c;
    private final u.b.d<LinearGradient> d = new u.b.d<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u.b.d<RadialGradient> f2097e = new u.b.d<>();
    private final Path f = new Path();
    private final Paint g = new com.airbnb.lottie.r.a(1);
    private final RectF h = new RectF();
    private final List<m> i = new ArrayList();
    private final GradientType j;
    private final com.airbnb.lottie.r.c.a<com.airbnb.lottie.model.content.c, com.airbnb.lottie.model.content.c> k;
    private final com.airbnb.lottie.r.c.a<Integer, Integer> l;
    private final com.airbnb.lottie.r.c.a<PointF, PointF> m;
    private final com.airbnb.lottie.r.c.a<PointF, PointF> n;
    private com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> o;
    private com.airbnb.lottie.r.c.p p;
    private final com.airbnb.lottie.g q;
    private final int r;

    public h(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.d dVar) {
        this.c = aVar;
        this.a = dVar.f();
        this.f2096b = dVar.i();
        this.q = gVar;
        this.j = dVar.e();
        this.f.setFillType(dVar.c());
        this.r = (int) (gVar.n().d() / 32.0f);
        com.airbnb.lottie.r.c.a<com.airbnb.lottie.model.content.c, com.airbnb.lottie.model.content.c> aVarA = dVar.d().a();
        this.k = aVarA;
        aVarA.a(this);
        aVar.i(this.k);
        com.airbnb.lottie.r.c.a<Integer, Integer> aVarA2 = dVar.g().a();
        this.l = aVarA2;
        aVarA2.a(this);
        aVar.i(this.l);
        com.airbnb.lottie.r.c.a<PointF, PointF> aVarA3 = dVar.h().a();
        this.m = aVarA3;
        aVarA3.a(this);
        aVar.i(this.m);
        com.airbnb.lottie.r.c.a<PointF, PointF> aVarA4 = dVar.b().a();
        this.n = aVarA4;
        aVarA4.a(this);
        aVar.i(this.n);
    }

    private int[] e(int[] iArr) {
        com.airbnb.lottie.r.c.p pVar = this.p;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int h() {
        int iRound = Math.round(this.m.f() * this.r);
        int iRound2 = Math.round(this.n.f() * this.r);
        int iRound3 = Math.round(this.k.f() * this.r);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient i() {
        long jH = h();
        LinearGradient linearGradientF = this.d.f(jH);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        com.airbnb.lottie.model.content.c cVarH = this.k.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, e(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.d.j(jH, linearGradient);
        return linearGradient;
    }

    private RadialGradient j() {
        long jH = h();
        RadialGradient radialGradientF = this.f2097e.f(jH);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        com.airbnb.lottie.model.content.c cVarH = this.k.h();
        int[] iArrE = e(cVarH.a());
        float[] fArrB = cVarH.b();
        float f = pointFH.x;
        float f3 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f, pointFH2.y - f3);
        RadialGradient radialGradient = new RadialGradient(f, f3, fHypot <= 0.0f ? 0.001f : fHypot, iArrE, fArrB, Shader.TileMode.CLAMP);
        this.f2097e.j(jH, radialGradient);
        return radialGradient;
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        this.q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.i.add((m) cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.e
    public void c(com.airbnb.lottie.model.d dVar, int i, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        com.airbnb.lottie.u.g.l(dVar, i, list, dVar2, this);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.f2096b) {
            return;
        }
        com.airbnb.lottie.c.a("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader shaderI = this.j == GradientType.LINEAR ? i() : j();
        shaderI.setLocalMatrix(matrix);
        this.g.setShader(shaderI);
        com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> aVar = this.o;
        if (aVar != null) {
            this.g.setColorFilter(aVar.h());
        }
        this.g.setAlpha(com.airbnb.lottie.u.g.c((int) ((((i / 255.0f) * this.l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f, this.g);
        com.airbnb.lottie.c.b("GradientFillContent#draw");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        if (t2 == com.airbnb.lottie.l.d) {
            this.l.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.C) {
            com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> aVar = this.o;
            if (aVar != null) {
                this.c.C(aVar);
            }
            if (cVar == null) {
                this.o = null;
                return;
            }
            com.airbnb.lottie.r.c.p pVar = new com.airbnb.lottie.r.c.p(cVar);
            this.o = pVar;
            pVar.a(this);
            this.c.i(this.o);
            return;
        }
        if (t2 == com.airbnb.lottie.l.D) {
            com.airbnb.lottie.r.c.p pVar2 = this.p;
            if (pVar2 != null) {
                this.c.C(pVar2);
            }
            if (cVar == null) {
                this.p = null;
                return;
            }
            com.airbnb.lottie.r.c.p pVar3 = new com.airbnb.lottie.r.c.p(cVar);
            this.p = pVar3;
            pVar3.a(this);
            this.c.i(this.p);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.a;
    }
}
