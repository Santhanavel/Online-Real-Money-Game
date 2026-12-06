package com.facebook.react.uimanager;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: compiled from: PixelUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {
    public static float a(float f) {
        return f / c.f().density;
    }

    public static float b(double d) {
        return c((float) d);
    }

    public static float c(float f) {
        return TypedValue.applyDimension(1, f, c.f());
    }

    public static float d(double d) {
        return e((float) d);
    }

    public static float e(float f) {
        return f(f, Float.NaN);
    }

    public static float f(float f, float f3) {
        DisplayMetrics displayMetricsF = c.f();
        float f4 = displayMetricsF.scaledDensity;
        float f5 = displayMetricsF.density;
        float f6 = f4 / f5;
        if (f3 >= 1.0f && f3 < f6) {
            f4 = f5 * f3;
        }
        return f * f4;
    }

    public static float g(float f) {
        return f / c.e().scaledDensity;
    }
}
