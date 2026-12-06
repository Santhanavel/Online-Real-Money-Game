package com.yalantis.ucrop.d;

/* JADX INFO: compiled from: CubicEasing.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static float a(float f, float f3, float f4, float f5) {
        float f6;
        float f7 = f / (f5 / 2.0f);
        float f8 = f4 / 2.0f;
        if (f7 < 1.0f) {
            f6 = f8 * f7 * f7 * f7;
        } else {
            float f9 = f7 - 2.0f;
            f6 = f8 * ((f9 * f9 * f9) + 2.0f);
        }
        return f6 + f3;
    }

    public static float b(float f, float f3, float f4, float f5) {
        float f6 = (f / f5) - 1.0f;
        return (f4 * ((f6 * f6 * f6) + 1.0f)) + f3;
    }
}
