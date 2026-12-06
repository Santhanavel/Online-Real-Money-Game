package com.airbnb.lottie.r.b;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends a {
    private final String o;
    private final boolean p;
    private final u.b.d<LinearGradient> q;
    private final u.b.d<RadialGradient> r;
    private final RectF s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final GradientType f2098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f2099u;
    private final com.airbnb.lottie.r.c.a<com.airbnb.lottie.model.content.c, com.airbnb.lottie.model.content.c> v;
    private final com.airbnb.lottie.r.c.a<PointF, PointF> w;
    private final com.airbnb.lottie.r.c.a<PointF, PointF> x;
    private com.airbnb.lottie.r.c.p y;

    public i(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.e eVar) {
        super(gVar, aVar, eVar.b().toPaintCap(), eVar.g().toPaintJoin(), eVar.i(), eVar.k(), eVar.m(), eVar.h(), eVar.c());
        this.q = new u.b.d<>();
        this.r = new u.b.d<>();
        this.s = new RectF();
        this.o = eVar.j();
        this.f2098t = eVar.f();
        this.p = eVar.n();
        this.f2099u = (int) (gVar.n().d() / 32.0f);
        com.airbnb.lottie.r.c.a<com.airbnb.lottie.model.content.c, com.airbnb.lottie.model.content.c> aVarA = eVar.e().a();
        this.v = aVarA;
        aVarA.a(this);
        aVar.i(this.v);
        com.airbnb.lottie.r.c.a<PointF, PointF> aVarA2 = eVar.l().a();
        this.w = aVarA2;
        aVarA2.a(this);
        aVar.i(this.w);
        com.airbnb.lottie.r.c.a<PointF, PointF> aVarA3 = eVar.d().a();
        this.x = aVarA3;
        aVarA3.a(this);
        aVar.i(this.x);
    }

    private int[] i(int[] iArr) {
        com.airbnb.lottie.r.c.p pVar = this.y;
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

    private int j() {
        int iRound = Math.round(this.w.f() * this.f2099u);
        int iRound2 = Math.round(this.x.f() * this.f2099u);
        int iRound3 = Math.round(this.v.f() * this.f2099u);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient k() {
        long j = j();
        LinearGradient linearGradientF = this.q.f(j);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.w.h();
        PointF pointFH2 = this.x.h();
        com.airbnb.lottie.model.content.c cVarH = this.v.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, i(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.q.j(j, linearGradient);
        return linearGradient;
    }

    private RadialGradient l() {
        long j = j();
        RadialGradient radialGradientF = this.r.f(j);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.w.h();
        PointF pointFH2 = this.x.h();
        com.airbnb.lottie.model.content.c cVarH = this.v.h();
        int[] iArrI = i(cVarH.a());
        float[] fArrB = cVarH.b();
        float f = pointFH.x;
        float f3 = pointFH.y;
        RadialGradient radialGradient = new RadialGradient(f, f3, (float) Math.hypot(pointFH2.x - f, pointFH2.y - f3), iArrI, fArrB, Shader.TileMode.CLAMP);
        this.r.j(j, radialGradient);
        return radialGradient;
    }

    @Override // com.airbnb.lottie.r.b.a, com.airbnb.lottie.r.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        if (this.p) {
            return;
        }
        d(this.s, matrix, false);
        Shader shaderK = this.f2098t == GradientType.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.i.setShader(shaderK);
        super.f(canvas, matrix, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.r.b.a, com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        super.g(t2, cVar);
        if (t2 == com.airbnb.lottie.l.D) {
            com.airbnb.lottie.r.c.p pVar = this.y;
            if (pVar != null) {
                this.f.C(pVar);
            }
            if (cVar == null) {
                this.y = null;
                return;
            }
            com.airbnb.lottie.r.c.p pVar2 = new com.airbnb.lottie.r.c.p(cVar);
            this.y = pVar2;
            pVar2.a(this);
            this.f.i(this.y);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.o;
    }
}
