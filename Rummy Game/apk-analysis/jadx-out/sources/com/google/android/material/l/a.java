package com.google.android.material.l;

/* JADX INFO: compiled from: MathUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static float a(float f, float f3, float f4, float f5) {
        return (float) Math.hypot(f4 - f, f5 - f3);
    }

    public static float b(float f, float f3, float f4, float f5, float f6, float f7) {
        return d(a(f, f3, f4, f5), a(f, f3, f6, f5), a(f, f3, f6, f7), a(f, f3, f4, f7));
    }

    public static float c(float f, float f3, float f4) {
        return ((1.0f - f4) * f) + (f4 * f3);
    }

    private static float d(float f, float f3, float f4, float f5) {
        if (f > f3 && f > f4 && f > f5) {
            return f;
        }
        if (f3 <= f4 || f3 <= f5) {
            return f4 > f5 ? f4 : f5;
        }
        return f3;
    }
}
