package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: FrameBasedAnimationDriver.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2994e;
    private double[] f;
    private double g;
    private double h;
    private int i;
    private int j;

    h(ReadableMap readableMap) {
        a(readableMap);
    }

    @Override // com.facebook.react.animated.d
    public void a(ReadableMap readableMap) {
        ReadableArray array = readableMap.getArray("frames");
        int size = array.size();
        double[] dArr = this.f;
        if (dArr == null || dArr.length != size) {
            this.f = new double[size];
        }
        for (int i = 0; i < size; i++) {
            this.f[i] = array.getDouble(i);
        }
        if (readableMap.hasKey("toValue")) {
            this.g = readableMap.getType("toValue") == ReadableType.Number ? readableMap.getDouble("toValue") : 0.0d;
        } else {
            this.g = 0.0d;
        }
        if (readableMap.hasKey("iterations")) {
            this.i = readableMap.getType("iterations") == ReadableType.Number ? readableMap.getInt("iterations") : 1;
        } else {
            this.i = 1;
        }
        this.j = 1;
        this.a = this.i == 0;
        this.f2994e = -1L;
    }

    @Override // com.facebook.react.animated.d
    public void b(long j) {
        double d;
        if (this.f2994e < 0) {
            this.f2994e = j;
            if (this.j == 1) {
                this.h = this.f2992b.f;
            }
        }
        int iRound = (int) Math.round(((j - this.f2994e) / 1000000) / 16.666666666666668d);
        if (iRound < 0) {
            throw new IllegalStateException("Calculated frame index should never be lower than 0");
        }
        if (this.a) {
            return;
        }
        double[] dArr = this.f;
        if (iRound >= dArr.length - 1) {
            d = this.g;
            int i = this.i;
            if (i == -1 || this.j < i) {
                this.f2994e = -1L;
                this.j++;
            } else {
                this.a = true;
            }
        } else {
            double d3 = this.h;
            d = d3 + (dArr[iRound] * (this.g - d3));
        }
        this.f2992b.f = d;
    }
}
