package com.airbnb.lottie.model;

import android.graphics.PointF;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final PointF a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f2034b;
    private final PointF c;

    public a() {
        this.a = new PointF();
        this.f2034b = new PointF();
        this.c = new PointF();
    }

    public PointF a() {
        return this.a;
    }

    public PointF b() {
        return this.f2034b;
    }

    public PointF c() {
        return this.c;
    }

    public void d(float f, float f3) {
        this.a.set(f, f3);
    }

    public void e(float f, float f3) {
        this.f2034b.set(f, f3);
    }

    public void f(float f, float f3) {
        this.c.set(f, f3);
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.a = pointF;
        this.f2034b = pointF2;
        this.c = pointF3;
    }
}
