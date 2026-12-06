package com.airbnb.lottie.u;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2136b;

    public void a(float f) {
        float f3 = this.a + f;
        this.a = f3;
        int i = this.f2136b + 1;
        this.f2136b = i;
        if (i == Integer.MAX_VALUE) {
            this.a = f3 / 2.0f;
            this.f2136b = i / 2;
        }
    }
}
