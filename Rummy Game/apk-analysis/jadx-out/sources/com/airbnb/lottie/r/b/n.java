package com.airbnb.lottie.r.b;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements m, com.airbnb.lottie.r.c.a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2102b;
    private final com.airbnb.lottie.g c;
    private final PolystarShape.Type d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2103e;
    private final com.airbnb.lottie.r.c.a<?, Float> f;
    private final com.airbnb.lottie.r.c.a<?, PointF> g;
    private final com.airbnb.lottie.r.c.a<?, Float> h;
    private final com.airbnb.lottie.r.c.a<?, Float> i;
    private final com.airbnb.lottie.r.c.a<?, Float> j;
    private final com.airbnb.lottie.r.c.a<?, Float> k;
    private final com.airbnb.lottie.r.c.a<?, Float> l;
    private boolean n;
    private final Path a = new Path();
    private b m = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        this.c = gVar;
        this.f2102b = polystarShape.d();
        this.d = polystarShape.j();
        this.f2103e = polystarShape.k();
        this.f = polystarShape.g().a();
        this.g = polystarShape.h().a();
        this.h = polystarShape.i().a();
        this.j = polystarShape.e().a();
        this.l = polystarShape.f().a();
        if (this.d == PolystarShape.Type.STAR) {
            this.i = polystarShape.b().a();
            this.k = polystarShape.c().a();
        } else {
            this.i = null;
            this.k = null;
        }
        aVar.i(this.f);
        aVar.i(this.g);
        aVar.i(this.h);
        aVar.i(this.j);
        aVar.i(this.l);
        if (this.d == PolystarShape.Type.STAR) {
            aVar.i(this.i);
            aVar.i(this.k);
        }
        this.f.a(this);
        this.g.a(this);
        this.h.a(this);
        this.j.a(this);
        this.l.a(this);
        if (this.d == PolystarShape.Type.STAR) {
            this.i.a(this);
            this.k.a(this);
        }
    }

    private void e() {
        int iFloor = (int) Math.floor(this.f.h().floatValue());
        com.airbnb.lottie.r.c.a<?, Float> aVar = this.h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.l.h().floatValue() / 100.0f;
        float fFloatValue2 = this.j.h().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.a.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d);
        double d5 = radians + d4;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d5) * d3);
            double d6 = dCeil;
            float fSin2 = (float) (d3 * Math.sin(d5));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.a.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.a.lineTo(fCos2, fSin2);
            }
            d5 += d4;
            i++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d6;
            d3 = d3;
            d4 = d4;
        }
        PointF pointFH = this.g.h();
        this.a.offset(pointFH.x, pointFH.y);
        this.a.close();
    }

    private void h() {
        double d;
        float fCos;
        float fSin;
        float f;
        float f3;
        float fFloatValue = this.f.h().floatValue();
        com.airbnb.lottie.r.c.a<?, Float> aVar = this.h;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d3 = fFloatValue;
        float f4 = (float) (6.283185307179586d / d3);
        float f5 = f4 / 2.0f;
        float f6 = fFloatValue - ((int) fFloatValue);
        if (f6 != 0.0f) {
            radians += (double) ((1.0f - f6) * f5);
        }
        float fFloatValue2 = this.j.h().floatValue();
        float fFloatValue3 = this.i.h().floatValue();
        com.airbnb.lottie.r.c.a<?, Float> aVar2 = this.k;
        float fFloatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        com.airbnb.lottie.r.c.a<?, Float> aVar3 = this.l;
        float fFloatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (f6 != 0.0f) {
            f = ((fFloatValue2 - fFloatValue3) * f6) + fFloatValue3;
            double d4 = f;
            fCos = (float) (d4 * Math.cos(radians));
            fSin = (float) (d4 * Math.sin(radians));
            this.a.moveTo(fCos, fSin);
            d = radians + ((double) ((f4 * f6) / 2.0f));
        } else {
            double d5 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d5);
            float fSin2 = (float) (d5 * Math.sin(radians));
            this.a.moveTo(fCos2, fSin2);
            d = radians + ((double) f5);
            fCos = fCos2;
            fSin = fSin2;
            f = 0.0f;
        }
        double dCeil = Math.ceil(d3) * 2.0d;
        int i = 0;
        boolean z = false;
        while (true) {
            double d6 = i;
            if (d6 >= dCeil) {
                PointF pointFH = this.g.h();
                this.a.offset(pointFH.x, pointFH.y);
                this.a.close();
                return;
            }
            float f7 = z ? fFloatValue2 : fFloatValue3;
            float f8 = (f == 0.0f || d6 != dCeil - 2.0d) ? f5 : (f4 * f6) / 2.0f;
            double d7 = (f == 0.0f || d6 != dCeil - 1.0d) ? f7 : f;
            double d8 = dCeil;
            float fCos3 = (float) (d7 * Math.cos(d));
            float fSin3 = (float) (d7 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.a.lineTo(fCos3, fSin3);
                f3 = fFloatValue4;
            } else {
                f3 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f9 = z ? f3 : fFloatValue5;
                float f10 = z ? fFloatValue5 : f3;
                float f11 = (z ? fFloatValue3 : fFloatValue2) * f9 * 0.47829f;
                float f12 = fCos4 * f11;
                float f13 = f11 * fSin4;
                float f14 = (z ? fFloatValue2 : fFloatValue3) * f10 * 0.47829f;
                float f15 = fCos5 * f14;
                float f16 = f14 * fSin5;
                if (f6 != 0.0f) {
                    if (i == 0) {
                        f12 *= f6;
                        f13 *= f6;
                    } else if (d6 == d8 - 1.0d) {
                        f15 *= f6;
                        f16 *= f6;
                    }
                }
                this.a.cubicTo(fCos - f12, fSin - f13, fCos3 + f15, fSin3 + f16, fCos3, fSin3);
            }
            d += (double) f8;
            z = !z;
            i++;
            fCos = fCos3;
            fSin = fSin3;
            fFloatValue4 = f3;
            f = f;
            f5 = f5;
            f4 = f4;
            dCeil = d8;
        }
    }

    private void i() {
        this.n = false;
        this.c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        i();
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.m.a(sVar);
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
        com.airbnb.lottie.r.c.a<?, Float> aVar;
        com.airbnb.lottie.r.c.a<?, Float> aVar2;
        if (t2 == com.airbnb.lottie.l.s) {
            this.f.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.f2029t) {
            this.h.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.j) {
            this.g.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.f2030u && (aVar2 = this.i) != null) {
            aVar2.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.v) {
            this.j.m(cVar);
            return;
        }
        if (t2 == com.airbnb.lottie.l.w && (aVar = this.k) != null) {
            aVar.m(cVar);
        } else if (t2 == com.airbnb.lottie.l.x) {
            this.l.m(cVar);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.f2102b;
    }

    @Override // com.airbnb.lottie.r.b.m
    public Path getPath() {
        if (this.n) {
            return this.a;
        }
        this.a.reset();
        if (this.f2103e) {
            this.n = true;
            return this.a;
        }
        int i = a.a[this.d.ordinal()];
        if (i == 1) {
            h();
        } else if (i == 2) {
            e();
        }
        this.a.close();
        this.m.b(this.a);
        this.n = true;
        return this.a;
    }
}
