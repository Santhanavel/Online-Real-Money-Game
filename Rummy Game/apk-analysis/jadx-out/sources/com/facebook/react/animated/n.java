package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SpringAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class n extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3001e;
    private boolean f;
    private double g;
    private double h;
    private double i;
    private double j;
    private boolean k;
    private final b l;
    private double m;
    private double n;
    private double o;
    private double p;
    private double q;
    private int r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f3002t;

    /* JADX INFO: compiled from: SpringAnimation.java */
    private static class b {
        double a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f3003b;

        private b() {
        }
    }

    n(ReadableMap readableMap) {
        b bVar = new b();
        this.l = bVar;
        bVar.f3003b = readableMap.getDouble("initialVelocity");
        a(readableMap);
    }

    private void c(double d) {
        double dSin;
        double dSin2;
        if (e()) {
            return;
        }
        this.q += d <= 0.064d ? d : 0.064d;
        double d3 = this.h;
        double d4 = this.i;
        double d5 = this.g;
        double d6 = -this.j;
        double dSqrt = d3 / (Math.sqrt(d5 * d4) * 2.0d);
        double dSqrt2 = Math.sqrt(d5 / d4);
        double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
        double d7 = this.n - this.m;
        double d8 = this.q;
        if (dSqrt < 1.0d) {
            double dExp = Math.exp((-dSqrt) * dSqrt2 * d8);
            double d9 = dSqrt * dSqrt2;
            double d10 = d6 + (d9 * d7);
            double d11 = d8 * dSqrt3;
            dSin2 = this.n - ((((d10 / dSqrt3) * Math.sin(d11)) + (Math.cos(d11) * d7)) * dExp);
            dSin = ((d9 * dExp) * (((Math.sin(d11) * d10) / dSqrt3) + (Math.cos(d11) * d7))) - (((Math.cos(d11) * d10) - ((dSqrt3 * d7) * Math.sin(d11))) * dExp);
        } else {
            double dExp2 = Math.exp((-dSqrt2) * d8);
            double d12 = this.n - (((((dSqrt2 * d7) + d6) * d8) + d7) * dExp2);
            dSin = dExp2 * ((d6 * ((d8 * dSqrt2) - 1.0d)) + (d8 * d7 * dSqrt2 * dSqrt2));
            dSin2 = d12;
        }
        b bVar = this.l;
        bVar.a = dSin2;
        bVar.f3003b = dSin;
        if (e() || (this.k && f())) {
            if (this.g > 0.0d) {
                double d13 = this.n;
                this.m = d13;
                this.l.a = d13;
            } else {
                double d14 = this.l.a;
                this.n = d14;
                this.m = d14;
            }
            this.l.f3003b = 0.0d;
        }
    }

    private double d(b bVar) {
        return Math.abs(this.n - bVar.a);
    }

    private boolean e() {
        return Math.abs(this.l.f3003b) <= this.o && (d(this.l) <= this.p || this.g == 0.0d);
    }

    private boolean f() {
        if (this.g > 0.0d) {
            double d = this.m;
            double d3 = this.n;
            if (d >= d3 || this.l.a <= d3) {
                double d4 = this.m;
                double d5 = this.n;
                if (d4 <= d5 || this.l.a >= d5) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.facebook.react.animated.d
    public void a(ReadableMap readableMap) {
        this.g = readableMap.getDouble("stiffness");
        this.h = readableMap.getDouble("damping");
        this.i = readableMap.getDouble("mass");
        this.j = this.l.f3003b;
        this.n = readableMap.getDouble("toValue");
        this.o = readableMap.getDouble("restSpeedThreshold");
        this.p = readableMap.getDouble("restDisplacementThreshold");
        this.k = readableMap.getBoolean("overshootClamping");
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.r = i;
        this.a = i == 0;
        this.s = 0;
        this.q = 0.0d;
        this.f = false;
    }

    @Override // com.facebook.react.animated.d
    public void b(long j) {
        long j2 = j / 1000000;
        if (!this.f) {
            if (this.s == 0) {
                this.f3002t = this.f2992b.f;
                this.s = 1;
            }
            b bVar = this.l;
            double d = this.f2992b.f;
            bVar.a = d;
            this.m = d;
            this.f3001e = j2;
            this.q = 0.0d;
            this.f = true;
        }
        c((j2 - this.f3001e) / 1000.0d);
        this.f3001e = j2;
        this.f2992b.f = this.l.a;
        if (e()) {
            int i = this.r;
            if (i != -1 && this.s >= i) {
                this.a = true;
                return;
            }
            this.f = false;
            this.f2992b.f = this.f3002t;
            this.s++;
        }
    }
}
