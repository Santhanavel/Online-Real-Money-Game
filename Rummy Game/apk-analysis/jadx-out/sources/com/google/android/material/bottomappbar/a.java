package com.google.android.material.bottomappbar;

import com.google.android.material.q.f;
import com.google.android.material.q.m;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends f implements Cloneable {
    private float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f4112b;
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4113e;

    @Override // com.google.android.material.q.f
    public void a(float f, float f3, float f4, m mVar) {
        float f5 = this.c;
        if (f5 == 0.0f) {
            mVar.l(f, 0.0f);
            return;
        }
        float f6 = ((this.f4112b * 2.0f) + f5) / 2.0f;
        float f7 = f4 * this.a;
        float f8 = f3 + this.f4113e;
        float f9 = (this.d * f4) + ((1.0f - f4) * f6);
        if (f9 / f6 >= 1.0f) {
            mVar.l(f, 0.0f);
            return;
        }
        float f10 = f6 + f7;
        float f11 = f9 + f7;
        float fSqrt = (float) Math.sqrt((f10 * f10) - (f11 * f11));
        float f12 = f8 - fSqrt;
        float f13 = f8 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f11));
        float f14 = 90.0f - degrees;
        mVar.l(f12, 0.0f);
        float f15 = f7 * 2.0f;
        mVar.a(f12 - f7, 0.0f, f12 + f7, f15, 270.0f, degrees);
        mVar.a(f8 - f6, (-f6) - f9, f8 + f6, f6 - f9, 180.0f - f14, (f14 * 2.0f) - 180.0f);
        mVar.a(f13 - f7, 0.0f, f13 + f7, f15, 270.0f - degrees, degrees);
        mVar.l(f, 0.0f);
    }

    float b() {
        return this.d;
    }

    float c() {
        return this.f4112b;
    }

    float d() {
        return this.a;
    }

    public float e() {
        return this.c;
    }

    void f(float f) {
        this.d = f;
    }

    void g(float f) {
        this.f4112b = f;
    }

    void h(float f) {
        this.a = f;
    }

    public void i(float f) {
        this.c = f;
    }

    void j(float f) {
        this.f4113e = f;
    }
}
