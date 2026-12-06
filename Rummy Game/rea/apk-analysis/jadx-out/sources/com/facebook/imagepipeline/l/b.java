package com.facebook.imagepipeline.l;

import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: compiled from: TransformationUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a(a aVar, com.facebook.common.references.a<Bitmap> aVar2) {
        if (aVar == null || aVar2 == null) {
            return false;
        }
        Bitmap bitmapL = aVar2.l();
        if (Build.VERSION.SDK_INT >= 12 && aVar.b()) {
            bitmapL.setHasAlpha(true);
        }
        aVar.a(bitmapL);
        return true;
    }
}
