package com.facebook.react.uimanager.layoutanimation;

import android.view.animation.Interpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: SimpleSpringInterpolator.java */
/* JADX INFO: loaded from: classes2.dex */
class k implements Interpolator {
    private final float a;

    public k(float f) {
        this.a = f;
    }

    public static float a(ReadableMap readableMap) {
        if (readableMap.getType("springDamping").equals(ReadableType.Number)) {
            return (float) readableMap.getDouble("springDamping");
        }
        return 0.5f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double dPow = Math.pow(2.0d, (-10.0f) * f);
        float f3 = this.a;
        return (float) ((dPow * Math.sin(((((double) (f - (f3 / 4.0f))) * 3.141592653589793d) * 2.0d) / ((double) f3))) + 1.0d);
    }
}
