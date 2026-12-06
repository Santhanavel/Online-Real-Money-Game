package com.airbnb.lottie.v;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f2143b;

    public d(float f, float f3) {
        this.a = f;
        this.f2143b = f3;
    }

    public boolean a(float f, float f3) {
        return this.a == f && this.f2143b == f3;
    }

    public float b() {
        return this.a;
    }

    public float c() {
        return this.f2143b;
    }

    public void d(float f, float f3) {
        this.a = f;
        this.f2143b = f3;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
