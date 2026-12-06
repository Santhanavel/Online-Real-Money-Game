package com.facebook.yoga;

/* JADX INFO: compiled from: YogaMeasureOutput.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static long a(float f, float f3) {
        return ((long) Float.floatToRawIntBits(f3)) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    public static long b(int i, int i2) {
        return a(i, i2);
    }
}
