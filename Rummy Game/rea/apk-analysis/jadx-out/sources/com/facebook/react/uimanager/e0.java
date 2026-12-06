package com.facebook.react.uimanager;

/* JADX INFO: compiled from: Spacing.java */
/* JADX INFO: loaded from: classes2.dex */
public class e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f3130e = {1, 2, 4, 8, 16, 32, 64, 128, 256};
    private final float[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3131b;
    private final float c;
    private boolean d;

    public e0() {
        this(0.0f);
    }

    private static float[] c() {
        return new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};
    }

    public float a(int i) {
        float f = (i == 4 || i == 5) ? Float.NaN : this.c;
        int i2 = this.f3131b;
        if (i2 == 0) {
            return f;
        }
        if ((i2 & f3130e[i]) != 0) {
            return this.a[i];
        }
        if (this.d) {
            char c = (i == 1 || i == 3) ? (char) 7 : (char) 6;
            int i3 = this.f3131b;
            int[] iArr = f3130e;
            if ((iArr[c] & i3) != 0) {
                return this.a[c];
            }
            if ((i3 & iArr[8]) != 0) {
                return this.a[8];
            }
        }
        return f;
    }

    public float b(int i) {
        return this.a[i];
    }

    public boolean d(int i, float f) {
        if (e.a(this.a[i], f)) {
            return false;
        }
        this.a[i] = f;
        if (com.facebook.yoga.f.a(f)) {
            this.f3131b = (~f3130e[i]) & this.f3131b;
        } else {
            this.f3131b = f3130e[i] | this.f3131b;
        }
        int i2 = this.f3131b;
        int[] iArr = f3130e;
        this.d = ((iArr[8] & i2) == 0 && (iArr[7] & i2) == 0 && (i2 & iArr[6]) == 0) ? false : true;
        return true;
    }

    public e0(float f) {
        this.f3131b = 0;
        this.c = f;
        this.a = c();
    }
}
