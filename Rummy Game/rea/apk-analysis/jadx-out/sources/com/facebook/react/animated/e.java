package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: DecayAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f2993e;
    private double f;
    private long g;
    private double h;
    private double i;
    private int j;
    private int k;

    public e(ReadableMap readableMap) {
        this.f2993e = readableMap.getDouble("velocity");
        a(readableMap);
    }

    @Override // com.facebook.react.animated.d
    public void a(ReadableMap readableMap) {
        this.f = readableMap.getDouble("deceleration");
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.j = i;
        this.k = 1;
        this.a = i == 0;
        this.g = -1L;
        this.h = 0.0d;
        this.i = 0.0d;
    }

    @Override // com.facebook.react.animated.d
    public void b(long j) {
        long j2 = j / 1000000;
        if (this.g == -1) {
            this.g = j2 - 16;
            double d = this.h;
            if (d == this.i) {
                this.h = this.f2992b.f;
            } else {
                this.f2992b.f = d;
            }
            this.i = this.f2992b.f;
        }
        double d3 = this.h;
        double d4 = this.f2993e;
        double d5 = this.f;
        double dExp = d3 + ((d4 / (1.0d - d5)) * (1.0d - Math.exp((-(1.0d - d5)) * (j2 - this.g))));
        if (Math.abs(this.i - dExp) < 0.1d) {
            int i = this.j;
            if (i != -1 && this.k >= i) {
                this.a = true;
                return;
            } else {
                this.g = -1L;
                this.k++;
            }
        }
        this.i = dExp;
        this.f2992b.f = dExp;
    }
}
