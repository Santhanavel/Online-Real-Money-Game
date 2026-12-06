package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: DummyBitmapPool.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements d {
    @Override // com.facebook.common.memory.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i) / 2.0d), Bitmap.Config.RGB_565);
    }

    @Override // com.facebook.common.memory.e, com.facebook.common.references.h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        p1.b.d.c.k.g(bitmap);
        bitmap.recycle();
    }
}
