package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeRoundingFilter {
    static {
        b.a();
    }

    @p1.b.d.c.d
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i, int i2, int i3, int i4);

    @p1.b.d.c.d
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z);

    @p1.b.d.c.d
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    @p1.b.d.c.d
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i, int i2, boolean z);

    @p1.b.d.c.d
    public static void toCircle(Bitmap bitmap, boolean z) {
        k.g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z);
    }

    @p1.b.d.c.d
    public static void toCircleFast(Bitmap bitmap, boolean z) {
        k.g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z);
    }
}
