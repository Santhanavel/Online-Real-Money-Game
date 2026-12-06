package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements com.bumptech.glide.load.i<Bitmap> {
    @Override // com.bumptech.glide.load.i
    public final com.bumptech.glide.load.engine.t<Bitmap> b(Context context, com.bumptech.glide.load.engine.t<Bitmap> tVar, int i, int i2) {
        if (!com.bumptech.glide.p.k.t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        com.bumptech.glide.load.engine.y.e eVarH = com.bumptech.glide.c.e(context).h();
        Bitmap bitmap = tVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(eVarH, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? tVar : e.d(bitmapC, eVarH);
    }

    protected abstract Bitmap c(com.bumptech.glide.load.engine.y.e eVar, Bitmap bitmap, int i, int i2);
}
