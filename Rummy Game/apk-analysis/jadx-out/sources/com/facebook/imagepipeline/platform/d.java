package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;

/* JADX INFO: compiled from: PlatformDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {
    com.facebook.common.references.a<Bitmap> a(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace);

    com.facebook.common.references.a<Bitmap> b(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i);

    com.facebook.common.references.a<Bitmap> c(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i, ColorSpace colorSpace);
}
