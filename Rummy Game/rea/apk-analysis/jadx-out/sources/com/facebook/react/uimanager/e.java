package com.facebook.react.uimanager;

/* JADX INFO: compiled from: FloatUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static boolean a(float f, float f3) {
        if (Float.isNaN(f) || Float.isNaN(f3)) {
            return Float.isNaN(f) && Float.isNaN(f3);
        }
        return Math.abs(f3 - f) < 1.0E-5f;
    }
}
