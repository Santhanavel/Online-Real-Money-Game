package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeBlurFilter {
    static {
        b.a();
    }

    public static void a(Bitmap bitmap, int i, int i2) {
        k.g(bitmap);
        k.b(Boolean.valueOf(i > 0));
        k.b(Boolean.valueOf(i2 > 0));
        nativeIterativeBoxBlur(bitmap, i, i2);
    }

    @p1.b.d.c.d
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);
}
