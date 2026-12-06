package com.horcrux.svg;

import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: GlyphContext.java */
/* JADX INFO: loaded from: classes2.dex */
class h {
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int L;
    private final float M;
    private final float N;
    private final float O;
    private double s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f4990t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private double f4991u;
    private double v;
    private SVGLength[] w;
    final ArrayList<f> a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<SVGLength[]> f4988b = new ArrayList<>();
    private final ArrayList<SVGLength[]> c = new ArrayList<>();
    private final ArrayList<SVGLength[]> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<SVGLength[]> f4989e = new ArrayList<>();
    private final ArrayList<double[]> f = new ArrayList<>();
    private final ArrayList<Integer> g = new ArrayList<>();
    private final ArrayList<Integer> h = new ArrayList<>();
    private final ArrayList<Integer> i = new ArrayList<>();
    private final ArrayList<Integer> j = new ArrayList<>();
    private final ArrayList<Integer> k = new ArrayList<>();
    private final ArrayList<Integer> l = new ArrayList<>();
    private final ArrayList<Integer> m = new ArrayList<>();
    private final ArrayList<Integer> n = new ArrayList<>();
    private final ArrayList<Integer> o = new ArrayList<>();
    private final ArrayList<Integer> p = new ArrayList<>();
    private double q = 12.0d;
    private f r = f.p;
    private SVGLength[] x = new SVGLength[0];
    private SVGLength[] y = new SVGLength[0];
    private SVGLength[] z = new SVGLength[0];
    private double[] A = {0.0d};
    private int G = -1;
    private int H = -1;
    private int I = -1;
    private int J = -1;
    private int K = -1;

    h(float f, float f3, float f4) {
        SVGLength[] sVGLengthArr = new SVGLength[0];
        this.w = sVGLengthArr;
        this.M = f;
        this.N = f3;
        this.O = f4;
        this.f4988b.add(sVGLengthArr);
        this.c.add(this.x);
        this.d.add(this.y);
        this.f4989e.add(this.z);
        this.f.add(this.A);
        this.g.add(Integer.valueOf(this.G));
        this.h.add(Integer.valueOf(this.H));
        this.i.add(Integer.valueOf(this.I));
        this.j.add(Integer.valueOf(this.J));
        this.k.add(Integer.valueOf(this.K));
        this.a.add(this.r);
        q();
    }

    private double[] a(ArrayList<SVGLength> arrayList) {
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = arrayList.get(i).a;
        }
        return dArr;
    }

    private SVGLength[] e(ArrayList<SVGLength> arrayList) {
        int size = arrayList.size();
        SVGLength[] sVGLengthArr = new SVGLength[size];
        for (int i = 0; i < size; i++) {
            sVGLengthArr[i] = arrayList.get(i);
        }
        return sVGLengthArr;
    }

    private f f(j jVar) {
        if (this.L > 0) {
            return this.r;
        }
        for (j parentTextRoot = jVar.getParentTextRoot(); parentTextRoot != null; parentTextRoot = parentTextRoot.getParentTextRoot()) {
            f fVarB = parentTextRoot.c().b();
            if (fVarB != f.p) {
                return fVarB;
            }
        }
        return f.p;
    }

    private static void h(ArrayList<Integer> arrayList, int i) {
        while (i >= 0) {
            arrayList.set(i, Integer.valueOf(arrayList.get(i).intValue() + 1));
            i--;
        }
    }

    private void q() {
        this.l.add(Integer.valueOf(this.B));
        this.m.add(Integer.valueOf(this.C));
        this.n.add(Integer.valueOf(this.D));
        this.o.add(Integer.valueOf(this.E));
        this.p.add(Integer.valueOf(this.F));
    }

    private void r(j jVar, ReadableMap readableMap) {
        f fVarF = f(jVar);
        this.L++;
        if (readableMap == null) {
            this.a.add(fVarF);
            return;
        }
        f fVar = new f(readableMap, fVarF, this.M);
        this.q = fVar.a;
        this.a.add(fVar);
        this.r = fVar;
    }

    private void s() {
        this.F = 0;
        this.E = 0;
        this.D = 0;
        this.C = 0;
        this.B = 0;
        this.K = -1;
        this.J = -1;
        this.I = -1;
        this.H = -1;
        this.G = -1;
        this.v = 0.0d;
        this.f4991u = 0.0d;
        this.f4990t = 0.0d;
        this.s = 0.0d;
    }

    f b() {
        return this.r;
    }

    double c() {
        return this.q;
    }

    float d() {
        return this.O;
    }

    float g() {
        return this.N;
    }

    double i() {
        h(this.i, this.D);
        int i = this.I + 1;
        SVGLength[] sVGLengthArr = this.y;
        if (i < sVGLengthArr.length) {
            this.I = i;
            this.f4991u += v.a(sVGLengthArr[i], this.N, 0.0d, this.M, this.q);
        }
        return this.f4991u;
    }

    double j() {
        h(this.j, this.E);
        int i = this.J + 1;
        SVGLength[] sVGLengthArr = this.z;
        if (i < sVGLengthArr.length) {
            this.J = i;
            this.v += v.a(sVGLengthArr[i], this.O, 0.0d, this.M, this.q);
        }
        return this.v;
    }

    double k() {
        h(this.k, this.F);
        int iMin = Math.min(this.K + 1, this.A.length - 1);
        this.K = iMin;
        return this.A[iMin];
    }

    double l(double d) {
        h(this.g, this.B);
        int i = this.G + 1;
        SVGLength[] sVGLengthArr = this.w;
        if (i < sVGLengthArr.length) {
            this.f4991u = 0.0d;
            this.G = i;
            this.s = v.a(sVGLengthArr[i], this.N, 0.0d, this.M, this.q);
        }
        double d3 = this.s + d;
        this.s = d3;
        return d3;
    }

    double m() {
        h(this.h, this.C);
        int i = this.H + 1;
        SVGLength[] sVGLengthArr = this.x;
        if (i < sVGLengthArr.length) {
            this.v = 0.0d;
            this.H = i;
            this.f4990t = v.a(sVGLengthArr[i], this.O, 0.0d, this.M, this.q);
        }
        return this.f4990t;
    }

    void n() {
        this.a.remove(this.L);
        this.l.remove(this.L);
        this.m.remove(this.L);
        this.n.remove(this.L);
        this.o.remove(this.L);
        this.p.remove(this.L);
        int i = this.L - 1;
        this.L = i;
        int i2 = this.B;
        int i3 = this.C;
        int i4 = this.D;
        int i5 = this.E;
        int i6 = this.F;
        this.r = this.a.get(i);
        this.B = this.l.get(this.L).intValue();
        this.C = this.m.get(this.L).intValue();
        this.D = this.n.get(this.L).intValue();
        this.E = this.o.get(this.L).intValue();
        this.F = this.p.get(this.L).intValue();
        if (i2 != this.B) {
            this.f4988b.remove(i2);
            this.w = this.f4988b.get(this.B);
            this.G = this.g.get(this.B).intValue();
        }
        if (i3 != this.C) {
            this.c.remove(i3);
            this.x = this.c.get(this.C);
            this.H = this.h.get(this.C).intValue();
        }
        if (i4 != this.D) {
            this.d.remove(i4);
            this.y = this.d.get(this.D);
            this.I = this.i.get(this.D).intValue();
        }
        if (i5 != this.E) {
            this.f4989e.remove(i5);
            this.z = this.f4989e.get(this.E);
            this.J = this.j.get(this.E).intValue();
        }
        if (i6 != this.F) {
            this.f.remove(i6);
            this.A = this.f.get(this.F);
            this.K = this.k.get(this.F).intValue();
        }
    }

    void o(j jVar, ReadableMap readableMap) {
        r(jVar, readableMap);
        q();
    }

    void p(boolean z, d0 d0Var, ReadableMap readableMap, ArrayList<SVGLength> arrayList, ArrayList<SVGLength> arrayList2, ArrayList<SVGLength> arrayList3, ArrayList<SVGLength> arrayList4, ArrayList<SVGLength> arrayList5) {
        if (z) {
            s();
        }
        r(d0Var, readableMap);
        if (arrayList != null && arrayList.size() != 0) {
            this.B++;
            this.G = -1;
            this.g.add(-1);
            SVGLength[] sVGLengthArrE = e(arrayList);
            this.w = sVGLengthArrE;
            this.f4988b.add(sVGLengthArrE);
        }
        if (arrayList2 != null && arrayList2.size() != 0) {
            this.C++;
            this.H = -1;
            this.h.add(-1);
            SVGLength[] sVGLengthArrE2 = e(arrayList2);
            this.x = sVGLengthArrE2;
            this.c.add(sVGLengthArrE2);
        }
        if (arrayList3 != null && arrayList3.size() != 0) {
            this.D++;
            this.I = -1;
            this.i.add(-1);
            SVGLength[] sVGLengthArrE3 = e(arrayList3);
            this.y = sVGLengthArrE3;
            this.d.add(sVGLengthArrE3);
        }
        if (arrayList4 != null && arrayList4.size() != 0) {
            this.E++;
            this.J = -1;
            this.j.add(-1);
            SVGLength[] sVGLengthArrE4 = e(arrayList4);
            this.z = sVGLengthArrE4;
            this.f4989e.add(sVGLengthArrE4);
        }
        if (arrayList5 != null && arrayList5.size() != 0) {
            this.F++;
            this.K = -1;
            this.k.add(-1);
            double[] dArrA = a(arrayList5);
            this.A = dArrA;
            this.f.add(dArrA);
        }
        q();
    }
}
